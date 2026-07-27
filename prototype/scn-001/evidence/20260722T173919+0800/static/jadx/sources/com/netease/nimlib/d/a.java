package com.netease.nimlib.d;

import android.text.TextUtils;
import com.netease.nimlib.o.l;
import com.netease.nimlib.push.net.lbs.IPVersion;
import com.netease.nimlib.push.packet.asymmetric.AsymmetricType;
import com.netease.nimlib.push.packet.symmetry.SymmetryType;
import com.netease.nimlib.sdk.NimHandshakeType;
import com.netease.nimlib.sdk.ServerAddresses;
import com.umeng.analytics.pro.bt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f15026a;

    public static ServerAddresses a() {
        return d();
    }

    public static String b() {
        return f15026a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059 A[Catch: IOException -> 0x005c, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x005c, blocks: (B:15:0x0043, B:30:0x0059), top: B:51:0x000b }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.StringBuffer] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String c() throws java.lang.Throwable {
        /*
            java.lang.String r0 = "server.conf"
            android.content.Context r1 = com.netease.nimlib.c.b()
            android.content.res.AssetManager r1 = r1.getAssets()
            r2 = 0
            java.lang.String r3 = ""
            java.lang.String[] r3 = r1.list(r3)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            java.util.List r3 = java.util.Arrays.asList(r3)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            boolean r3 = r3.contains(r0)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            if (r3 != 0) goto L1c
            return r2
        L1c:
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            java.io.InputStream r0 = r1.open(r0)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            r0.<init>()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
        L2f:
            java.lang.String r1 = r3.readLine()     // Catch: java.io.IOException -> L47 java.lang.Throwable -> L49
            if (r1 == 0) goto L39
            r0.append(r1)     // Catch: java.io.IOException -> L47 java.lang.Throwable -> L49
            goto L2f
        L39:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.io.IOException -> L47 java.lang.Throwable -> L49
            if (r1 == 0) goto L43
            r3.close()     // Catch: java.io.IOException -> L42
        L42:
            return r2
        L43:
            r3.close()     // Catch: java.io.IOException -> L5c
            goto L5c
        L47:
            r1 = move-exception
            goto L4e
        L49:
            r0 = move-exception
            r2 = r3
            goto L61
        L4c:
            r1 = move-exception
            r0 = r2
        L4e:
            r2 = r3
            goto L54
        L50:
            r0 = move-exception
            goto L61
        L52:
            r1 = move-exception
            r0 = r2
        L54:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L50
            if (r2 == 0) goto L5c
            r2.close()     // Catch: java.io.IOException -> L5c
        L5c:
            java.lang.String r0 = r0.toString()
            return r0
        L61:
            if (r2 == 0) goto L66
            r2.close()     // Catch: java.io.IOException -> L66
        L66:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.d.a.c():java.lang.String");
    }

    private static ServerAddresses d() throws Throwable {
        ServerAddresses serverAddresses = new ServerAddresses();
        String strC = c();
        if (TextUtils.isEmpty(strC)) {
            return null;
        }
        JSONObject jSONObjectA = l.a(strC);
        if (jSONObjectA == null) {
            return serverAddresses;
        }
        serverAddresses.handshakeType = NimHandshakeType.value(jSONObjectA.optInt("hand_shake_type", NimHandshakeType.V1.getValue()));
        serverAddresses.module = jSONObjectA.optString(bt.e);
        serverAddresses.publicKeyVersion = jSONObjectA.optInt("version", 0);
        serverAddresses.lbs = jSONObjectA.optString("lbs");
        serverAddresses.defaultLink = jSONObjectA.optString("link");
        serverAddresses.nosUploadLbs = jSONObjectA.optString("nos_lbs");
        serverAddresses.nosUploadDefaultLink = jSONObjectA.optString("nos_uploader");
        serverAddresses.nosUpload = jSONObjectA.optString("nos_uploader_host");
        serverAddresses.nosSupportHttps = jSONObjectA.optBoolean("https_enabled");
        serverAddresses.nosDownloadUrlFormat = jSONObjectA.optString("nos_downloader");
        serverAddresses.nosDownload = jSONObjectA.optString("nos_accelerate_host");
        serverAddresses.nosDownloadSet = com.netease.nimlib.o.f.a(jSONObjectA.optJSONArray("nos_accelerate_host_list"));
        serverAddresses.nosCdnEnable = jSONObjectA.optBoolean("nos_cdn_enable");
        serverAddresses.nosAccess = jSONObjectA.optString("nos_accelerate");
        serverAddresses.ntServerAddress = jSONObjectA.optString("nt_server");
        serverAddresses.dedicatedClusteFlag = jSONObjectA.optInt("dedicated_cluste_flag");
        serverAddresses.negoKeyNeca = AsymmetricType.value(jSONObjectA.optInt("nego_key_neca", AsymmetricType.RSA.getValue()));
        serverAddresses.negoKeyEncaKeyVersion = jSONObjectA.optInt("nego_key_enca_key_version");
        serverAddresses.negoKeyEncaKeyParta = jSONObjectA.optString("nego_key_enca_key_parta");
        serverAddresses.negoKeyEncaKeyPartb = jSONObjectA.optString("nego_key_enca_key_partb");
        serverAddresses.commEnca = SymmetryType.value(jSONObjectA.optInt("comm_enca", SymmetryType.RC4.getValue()));
        serverAddresses.linkIpv6 = jSONObjectA.optString("link_ipv6");
        serverAddresses.ipProtocolVersion = IPVersion.value(jSONObjectA.optInt("ip_protocol_version", IPVersion.IPV4.getValue()));
        serverAddresses.probeIpv4Url = jSONObjectA.optString("probe_ipv4_url");
        serverAddresses.probeIpv6Url = jSONObjectA.optString("probe_ipv6_url");
        f15026a = jSONObjectA.optString("appkey");
        a(serverAddresses);
        return serverAddresses;
    }

    private static void a(ServerAddresses serverAddresses) {
        serverAddresses.module = TextUtils.isEmpty(serverAddresses.module) ? null : serverAddresses.module;
        serverAddresses.lbs = TextUtils.isEmpty(serverAddresses.lbs) ? null : serverAddresses.lbs;
        serverAddresses.defaultLink = TextUtils.isEmpty(serverAddresses.defaultLink) ? null : serverAddresses.defaultLink;
        serverAddresses.nosUploadLbs = TextUtils.isEmpty(serverAddresses.nosUploadLbs) ? null : serverAddresses.nosUploadLbs;
        serverAddresses.nosUploadDefaultLink = TextUtils.isEmpty(serverAddresses.nosUploadDefaultLink) ? null : serverAddresses.nosUploadDefaultLink;
        serverAddresses.nosUpload = TextUtils.isEmpty(serverAddresses.nosUpload) ? null : serverAddresses.nosUpload;
        serverAddresses.nosDownloadUrlFormat = TextUtils.isEmpty(serverAddresses.nosDownloadUrlFormat) ? null : serverAddresses.nosDownloadUrlFormat;
        serverAddresses.nosDownload = TextUtils.isEmpty(serverAddresses.nosDownload) ? null : serverAddresses.nosDownload;
        serverAddresses.nosAccess = TextUtils.isEmpty(serverAddresses.nosAccess) ? null : serverAddresses.nosAccess;
        serverAddresses.ntServerAddress = TextUtils.isEmpty(serverAddresses.ntServerAddress) ? null : serverAddresses.ntServerAddress;
        serverAddresses.negoKeyEncaKeyParta = TextUtils.isEmpty(serverAddresses.negoKeyEncaKeyParta) ? null : serverAddresses.negoKeyEncaKeyParta;
        serverAddresses.negoKeyEncaKeyPartb = TextUtils.isEmpty(serverAddresses.negoKeyEncaKeyPartb) ? null : serverAddresses.negoKeyEncaKeyPartb;
        serverAddresses.linkIpv6 = TextUtils.isEmpty(serverAddresses.linkIpv6) ? null : serverAddresses.linkIpv6;
        serverAddresses.probeIpv4Url = TextUtils.isEmpty(serverAddresses.probeIpv4Url) ? null : serverAddresses.probeIpv4Url;
        serverAddresses.probeIpv6Url = TextUtils.isEmpty(serverAddresses.probeIpv6Url) ? null : serverAddresses.probeIpv6Url;
        f15026a = TextUtils.isEmpty(f15026a) ? null : f15026a;
    }
}
