#!/usr/bin/env node

import { execFileSync } from "node:child_process";
import { existsSync, mkdirSync, writeFileSync } from "node:fs";
import { homedir } from "node:os";
import { dirname, join, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const MMDC_VERSION = "11.16.0";
const SCRIPT_DIR = dirname(fileURLToPath(import.meta.url));
const BASENAMES = [
  "01-tool-artifact-dataflow",
  "02-stage-embedded-tool-sequence",
  "03-module-dependency",
  "04-deeplink-single-scenario-sequence",
  "05-static-m2-multi-scenario-sequence",
  "06-finding-lifecycle",
  "07-project-internal-structure",
];

const qaArg = process.argv.find((value) => value.startsWith("--qa-png-dir="));
const qaPngDir = qaArg ? resolve(qaArg.slice("--qa-png-dir=".length)) : null;
if (qaPngDir) mkdirSync(qaPngDir, { recursive: true });

const cacheRoot =
  process.env.AMPKIT_MERMAID_CACHE ||
  join(homedir(), ".cache", "ampkit-mermaid-cli", MMDC_VERSION);
const mmdc = join(cacheRoot, "node_modules", ".bin", "mmdc");

if (!existsSync(mmdc)) {
  mkdirSync(cacheRoot, { recursive: true });
  console.log(`Installing @mermaid-js/mermaid-cli@${MMDC_VERSION} in ${cacheRoot}`);
  execFileSync(
    "npm",
    [
      "install",
      "--prefix",
      cacheRoot,
      "--no-save",
      "--no-audit",
      "--no-fund",
      "--ignore-scripts",
      `@mermaid-js/mermaid-cli@${MMDC_VERSION}`,
    ],
    { stdio: "inherit", env: { ...process.env, PUPPETEER_SKIP_DOWNLOAD: "true" } },
  );
}

const chromeCandidates = [
  process.env.PUPPETEER_EXECUTABLE_PATH,
  "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome",
  "/Applications/Chromium.app/Contents/MacOS/Chromium",
  "/usr/bin/google-chrome",
  "/usr/bin/google-chrome-stable",
  "/usr/bin/chromium",
  "/usr/bin/chromium-browser",
].filter(Boolean);
const chrome = chromeCandidates.find((candidate) => existsSync(candidate));
if (!chrome) {
  throw new Error(
    "No Chrome/Chromium executable found. Set PUPPETEER_EXECUTABLE_PATH before running render.sh.",
  );
}

const puppeteerConfig = join(cacheRoot, "puppeteer-config.json");
writeFileSync(
  puppeteerConfig,
  JSON.stringify(
    {
      executablePath: chrome,
      headless: true,
      args: ["--no-sandbox", "--disable-setuid-sandbox"],
    },
    null,
    2,
  ) + "\n",
  "utf8",
);

const commonArgs = [
  "--configFile",
  join(SCRIPT_DIR, "mermaid-config.json"),
  "--cssFile",
  join(SCRIPT_DIR, "mermaid.css"),
  "--puppeteerConfigFile",
  puppeteerConfig,
  "--width",
  "2800",
  "--height",
  "2400",
  "--quiet",
];
const childEnv = {
  ...process.env,
  PUPPETEER_EXECUTABLE_PATH: chrome,
  PUPPETEER_SKIP_DOWNLOAD: "true",
};

for (const base of BASENAMES) {
  const input = join(SCRIPT_DIR, `${base}.mmd`);
  const output = join(SCRIPT_DIR, `${base}.svg`);
  console.log(`Rendering ${base}.svg`);
  execFileSync(
    mmdc,
    [
      ...commonArgs,
      "--input",
      input,
      "--output",
      output,
      "--backgroundColor",
      "transparent",
    ],
    { stdio: "inherit", env: childEnv },
  );

  if (qaPngDir) {
    execFileSync(
      mmdc,
      [
        ...commonArgs,
        "--input",
        input,
        "--output",
        join(qaPngDir, `${base}.png`),
        "--backgroundColor",
        "white",
        "--scale",
        "1",
      ],
      { stdio: "inherit", env: childEnv },
    );
  }
}

console.log(`Rendered ${BASENAMES.length} diagrams with Mermaid CLI ${MMDC_VERSION}.`);
