# Runbook — lingji 容器部署（AIPK Web）

> 适用范围：把 `dist/aipk-<VER>-part*.tar.gz` 部署到 `snow.lingji.cai-inc.com` 容器。
> 建立时间：2026-09-22，直接源于 **2.1.0 脏包事故**（部署树产出 covered 8，祝圣值 covered 20）。
> 铁律：**每一步都要有机器可判的断言**。B1 验证对混合包**零鉴别力已两次实证**，肉眼「看起来成功了」不算成功。

---

## 连接方式（已还原，别再打错端口）

`<host>.lingji.cai-inc.com:22` 与 `lingji.cai-inc.com:22` **共用同一把主机钥**（`known_hosts` 可证），那是**平台前置入口，不是容器 sshd** —— 往容器里写 `authorized_keys` 对它无效，`ssh snow@snow.lingji.cai-inc.com` 必然 `Permission denied (publickey,…)`。

真正的入口是 **2222 跳板 + 交互菜单**（证据：`validation/platform-ingress-config-20260903/remote-upload.out:1-5`、`validation/web-upload-502-root-cause-20260903/live-backend.out:1-5`，两处一致）：

```bash
ssh -tt -o ConnectTimeout=12 -o StrictHostKeyChecking=accept-new -p 2222 snow@lingji.cai-inc.com
# Select a container:
#   [1] snow-creative-lab
# Enter number: 1        →  落到 root@f0bcb03e88e5:/workspace
```

09-03 那两次会话日志里**没有任何 password 交互** → 公钥认证在 2222 上当时即通。

**驱动这套交互菜单的已验证手法**（直接抄，别自己发明）：

```bash
# 1) 净化交互 shell（否则 PS2 续行提示与括号粘贴会污染输出）
export PS2=; bind 'set enable-bracketed-paste off' 2>/dev/null; stty -echo
# 2) 远端脚本一律 base64 传递，避免引号/换行被 tty 吃掉
echo <BASE64> | base64 -d | bash
# 3) 哨兵收口，判定远端真实退出码
printf '__REMOTE_EXIT=%s__\n' $?
```

**容器侧既有事实**（同两份日志）：hostname `f0bcb03e88e5`、代码在 `/workspace`、`/data` 为 1.8 T 卷（余 1.6 T）、`/data/uploads`、`/data/aipk-web.log`、后端是 **PPID=1 的 nohup `python3 -m uvicorn`**（非 supervisor，见 M2）。

### 上传通道 —— 用仓库里已实证成功的驱动器，别自己造

2222 是**带菜单的跳板**，`scp -P 2222` 会撞在菜单上而不是落到 shell —— **不要默认 scp 可用**。
**仓库内既有且实证可用的两个 expect 驱动器**（2026-09-22 再次实证，445 KB part1 上传 sha256 逐字节吻合）：

```bash
work/pty-upload-test.exp <本地文件> <远端路径>   # 上传 + 远端 sha256sum 回显
work/pty-run.exp '<单条命令>'                    # 执行命令 + CMD_RC=<rc> 哨兵，timeout 600
```

`pty-upload-test.exp` 的机制值得抄：远端开 `base64 -d > '<path>.part' <<'__AIPK_B64_EOF__'` heredoc，本机侧 `base64 -b 3000`（行长 3000 < tty MAX_CANON 4096）按 8192 字节流式灌入，`log_user 0` 静音，收尾 `mv -f` + `sha256sum`。**先写 `.part` 再 mv**，且调用方必须把回显的 sha256 与本机值比对。

⚠️ **`pty-run.exp` 的 timeout 是 600s**，而 `merge-deploy.sh` 里 `deploy.sh` 会从 GitHub 下载 jadx v1.5.0（**实测 100 MB，约 33 s**）再 pip install，整体可能逼近上限。跑长命令前把它复制一份改 timeout（`sed 's/^set timeout 600/set timeout 2400/' work/pty-run.exp > /tmp/pty-run-long.exp`）—— **只改时限，不改逻辑**，别去改仓库里的原件。

⚠️ **`pty-run.exp` 传给远端的命令里避免嵌套单引号**（驱动器自身用 `send -- "$cmd; …"`，引号会打架）。多行/复杂脚本的正确姿势是：本地写成 `.sh` → 用 `pty-upload-test.exp` 传上去 → `pty-run.exp 'bash /tmp/x.sh'`。

