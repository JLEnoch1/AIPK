#!/usr/bin/env node

import { spawnSync } from "node:child_process";
import { existsSync, readFileSync, readdirSync, statSync } from "node:fs";
import { dirname, join, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const SCRIPT_DIR = dirname(fileURLToPath(import.meta.url));
const PROJECT_ROOT = resolve(SCRIPT_DIR, "../..");
const BASENAMES = [
  "01-tool-artifact-dataflow",
  "02-stage-embedded-tool-sequence",
  "03-module-dependency",
  "04-deeplink-single-scenario-sequence",
  "05-static-m2-multi-scenario-sequence",
  "06-finding-lifecycle",
  "07-project-internal-structure",
];
const MAX_SVG_BYTES = 30 * 1024 * 1024;
const MAX_WIDTH = 8192;
const MAX_HEIGHT = 4096;

const errors = [];
const checks = [];
const check = (condition, message) => {
  if (condition) checks.push(message);
  else errors.push(message);
};
const text = (path) => readFileSync(path, "utf8");

const mmdFiles = readdirSync(SCRIPT_DIR).filter((name) => name.endsWith(".mmd"));
const svgFiles = readdirSync(SCRIPT_DIR).filter((name) => name.endsWith(".svg"));
check(mmdFiles.length === 7, `exactly 7 Mermaid sources (found ${mmdFiles.length})`);
check(svgFiles.length === 7, `exactly 7 SVG outputs (found ${svgFiles.length})`);

const mmdByBase = new Map();
for (const base of BASENAMES) {
  const mmdPath = join(SCRIPT_DIR, `${base}.mmd`);
  const svgPath = join(SCRIPT_DIR, `${base}.svg`);
  check(existsSync(mmdPath), `${base}.mmd exists`);
  check(existsSync(svgPath), `${base}.svg exists`);
  if (!existsSync(mmdPath) || !existsSync(svgPath)) continue;

  const source = text(mmdPath);
  mmdByBase.set(base, source);
  const svg = text(svgPath);
  check(statSync(svgPath).size < MAX_SVG_BYTES, `${base}.svg is under 30 MB`);
  check(svg.includes("<svg") && svg.includes("</svg>"), `${base}.svg has an SVG root`);
  check(!svg.includes("<foreignObject"), `${base}.svg avoids foreignObject/html labels`);

  const viewBox = svg.match(/viewBox="\s*([\d.\-]+)\s+([\d.\-]+)\s+([\d.]+)\s+([\d.]+)"/i);
  check(Boolean(viewBox), `${base}.svg has a parseable viewBox`);
  if (viewBox) {
    const width = Number(viewBox[3]);
    const height = Number(viewBox[4]);
    check(width <= MAX_WIDTH, `${base}.svg width ${width} <= ${MAX_WIDTH}`);
    check(height <= MAX_HEIGHT, `${base}.svg height ${height} <= ${MAX_HEIGHT}`);
  }

  const xmllint = spawnSync("xmllint", ["--noout", svgPath], { encoding: "utf8" });
  if (xmllint.error?.code === "ENOENT") {
    checks.push(`${base}.svg basic XML check used (xmllint unavailable)`);
  } else {
    check(xmllint.status === 0, `${base}.svg passes xmllint`);
  }

  if (source.startsWith("flowchart")) {
    for (const [index, line] of source.split("\n").entries()) {
      const isMainEdge = /^\s*[A-Z][A-Z0-9_]*\s+(?:-->|-.->|==>)/.test(line);
      if (isMainEdge) {
        check(line.includes("|\""), `${base}.mmd:${index + 1} main edge has action/data label`);
      }
    }
  }
  if (source.startsWith("sequenceDiagram")) {
    for (const [index, line] of source.split("\n").entries()) {
      if (/^\s*[A-Z][A-Z0-9_]*-+>>[A-Z][A-Z0-9_]*:/.test(line)) continue;
      if (/^\s*[A-Z][A-Z0-9_]*-+>>[A-Z][A-Z0-9_]*/.test(line)) {
        errors.push(`${base}.mmd:${index + 1} sequence message lacks action/data label`);
      }
    }
  }
}

const allMmd = [...mmdByBase.values()].join("\n");
const banned = [
  [/LLM\s*(?:-->|-.->|==>)\s*(?:TOOL_)?UNION/i, "LLM must not feed UNION"],
  [/FlowDroid\s*[×x]\s*28/i, "FlowDroid must not be shown as 28 runs"],
  [/AppShark\s*[×x]\s*28/i, "AppShark must not be shown as 28 runs"],
  [/sink[- ]only routing/i, "FlowDroid must not be shown as sink-only routing"],
];
for (const [pattern, message] of banned) check(!pattern.test(allMmd), message);

for (const token of ["reads:", "writes:", "routes:", "maps:", "grades:", "renders:"]) {
  check(mmdByBase.get("01-tool-artifact-dataflow")?.includes(token), `diagram 01 contains ${token} edge semantics`);
}
check(allMmd.includes("source AND sink") || allMmd.includes("source + sink"), "diagrams state dual-endpoint routing");
check(allMmd.includes("superseded/not_applicable"), "diagrams state superseded compatibility stages");
check(allMmd.includes("13 taint") && allMmd.includes("15 heuristic"), "diagrams state 13 taint + 15 heuristic split");
check(allMmd.includes("14 taint taxonomy"), "diagrams state 14 taxonomy items mapping");
check(allMmd.includes("3 supported rules") || allMmd.includes("3 条受支持规则"), "diagrams state AppShark 3-rule scope");
check(allMmd.includes("one FlowDroid process") || allMmd.includes("单进程一次"), "diagrams state one FlowDroid process");

const scenarioPack = JSON.parse(text(join(PROJECT_ROOT, "scenario-pack.json")));
const m2 = scenarioPack.scenarios.filter((scenario) => scenario.profiles?.includes("static-m2"));
const taint = m2.filter((scenario) => scenario.analysis?.requirement === "taint_required");
const heuristic = m2.filter((scenario) => scenario.analysis?.requirement !== "taint_required");
const appSharkRules = [
  ...new Set(m2.map((scenario) => scenario.appshark_rules?.rule_name).filter(Boolean)),
];
const taxonomyItems = [
  ...new Set(taint.flatMap((scenario) => scenario.analysis?.taxonomy_items || [])),
];
check(m2.length === 28, `scenario-pack static-m2 has 28 scenarios (found ${m2.length})`);
check(taint.length === 13, `scenario-pack has 13 taint scenarios (found ${taint.length})`);
check(heuristic.length === 15, `scenario-pack has 15 heuristic scenarios (found ${heuristic.length})`);
check(taxonomyItems.length === 14, `13 taint scenarios map 14 taxonomy items (found ${taxonomyItems.length})`);
check(
  appSharkRules.sort().join(",") === "DeepLinkWebView,ExportedProvider,IntentRedirect",
  `AppShark support is exactly 3 rules (${appSharkRules.sort().join(",")})`,
);

const pipeline = text(join(PROJECT_ROOT, "ampkit_static", "pipeline.py"));
check(pipeline.includes("run_appshark(") && pipeline.includes("selected_rule_names=selected_rule_names"), "pipeline batches selected AppShark rules");
check((pipeline.match(/\b_run_flowdroid\(/g) || []).length === 1, "pipeline contains one shared FlowDroid invocation");
check(pipeline.includes("path_matches_source_sink_model("), "pipeline routes FlowDroid paths through endpoint matcher");
check(pipeline.includes("Route by source AND sink"), "pipeline documents source+sink routing");
check(pipeline.includes("if llm_enabled and llm_review_scenario_ids"), "LLM is explicit opt-in");
check(pipeline.includes("never enters the finding UNION"), "pipeline keeps LLM review outside finding UNION");
check((pipeline.match(/"status": "superseded"/g) || []).length >= 2, "Gap and cross-validation are superseded");

const evidenceRoot = join(PROJECT_ROOT, "tmp", "orchestration-smoke-m2-vulnerable-v1");
const evidenceFindings = join(evidenceRoot, "findings.json");
check(existsSync(evidenceFindings), "DeepLink reference evidence bundle exists");
if (existsSync(evidenceFindings)) {
  const findings = JSON.parse(text(evidenceFindings));
  const finding = findings.find((item) => item.scenario_id === "android.deeplink-webview");
  check(Boolean(finding), "DeepLink reference finding exists");
  if (finding) {
    check(finding.finding_id === "fnd_ab74aee87312b9f4a754", "DeepLink finding ID matches reference");
    check(finding.source?.display?.line === 18, "DeepLink source maps to line 18");
    check(finding.sink?.display?.line === 26, "DeepLink sink maps to line 26");
    check(finding.verdict === "proven", "DeepLink final verdict is proven");
    check(
      ["appshark", "flowdroid"].every((engine) => finding.engines?.includes(engine)),
      "DeepLink finding has FlowDroid + AppShark corroboration",
    );
    const sourceFile = join(
      evidenceRoot,
      "stage",
      "android.deeplink-webview",
      "judge",
      "source",
      "c5fe76cc384300d266c4-MainActivity.java",
    );
    check(existsSync(sourceFile), "DeepLink mapped source evidence exists");
    if (existsSync(sourceFile)) {
      const sourceLines = text(sourceFile).split("\n");
      check(sourceLines[17]?.includes("getIntent().getData()"), "line 18 contains Intent.getData source");
      check(sourceLines[19]?.includes('getQueryParameter("url")'), "line 20 contains propagation node");
      check(sourceLines[25]?.includes("loadUrl("), "line 26 contains WebView.loadUrl sink");
    }
  }
}

const necessityHeader = text(join(SCRIPT_DIR, "08-stage-necessity.csv")).split("\n", 1)[0];
for (const column of [
  "阶段 ID",
  "职责",
  "实现符号",
  "输入",
  "输出",
  "当前代码依赖",
  "当前运行条件",
  "删除对当前代码的影响",
  "source→sink 目标角色",
  "是否属于最小主干",
  "判断依据",
]) {
  check(necessityHeader.includes(column), `necessity CSV includes ${column}`);
}
const necessity = text(join(SCRIPT_DIR, "08-stage-necessity.csv"));
for (const value of [
  "mandatory",
  "conditional",
  "optional",
  "superseded",
  "core",
  "evidence-quality",
  "coverage-governance",
]) {
  check(necessity.includes(`,${value},`) || necessity.includes(`,${value}\n`), `necessity table uses ${value}`);
}

if (errors.length) {
  console.error(`Validation failed with ${errors.length} error(s):`);
  for (const error of errors) console.error(`- ${error}`);
  process.exit(1);
}

console.log(`Validation passed: ${checks.length} assertions.`);
