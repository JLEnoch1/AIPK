package com.netease.nimlib.d;

import android.content.res.AssetManager;
import android.text.TextUtils;
import com.netease.nimlib.o.l;
import com.netease.nimlib.push.net.lbs.IPVersion;
import com.netease.nimlib.push.packet.asymmetric.AsymmetricType;
import com.netease.nimlib.push.packet.symmetry.SymmetryType;
import com.netease.nimlib.sdk.NimHandshakeType;
import com.netease.nimlib.sdk.ServerAddresses;
import com.umeng.analytics.pro.bt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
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
    */
    private static String c() throws Throwable {
        StringBuffer stringBuffer;
        StringBuffer stringBuffer2;
        ?? r0 = "server.conf";
        AssetManager assets = com.netease.nimlib.c.b().getAssets();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
                stringBuffer = null;
            }
        } catch (IOException unused) {
        }
        if (!Arrays.asList(assets.list("")).contains("server.conf")) {
            return null;
        }
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(assets.open("server.conf")));
        try {
            try {
                stringBuffer2 = new StringBuffer();
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            stringBuffer2 = null;
        }
        while (true) {
            try {
                String line = bufferedReader2.readLine();
                if (line == null) {
                    break;
                }
                stringBuffer2.append(line);
            } catch (IOException e3) {
                e = e3;
                bufferedReader = bufferedReader2;
                stringBuffer = stringBuffer2;
                e.printStackTrace();
                r0 = stringBuffer;
                if (bufferedReader != null) {
                }
            }
            return r0.toString();
        }
        if (TextUtils.isEmpty(stringBuffer2)) {
            try {
                bufferedReader2.close();
            } catch (IOException unused3) {
            }
            return null;
        }
        bufferedReader2.close();
        r0 = stringBuffer2;
        return r0.toString();
        e.printStackTrace();
        r0 = stringBuffer;
        if (bufferedReader != null) {
            bufferedReader.close();
            r0 = stringBuffer;
        }
        return r0.toString();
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