⚠️ **远端长任务必须 `setsid` 起，且要独立调用验证存活**：`setsid bash X > log 2>&1 < /dev/null &` 起的服务，在 expect 会话关闭后 `PPID` 应变为 **1**。实测普通 `setsid … &` 起的 uvicorn 会话关闭后 PPID=1 存活；而**同一手法起 `merge-deploy.sh` 却曾中途消失**——那次真凶是 M4（脚本自己退出），不是 SIGHUP，但「起完就走」的判断方式本身不可靠，**必须用第二次独立调用确认进程还在**。

3. 公网入口本身 `client_max_body_size 256m`（`platform-nginx.conf:4`），但 `/api/baseline`、`/api/scan` 是**APK 业务接口**，不要拿来当部署传输通道（会污染 `/data/uploads` 与扫描历史，且 E1 缓存探测会扫该目录）。

---

## 0. 三个「部署了但没生效」的已知机制

照跑前必须理解，否则会以为成功而实际没生效：

| # | 机制 | 代码位置 | 后果 | 本 runbook 的对策 |
|---|---|---|---|---|
| M1 | `shard() = ls aipk-*-part$1-*.tar.gz \| head -1`，**字母序取第一个** | `merge-deploy.sh:20` | `2.0.0 < 2.1.0 < 2.1.1`，旧 part1 还在就解旧包 | 步骤 2：旧分片**全部挪走**（不是删，留证据） |
| M2 | `[5/6]` 指望 supervisor，但容器是**无 supervisor 的 nohup 进程** | `merge-deploy.sh:74-95` | 脚本打印「supervisor 不可用」后**退出码仍为 0**；文件解开了，老进程还在内存里跑旧代码 | 步骤 5：显式 `pkill` + 重启，且**断言进程启动时间晚于解包时间** |
| M3 | `_deploy_tree()` 用 `sorted(glob(".tools/apktool-*/…"))` = **字典序取最低版本**；解 part5 只增不删旧目录 | `ampkit_static/baseline/find_tools.py:85-93` | 旧 `apktool-2.9.3/` 与新 `apktool-3.0.2/` 并存时**2.9.3 胜出** → `d1de18ab` 的版本对齐被静默抵消 → 五档 covered 19 掉回 8/9 | 步骤 4：解包后**移走旧 apktool 目录**，断言 `.tools/apktool-*` **有且仅有一个** |
| **M4** | `f5=$(shard 5)`，而 `shard()` = `ls …part5-*.tar.gz 2>/dev/null \| head -1`。**无 part5 分片时 ls 退出 2** → `pipefail` 使 shard 非零 → **`set -e` 下命令替换赋值失败 = 整个脚本静默退出** | `merge-deploy.sh:20,56` | 注释（L54-55）声称「part5 可选，缺失只影响 baseline」，实为**硬中止**；且中止点落在「part1/part4 已解包、`deploy.sh` 未跑、`start.sh` 未重生成」之间 = **最危险的半部署态**（VERSION 已是新版，此时重启就跑新代码但依赖未装）。日志无任何错误行，`ls -la` 也看不出异常。 | 步骤 4：不带 part5 时**不要指望 merge-deploy 跑完**，改为手动补 `bash deploy.sh`；实证复现见下 |

> **✅ 修复状态（2026-10-28 结构治理轮，2026-10-29 审计核对）**：**M1/M3/M4 已代码级修复**——
> M1：`shard()` 改按版本号逐段零填充数值排序取最高，多候选 stderr 告警（`d6ff0464`）；
> M3：`_deploy_tree()` 改数值版本降序，排序键复用同文件 `_version_key`（`b67b337c`，守护 `tests/test_baseline_find_tools_versions.py`）；
> M4：`shard()` 空命中显式 `return 0`，part5 缺失打印 `⚠️ 无 part5 分片` 并**继续跑完**（不再静默中止）；解包失败指名道姓（`d6ff0464`）。
> 上表 M1/M3/M4 的「对策」降级为**卫生兜底**（挪旧分片/旧工具目录仍是好实践）；下文 M4 实证复现与处置段落是**历史证据**（2026-09-22 旧代码行为），阅读时以本注记区分新旧。
> ⚠️ 修复随 part1 走——**容器上生效以最近一次发布轮解包+重启为准**（2026-10-29 审计时容器仍跑 10-13 的 2.1.14 part1，不含上述修复；彼时容器 `.tools/apktool-*` 仅一个目录，M3 处于潜伏而非触发态）。
> **M2（supervisor 静默成功）仍未修**——见文末「遗留」2，步骤 5 的手动 `pkill` + 重启 + lstart 断言仍是必须动作。

