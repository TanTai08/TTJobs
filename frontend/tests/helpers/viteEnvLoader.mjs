import { readFile } from "node:fs/promises";
import { fileURLToPath } from "node:url";

export async function load(url, context, nextLoad) {
  const cleanUrl = url.split("?")[0];
  if (cleanUrl.endsWith("/src/lib/api.js")) {
    const source = await readFile(fileURLToPath(cleanUrl), "utf8");
    const patched = source.replaceAll("import.meta.env", "(globalThis.__VITE_ENV__ || {})");
    return {
      format: "module",
      shortCircuit: true,
      source: patched
    };
  }
  return nextLoad(url, context);
}
