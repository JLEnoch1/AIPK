package com.netease.nimlib.network;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f15834a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f15835b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f15836c;
    private String d;
    private Pair<String, Integer> e;
    private int f;
    private int g;

    public c(String str, int i, String str2, int i2, int i3, b bVar) {
        this.f15836c = null;
        this.e = null;
        this.f = 1;
        this.g = 3;
        this.d = str;
        this.e = new Pair<>(str2, Integer.valueOf(i2));
        if (i > 1) {
            this.f = i;
        }
        if (i3 > 3) {
            this.g = i3;
        }
        this.f15836c = bVar;
    }

    private void c() {
        boolean zA = a(this.d);
        Pair<String, Integer> pair = this.e;
        if (pair == null) {
            a(zA);
            return;
        }
        if (!zA) {
            zA = a((String) pair.first, ((Integer) pair.second).intValue());
        }
        a(zA);
    }

    public boolean a() {
        return this.f15834a;
    }

    public void b() {
        this.f15835b = true;
        this.f15836c = null;
        this.f15834a = false;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f15835b) {
            return;
        }
        this.f15834a = true;
        try {
            c();
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.b("NetworkCheckTask", "checkNetwork error", th);
        }
        this.f15834a = false;
    }

    private void a(boolean z) {
        b bVar = this.f15836c;
        if (bVar != null) {
            bVar.onNetworkCheckResult(z);
        }
    }

    private boolean a(String str, int i) {
        boolean zIsConnected;
        if (i == 0) {
            i = 80;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "telnet start host: " + str + " port: " + i);
        Socket socket = new Socket();
        try {
            socket.connect(new InetSocketAddress(str, i), this.g * 1000);
            zIsConnected = socket.isConnected();
        } catch (Throwable th) {
            try {
                com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "telnet error", th);
                try {
                    socket.close();
                } catch (Throwable th2) {
                    com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "telnet close error", th2);
                }
                zIsConnected = false;
            } finally {
                try {
                    socket.close();
                } catch (Throwable th3) {
                    com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "telnet close error", th3);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("telnet connect ");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i);
        sb.append(zIsConnected ? " success" : " failed!!!");
        sb.append(" cost: ");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", sb.toString());
        return zIsConnected;
    }

    private JSONObject b(String str) {
        int iIndexOf;
        int iIndexOf2;
        JSONObject jSONObject = new JSONObject();
        try {
            if (str.contains("0% packet loss")) {
                int iIndexOf3 = str.indexOf("/mdev = ");
                if (iIndexOf3 == -1 || (iIndexOf2 = str.indexOf(" ms\n", iIndexOf3)) == -1) {
                    return null;
                }
                String[] strArrSplit = str.substring(iIndexOf3 + 8, iIndexOf2).split(HXBridgeUtil.SPLIT_MARK);
                if (strArrSplit.length != 4) {
                    return null;
                }
                jSONObject.put("min", Double.valueOf(strArrSplit[0]));
                jSONObject.put("avg", Double.valueOf(strArrSplit[1]));
                jSONObject.put("max", Double.valueOf(strArrSplit[2]));
                jSONObject.put("mdev", Double.valueOf(strArrSplit[3]));
                jSONObject.put("loss", 0);
            } else if (str.contains("100% packet loss")) {
                jSONObject.put("loss", 100);
            } else {
                if (str.contains("% packet loss")) {
                    int iIndexOf4 = str.indexOf("/mdev = ");
                    if (iIndexOf4 == -1 || (iIndexOf = str.indexOf(" ms\n", iIndexOf4)) == -1) {
                        return null;
                    }
                    String strSubstring = str.substring(iIndexOf4 + 8, iIndexOf);
                    String[] strArrSplit2 = strSubstring.split(HXBridgeUtil.SPLIT_MARK);
                    if (strArrSplit2.length != 4) {
                        return null;
                    }
                    int iIndexOf5 = strSubstring.indexOf("% packet loss");
                    int iIndexOf6 = strSubstring.indexOf("received");
                    if (iIndexOf5 != -1 && iIndexOf6 != -1) {
                        String strTrim = strSubstring.substring(iIndexOf6 + 10, iIndexOf5).trim();
                        jSONObject.put("min", Double.valueOf(strArrSplit2[0]));
                        jSONObject.put("avg", Double.valueOf(strArrSplit2[1]));
                        jSONObject.put("max", Double.valueOf(strArrSplit2[2]));
                        jSONObject.put("mdev", Double.valueOf(strArrSplit2[3]));
                        jSONObject.put("loss", Integer.valueOf(strTrim));
                    }
                    return null;
                }
                if (str.contains("ping") && str.contains(com.taobao.agoo.a.a.b.JSON_SUCCESS)) {
                    jSONObject.put("result", "ping success");
                } else if (str.contains("failed")) {
                    jSONObject.put("result", "failed");
                }
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "getPingStatus error", th);
        }
        return jSONObject;
    }

    private boolean a(String str) {
        JSONObject jSONObjectB;
        int iWaitFor;
        BufferedReader bufferedReader;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "ping start host: " + str);
        StringBuilder sb = new StringBuilder();
        try {
            Process processStart = new ProcessBuilder("/system/bin/ping", "-c", "1", "-w", this.f + "", str).start();
            iWaitFor = processStart.waitFor();
            bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
        } catch (Throwable th) {
            th = th;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line + "\n");
            com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "ping host error", th);
            jSONObjectB = null;
            com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "ping result: " + z + " cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " content = " + jSONObjectB);
            return z;
        }
        if (iWaitFor == 0) {
            try {
                sb.append("ping " + str + " success\n");
                z = true;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "ping host error", th);
                jSONObjectB = null;
            }
        } else {
            sb.append("ping " + str + " failed\n");
        }
        jSONObjectB = b(sb.toString());
        com.netease.nimlib.log.c.b.a.d("NetworkCheckTask", "ping result: " + z + " cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " content = " + jSONObjectB);
        return z;
    }
}