**M4 实证复现**（2026-09-22，容器 `f0bcb03e88e5`）：

```bash
$ bash -c 'set -euo pipefail; f5=$(ls aipk-*-part5-*.tar.gz 2>/dev/null | head -1); echo "GOT [$f5]"'
M4_RC=2          # 无 GOT 输出 —— 赋值处即退出
$ bash -c 'set -euo pipefail; f1=$(ls aipk-*-part1-*.tar.gz 2>/dev/null | head -1); echo "GOT1 [$f1]"'
GOT1 [aipk-2.1.1-part1-code.tar.gz]
CTRL_RC=0        # 对照组正常：单行短输出在 head 关管道前写完，无 SIGPIPE
```

> M1/M3/M4 是同一个病灶的三种表现：**`shard()`/`_deploy_tree()` 这类「glob + 取第一个」的解析，在缺失或多命中时都不吭声**。修复方向一致 —— 命中 0 个要区分「可选缺失」与「必选缺失」，命中多个要申报歧义，任何情况下都不得静默。

> M3 的同文件对照：`_build_tools_candidates()` 对 SDK build-tools 用 `_version_key(...)` **逆序取最高**，`_deploy_tree()` 却没有 —— 内部不一致，属代码缺陷，需独立修（见文末「遗留」）。**runbook 的步骤 4 只是运维兜底，不替代修复。**（✅ 修复已落地 `b67b337c`，2026-10-28；`describe_toolchain()` 的多版本歧义申报未实现，降级为可选增强——见遗留 1。⚠️ **同款形态在 `stages/jadx.py find_jadx()` 仍存活**——见遗留 4。）

---

## 1. 事实采集（只读，先跑，输出全部留存）

不确定容器现状时**先采集再动手**。以下均为只读：

```bash
cd /workspace 2>/dev/null || cd "$(dirname "$(ls -d /workspace /data/workspace 2>/dev/null | head -1)")"
pwd; echo "--- VERSION ---"; cat VERSION 2>/dev/null || echo "(无 VERSION)"
echo "--- 现存分片 ---"; ls -la aipk-*-part*.tar.gz 2>/dev/null || echo "(无)"
echo "--- pack revision ---"; python3 -c "import json;print(json.load(open('baseline-pack.json'))['pack_revision'])" 2>/dev/null || echo "(读不到)"
echo "--- .tools/apktool-* ---"; ls -d .tools/apktool-* 2>/dev/null || echo "(无)"
echo "--- apktool 实际解析到 ---"; python3 -c "
from ampkit_static.baseline.find_tools import describe_toolchain
import json;print(json.dumps(describe_toolchain(),ensure_ascii=False,indent=1))" 2>&1 | tail -20
echo "--- android.jar ---"; ls -la .tools/appshark/config/tools/platforms/android-30/android.jar 2>/dev/null || echo "(MISS)"
echo "--- 运行中的服务 ---"; ps -eo pid,lstart,cmd | grep -E 'uvicorn|ampkit' | grep -v grep
echo "--- 启动脚本 ---"; ls -la /data/start-aipk-web.sh start.sh 2>/dev/null
echo "--- env ---"; ls -la /data/aipk-web.env 2>/dev/null && grep -c . /data/aipk-web.env
echo "--- 磁盘水位（docs/cache-policy.md §4 要求）---"; df -h /data | tail -1; du -xsh /data/baselines /data/scans /data/uploads /workspace/.ampkit-cache 2>/dev/null
echo "--- jadx 实际解析（遗留 4：平铺旧版会压过钉版）---"; ls .tools/bin/jadx .tools/jadx-*/bin/jadx 2>/dev/null; (.tools/bin/jadx --version 2>/dev/null || true)
```

