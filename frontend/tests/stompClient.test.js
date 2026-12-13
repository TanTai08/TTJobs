import test from "node:test";
import assert from "node:assert/strict";
import { register } from "node:module";

register("./helpers/viteEnvLoader.mjs", import.meta.url);

globalThis.__VITE_ENV__ = { VITE_API_BASE_URL: "https://ttjobs.example.com" };

const { subscribeToConversation } = await import("../src/lib/stompClient.js");

function createStorage(initial = {}) {
  const store = new Map(Object.entries(initial));
  return {
    getItem: (key) => (store.has(key) ? store.get(key) : null)
  };
}

test("subscribeToConversation returns a no-op cleanup when arguments are missing", () => {
  const noop1 = subscribeToConversation(null, () => {});
  const noop2 = subscribeToConversation(10, null);
  assert.equal(typeof noop1, "function");
  assert.equal(typeof noop2, "function");
  assert.doesNotThrow(() => noop1());
  assert.doesNotThrow(() => noop2());
});

test("subscribeToConversation completes STOMP handshake, delivers JSON messages, and disconnects cleanly", (t) => {
  const originalWebSocket = globalThis.WebSocket;
  const originalStorage = globalThis.localStorage;
  t.after(() => {
    globalThis.WebSocket = originalWebSocket;
    globalThis.localStorage = originalStorage;
  });

  globalThis.localStorage = createStorage({ ttjobs_token: "ws-jwt" });

  let lastSocket = null;
  class MockWebSocket {
    static CONNECTING = 0;
    static OPEN = 1;
    static CLOSED = 3;

    constructor(url) {
      this.url = url;
      this.readyState = MockWebSocket.CONNECTING;
      this.sent = [];
      this.closed = false;
      this.listeners = new Map();
      lastSocket = this;
    }

    addEventListener(event, handler) {
      const list = this.listeners.get(event) || [];
      list.push(handler);
      this.listeners.set(event, list);
    }

    emit(event, payload) {
      for (const handler of this.listeners.get(event) || []) {
        handler(payload);
      }
    }

    send(frame) {
      this.sent.push(frame);
    }

    close() {
      this.closed = true;
      this.readyState = MockWebSocket.CLOSED;
    }
  }

  globalThis.WebSocket = MockWebSocket;

  const received = [];
  const unsubscribe = subscribeToConversation(99, (msg) => received.push(msg));

  assert.ok(lastSocket);
  assert.equal(lastSocket.url, "wss://ttjobs.example.com/ws");

  lastSocket.readyState = MockWebSocket.OPEN;
  lastSocket.emit("open");
  assert.equal(lastSocket.sent.length, 1);
  assert.ok(lastSocket.sent[0].startsWith("CONNECT\n"));
  assert.ok(lastSocket.sent[0].includes("Authorization:Bearer ws-jwt"));

  lastSocket.emit("message", { data: "CONNECTED\nversion:1.2\n\n\0" });
  assert.equal(lastSocket.sent.length, 2);
  assert.ok(lastSocket.sent[1].startsWith("SUBSCRIBE\n"));
  assert.ok(lastSocket.sent[1].includes("destination:/topic/conversations/99"));

  lastSocket.emit("message", {
    data: 'MESSAGE\ndestination:/topic/conversations/99\n\n{"id":7,"content":"Hello"}\0MESSAGE\n\n{bad-json}\0'
  });
  assert.deepEqual(received, [{ id: 7, content: "Hello" }]);

  unsubscribe();
  assert.ok(lastSocket.sent[2].startsWith("DISCONNECT\n"));
  assert.equal(lastSocket.closed, true);
});