**判读**：
- `describe_toolchain()` 输出里 `apktool.version` 就是**当前生效版本**——这是 M3 的唯一权威判据，比 `ls` 更可信（`ls` 只说明目录存在，不说明被选中）。
- 若 `.tools/apktool-*` 已经有两个目录 → M3 已处于触发态，步骤 4 必做。
- **磁盘水位 >80%** → 按 `docs/cache-policy.md` §4：清缓存根（`rm -rf /workspace/.ampkit-cache`，纯缓存、无正确性依赖）+ 重跑冒烟；job 中间产物（`/data/scans/*/stage`、`/data/baselines/*/stage`、旧 `/data/uploads/*.apk`）的清理口径见 `docs/structure-map.md` 清理台账（retention 产品化前的手动兜底 = `work/size-cleanup-remote.sh`，2026-10-28 实证 −24G）。
- **jadx 解析版本 ≠ 钉版**（deploy.sh/ci.yml/SBOM 三处互指认的版本）→ 轴2 漂移活体，处置见遗留 4。

---

## 2. 挪走旧分片（治 M1）

```bash
cd /workspace
mkdir -p /data/deploy-archive/$(date +%Y%m%d-%H%M%S)
A=/data/deploy-archive/$(ls -t /data/deploy-archive | head -1)
# part1 是事故载体：任何非目标版本一律挪走
mv -v aipk-*-part1-*.tar.gz "$A"/ 2>/dev/null || true
# part4/part5 视步骤 1 结论决定（见下），默认也挪走，用新包
mv -v aipk-*-part4-*.tar.gz aipk-*-part5-*.tar.gz "$A"/ 2>/dev/null || true
ls -la aipk-*-part*.tar.gz 2>/dev/null || echo "OK: 分片区已清空"
```

**part4 可省上传的判断**：part4 只含 `android-30/android.jar`（DEC-031，Google 被墙故打包）。若步骤 1 显示 `android.jar` 已在且大小正常，**可保留旧 part4 分片不挪走**（`shard 4` 会选中它，解出同样的 android.jar，无害），省 19 MB 上传。
⚠️ 但 `merge-deploy.sh:41-45` 对 part1/part4 是**必选校验**，缺 part4 分片会直接 `exit 1`。所以「省上传」= 留着旧 part4 文件，**不是**删掉不管。

---

## 3. 上传新分片

目标目录 `/workspace`。需要上传：

| 文件 | 大小 | 必传 | 原因 |
|---|---|---|---|
| `aipk-<VER>-part1-code.tar.gz` | ~445 KB | ✅ | 代码 + `baseline-pack.json` + `VERSION` |
| `aipk-<VER>-part5-compliance-tools.tar.gz` | ~18 MB | **可不传** | 见下「part5 免传法」 |
| `aipk-<VER>-part4-platforms-30.tar.gz` | ~19 MB | **可不传** | 见下「part4 免传法」 |
| `merge-deploy.sh` | ~4.6 KB | 通常已在 | 容器上已有且与仓库同 sha256 时不必重传 |

**2026-09-22 实证：38 MB 的传输量可压到 445 KB**，靠的是逐字节验证而不是「大概等价」：

- **part4 免传法**：part4 只含一个文件 `android-30/android.jar`。比对**三处** sha256 —— 本机 `part4-<新版>` 内、容器 `part4-<旧版>` 内、容器树里已解出的那份；三者全等（实测均为 `96ccfdc8…3a424`）即可保留旧分片让 `shard 4` 复用。⚠️ **tarball 级 sha256 相同尺寸却不同哈希是常态**（tar 元数据/gzip 流差异，实测两包同为 19440595 B 而 sha 不同），**不能据此判定内容不同**，必须比载荷本身。
- **part5 免传法**：容器有公网出口（GitHub/Maven 均 200）。part5 的实质变化通常只有 apktool 一个 jar，于是：容器上直接 `curl` 官方发布件 → **与本机 part5 内同文件的 sha256 比对**（实测 `eee4669a…ae8b5fd`，15476804 B 全等）→ 逐字节相同，零漂移。wrapper 脚本仅 143 B，用 `pty-upload-test.exp` 传即可（sha256 `63bf4511…` 比对）。
  ⚠️ 前提是**比过 sha256**。「版本相同」不等于「字节相同」，未比对的替代就是漂移。
- 免传 part5 会触发 **M4**（merge-deploy 静默中止），处置见步骤 4。（⚠️ 2026-10-28 起已修 `d6ff0464`：新 merge-deploy 打印 `⚠️ 无 part5 分片` 并跑完；但**容器上的 merge-deploy.sh 是哪个版本以实传为准**——它不在 part1 里，旧脚本仍会静默中止。）

**上传后立刻校验字节完整**（本机 `shasum -a 256 dist/aipk-<VER>-part*.tar.gz merge-deploy.sh` 的值与之逐一对比）：

```bash
cd /workspace && sha256sum aipk-*-part*.tar.gz merge-deploy.sh
```

任一不符 → 重传，**不要**继续。

---

## 4. 解包 + 治 M3

**先做 apktool 换版，再跑 merge-deploy** —— 这样 `deploy.sh` 的 `[7/7]` 工具校验直接看到新版本；反过来做的话校验会命中旧版并 `chmod +x` 它。

```bash
cd /workspace
ls -d .tools/apktool-*                      # 期望最终：只有一个
# 若多于一个：保留目标版本，其余移走（不要 rm，留证据）
A=/data/deploy-archive/$(ls -t /data/deploy-archive | head -1)
for d in .tools/apktool-*; do
  case "$d" in
    *apktool-3.0.2) echo "keep $d" ;;
    *) mv -v "$d" "$A"/ ;;
  esac
done
ls -d .tools/apktool-*                      # 断言：恰好一个
# 权威判据不是 ls，而是代码实际解析到谁：
python3 -c "from ampkit_static.baseline.find_tools import describe_toolchain as d;print(d()['apktool'])"
.tools/apktool-3.0.2/apktool --version      # 实跑一次，别只信 ls
```

> 版本目录名以 part5 实际内容为准（`tar tzf dist/aipk-<VER>-part5-*.tar.gz | grep apktool`）。上面 `3.0.2` 是本次目标值，换版本时改这一处。

### 跑 merge-deploy（⚠️ 不带 part5 时它会静默中止 = M4）

```bash
cd /workspace
bash merge-deploy.sh    # 无口令部署：不要带 AMPKIT_WEB_TOKEN（线上已是无口令直传）
```

正常会解 part1/part4/part5、跑 `deploy.sh`（pip 依赖 + jadx 下载 + 工具链校验 + **生成 `start.sh`**）。

**若分片区没有 part5，脚本会在 `f5=$(shard 5)` 处静默退出**（M4）：日志停在 `解压 aipk-*-part4-*.tar.gz ...`，之后一行都没有，退出码还被管道尾部的 `tail` 掩盖成 0。此时 part1/part4 **已经解开**（`cat VERSION` 已是新版），缺的只是 `[3/6]` 之后：

```bash
cd /workspace && AMPKIT_MAX_APK_MIB=200 bash deploy.sh 2>&1 | tail -45   # 补 [3/6]
mkdir -p /data                                                            # 补 [4/6]
```

判定是否踩中 M4：日志有 `[2/6]` 的解压行、却没有 `⚠️ 无 part5 分片` 那行、也没有 `[3/6]`。
**别用 `bash merge-deploy.sh | tail -N` 看结果** —— 管道会吃掉脚本真实退出码；要 `> log 2>&1; echo RC=$?`。

---

## 5. 重启（治 M2）

`merge-deploy.sh` 的 `[5/6]` 在无 supervisor 容器上**只会打印提示然后成功退出**，老进程原封不动。必须显式重启。

启动链（2026-09-22 实证，容器上读到原文）：
`/data/start-aipk-web.sh` = `set -a; . /data/aipk-web.env; set +a; exec bash /workspace/start.sh`
→ `start.sh`（由 `deploy.sh:110-128` **现场生成**，仓库里没有）→ `exec bash run.sh --serve` → uvicorn 前台。
`/data/aipk-web.env` 只含 `AMPKIT_DATA_DIR`、`AMPKIT_MAX_APK_MIB`（`AMPKIT_WEB_TOKEN` 已删 = 无口令直传）。
**`JADX_BIN` 未设**，靠 `find_jadx()` 的部署树顺序解析（`stages/jadx.py:32-36`：`JADX_BIN` → **`.tools/bin/jadx`** → `.tools/jadx-*/bin/jadx` → PATH → mac fallback）。

```bash
pkill -f "uvicorn ampkit_static.webapp" || true
sleep 3
pgrep -f 'uvicorn.*ampkit' >/dev/null && { pkill -9 -f "uvicorn ampkit_static.webapp"; sleep 2; }
pgrep -f 'uvicorn.*ampkit' >/dev/null && echo "FAIL: 杀不掉" || echo "OK: 已无残留"

# 必须 setsid 脱离 pty，否则通过跳板起的服务会随会话关闭而消失
rm -f /data/aipk-web-restart.log
setsid bash /data/start-aipk-web.sh > /data/aipk-web-restart.log 2>&1 < /dev/null &
sleep 18
tail -14 /data/aipk-web-restart.log     # 期望看到 [READY] Runtime check passed / Application startup complete
```

**断言存活必须用第二次独立调用**（同一次会话里看到进程不算数）：

```bash
ps -eo pid,ppid,lstart,cmd | grep uvicorn | grep -v grep
#   期望 PPID = 1（真正脱离终端）；lstart 是刚刚
curl -sS http://127.0.0.1:8000/openapi.json | python3 -c 'import sys,json;print(json.load(sys.stdin)["info"]["version"])'
curl -sS https://<域名>/openapi.json | …    # 公网入口也要验，回环通不等于入口通
```

⚠️ **`Access token: disabled` 是预期日志**（无口令直传，用户拍板）。若哪天它变成 enabled，说明 `AMPKIT_WEB_TOKEN` 被重新注入，前端行为会变。

---

## 6. 部署后断言（四条，全部机器可判）

前三条查**代码/数据轴**，第四条查**工具版本轴**（0b）。**缺第四条 = 本次事故重演且无人发现。**

```bash
cd /workspace
echo "== A1 VERSION =="; test "$(cat VERSION)" = "<VER>" && echo PASS || echo "FAIL: $(cat VERSION)"

echo "== A2 openapi 版本（证进程真的换了，非仅文件换了）=="
curl -sS http://127.0.0.1:8000/openapi.json | python3 -c "
import sys,json; v=json.load(sys.stdin)['info']['version']
print('PASS' if v=='<VER>' else 'FAIL: '+v)"

echo "== A3 baseline pack revision =="
python3 -c "
import json,sys
r=json.load(open('baseline-pack.json'))['pack_revision']
led=json.load(open('baseline-pack.json'))['counts']['ground_truth_ledger']
ok = r==<REV> and led['verdict_entries']==10 and led['open_entries']==2
print('PASS' if ok else f'FAIL: rev={r} ledger={led}')"

echo "== A4 apktool 实际解析版本（M3 唯一权威判据）=="
python3 -c "
import json,sys
from ampkit_static.baseline.find_tools import describe_toolchain
t=describe_toolchain()
print(json.dumps(t,ensure_ascii=False))
v=t['apktool']['version']
sys.exit(0 if '3.0.2' in v else 1)" && echo PASS || echo "FAIL: apktool 未解析到 3.0.2"

echo "== A5 工具目录唯一性 =="
test "$(ls -d .tools/apktool-* | wc -l)" = "1" && echo PASS || echo "FAIL: 多个 apktool 目录并存"
```

**A2 为什么关键**：`16c89389` 之前 openapi 版本是硬编码字面量 `"2.1.0"`，脏包与干净包在 openapi 上**不可区分**——本次事故取证正是踩了这个陷阱。现在它从 `__version__` 派生，才真正成为「进程是否重启」的鉴别器。**若 A1 PASS 而 A2 FAIL，就是 M2 触发（文件新、进程旧）。**

`<VER>` / `<REV>` 替换为本次目标值（当前：`2.1.14` / `9`）。⚠️ 本脚本**不在 part1 包内**（`tar tzf dist/aipk-<VER>-part1-code.tar.gz | grep -c deploy-verify` = 0，包内 `scripts/` 只有 `render_html_report.py`）——容器上 `/tmp/deploy-verify.sh` 是上一轮传的副本，**每轮必须重传**，否则踩「期望值过期」。

> **2.1.9 换水管轮注意**：web 合规轨已切 baseline-compliance-detect skill scanner（25 项三态 风险/安全/未检测），**双样本对账不再跑老 truth-check**——用 `work/accept-219.sh` 模板（web 提交→findings.json 断言：25 项/三态值域/身份字段/LLM 复核 meta/报告四锚点）。**容器 LLM 复核前提**：`/data/aipk-web.env` 必须带 `AMPKIT_LLM_API_KEY` + `ANTHROPIC_BASE_URL=https://ai-gateway.prod.cai-inc.com/api/biz-ai/ai-llm/anthropic` + `AMPKIT_LLM_MODEL=Bailian-Qwen3.7-Max`（容器默认登录态网关 `ai-platform` 无资源分配会 biz_error 400；复核 never-silent 兜机器轨，判定不受扰但 review 阶段会 failed）。

---

## 7. 功能对账（真样本，不是夹具）

断言全绿**只证明部署一致**，不证明产出正确。必须跑真样本对账：

| 样本 | 期望五档 | 说明 |
|---|---|---|
| **gpcclient 4.80.1**（sha256 `8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63`） | covered **19**｜未检测 **10**｜proxy 1｜NA 1｜floor 6 | **唯一对 M3 有鉴别力的样本**——它含 `assets/A3AEECD8.dex`（魔数 `cf77 4cc7` 加密 blob），apktool 2.9.3 会整体 abort。11 个夹具 APK 全部 `assets_dex=0`，**测不出来**。 |
| B1 夹具真样本 | covered 17｜未检测 12｜proxy 1｜NA 1｜floor 6 | 2.1.0 上线时已逐项一致；对混合包零鉴别力，只作回归基线。 |

⚠️ **期望值随 pack revision 变，别抄旧数**：
- **2.1.9（当前在线，web 合规轨换水管）**：**双样本 25 项三态 安全6｜风险19｜未检测0**（新 skill 引擎，与 GREY 人工核验 25/25 对齐；gpc 政采云 4.80.1 + zlb 浙里报 3.0.3 实证 ACCEPT_RC=OK，job `dc7a90`/`bd458b`；LLM 复核 on〔Bailian-Qwen3.7-Max〕收紧 0 项拒绝 0 项——机器轨已对齐 GREY，复核无可收紧属正常）。web 报告断言：四列清单第 4 列=判定、详情卡 19 risk+6 safe 左侧色条、无「报告信息」段。**老 CLI 轨（ampkit baseline）期望值仍是 rev9 五档 19/10/1/1/6**（CLI 未换管）。
- **rev8（当前，2.1.6）**：gpcclient covered **19**｜未检测 **10**（档位不变，verdict 变：3.1.1/3.1.2 安全→风险、3.1.6 风险→安全〔GAP-9 补跑前置〕、3.2.3 安全→风险——W-1 重拍板 2026-09-24，白名单 {3.1.1,3.1.2,3.1.6,3.2.3}）。**浙里报 3.0.3**（A2，sha256 `cc3733ecc1afb6a4d01e33cb7f596a8a9ddf4f0dbffb529c7b24076adbc6432a`）：covered **19**｜未检测 **10**（3.2.3 未检测→covered/风险，正面命中单面即定案不再依赖 scan 缓存；期望明细 = 夹具 A2 v1.1）。**2.1.7（呈现轮，当前在线）**：pack/判据/真值/账本**零变化** → 期望值与 rev8 完全相同（双样本 19/10/1/1/6），已实证 **vs 2.1.6 基线 diff=∅ 且 hits 总数逐项相等（gpc 367→367 / zlb 355→355）**；新增的只是报告呈现断言（37 个 `### 3.x` finding 块 / 37 危险等级行 / HTML 五锚点 / 无 CVSS / 无 `/workspace`·`/opt/homebrew`·`/usr/local/` 绝对路径）。⚠️ 双样本对账若用 `truth-check-<VER>.sh`：它的 110×15s 轮询窗口会被**其他 web 提交 job 抢占信号量**（两轨共用单信号量串行）而耗尽，打出 `TRUTH_RC=FAIL(<tag>_RC=JOB_queued/running)` —— 那是 harness 超时不是 verdict 漂移；改跑 `work/w217-diff-only.sh`（不提交不轮询，直接吃容器上已有 job 的 matrix.json 做判定）。
- rev6/rev7：covered **19**｜未检测 **10**（gpcclient）—— 3.7.1 撤出 pub 判据后由 `verdict` 改 `open`，一项从 covered 移到未检测。
- rev4/rev5（09-18 祝圣值）：covered 20｜未检测 9。**拿 20 去判 rev6+ 会把正确部署误判为失败。**

事故期在容器上留有的对照证据（`/data/baselines/*/matrix.json`）：

| run | 样本 | 五档 | 判读 |
|---|---|---|---|
| `baseline-20260921100628-70b759` | gpcclient | covered **8**｜未检测 21 | apktool 2.9.3 abort，事故形态 |
| `baseline-20260921173645-fafed5` | gpcclient（同 sha256） | covered **9** | 2.1.0 部署后仍 pre-F1，未修复 |
| `baseline-20260921101229-c7e905` | B1 | covered 17 | 与本机一致 |

**gpcclient 已在容器上**（`/data/uploads/baseline-20260921173645-fafed5.apk`，93 MB，sha256 同上），A 路径对账**无需上传样本**。

```bash
# 走公网入口，顺带验证 nginx 256m/600s（DEC-033）
curl -sS -F "file=@/path/to/gpcclient-4.80.1.apk" \
  https://snow.lingji.cai-inc.com/api/baseline
# 取回 matrix.json 看五档计数与 toolchain 段
curl -sS https://snow.lingji.cai-inc.com/api/scan/<id>/artifact/matrix.json | \
  python3 -c "import sys,json;d=json.load(sys.stdin);print(json.dumps(d.get('toolchain'),ensure_ascii=False,indent=1))"
```

`matrix.json` 的 `toolchain` 段必须是 `{path, version}` 形态且 `apktool.version` = 3.0.2（`1e406c2d` 的 F2 修复就是为了让这个证据落盘）。

---

## 遗留（不阻塞部署，需独立排期）

1. **`_deploy_tree()` 版本选择缺陷**（M3 的根因）：✅ **已修**（`b67b337c`，2026-10-28：按 `_version_key` 数值降序取最高 + 守护 `tests/test_baseline_find_tools_versions.py`）。未落地的后半：glob 命中多个版本时在 `describe_toolchain()` 里显式申报 `ambiguous_versions: [...]`——降序修复后多命中已不致命（最高版确定性胜出），此项降级为可选增强 🟡。
2. **`merge-deploy.sh` 无 supervisor 时的静默成功**（M2）：**仍未修** 🟠。`[5/6]` 失败应让脚本**非零退出**或至少打印醒目「⚠️ 服务未重启，必须手动 pkill + start」，否则 M2 会一直复发。现状靠本 runbook 步骤 5 的人工动作兜底。
3. **本 runbook 的步骤 6 应固化为 `scripts/deploy-verify.sh`** 并纳入 CI/发布检查表：✅ **已建成**（A1~A6；不在 part1 内、每轮重传）。残余缺口：**只断言 apktool 解析版本（A4），无 jadx 解析版本断言**——见遗留 4。
4. **jadx 新旧并存解析漂移（2026-10-29 审计新发现，活体）** 🟠：`find_jadx()` 候选序 = `JADX_BIN` env → **平铺 `.tools/bin/jadx`** → `sorted(glob(".tools/jadx-*/bin/jadx"))`（**字典序**，M3 同款形态；skill 侧 `scan_baseline.py` 同序）。容器实测（2026-10-29，PID 14130）：解析到 `.tools/bin/jadx` = **1.5.0**（09-22 平铺残留），进程环境 `JADX_BIN=` 空，无 `.tools/jadx-*` 目录；而仓内 `945cffdc` 已把 deploy.sh/ci.yml/SBOM/golden 钉到 **1.5.5**（守护 `tests/test_toolchain_pin_sync.py` §6）。即：**生产实跑 1.5.0 = 2.1.13/2.1.14 云端祝圣复验的产出工具**（现行为一致，无当下故障）；但下个发布轮 deploy.sh 会拉 1.5.5 进带版本目录——届时若旧平铺不挪走，`JADX_BIN` 注入路径跑 1.5.5、手动重启路径（`/data/start-aipk-web.sh`，env 无 JADX_BIN）跑 1.5.0，**同一容器两轨解析不同版本**，且 deploy-verify 无 jadx 断言查不出。处置（下个发布轮三件套）：① 部署卫生：挪走旧平铺 `.tools/bin/jadx*` + `.tools/lib/jadx-1.5.0-all.jar`（M3 步骤 4 同款动作）② deploy-verify 增 A4b：jadx 解析版本 = 钉版（`find_jadx()` + `--version`，与 A4 apktool 同构）③ `find_jadx()` 带版本 glob 改数值降序（复用 `_version_key`，勿另造轮子）。**1.5.0→1.5.5 切换本身是 C4 级非零变化**（换反编译器 = 换 semgrep 锚点看到的内容），发布轮需按纪律做切换前后全量 diff + 重验，不能静默生效。
