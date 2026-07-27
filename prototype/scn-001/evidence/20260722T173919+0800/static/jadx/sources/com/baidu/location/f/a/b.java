package com.baidu.location.f.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.DhcpInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.location.f.e;
import com.baidu.location.f.g;
import com.baidu.location.f.k;
import com.bykv.vk.component.ttvideo.player.C;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.baidu.location.f.b.a {
    private Context h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4289b = false;
    private WifiManager e = null;
    private C0072b f = null;
    private k g = null;
    private int i = 2000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4288a = 0;
    private long j = 0;
    private long k = 0;
    private long l = 0;
    private String m = null;
    private final Object n = new Object();
    private final Object o = new Object();
    private Handler p = null;
    private String q = null;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static b f4290a = new b();
    }

    /* JADX INFO: renamed from: com.baidu.location.f.a.b$b, reason: collision with other inner class name */
    private class C0072b extends BroadcastReceiver {
        private C0072b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null) {
                return;
            }
            if ((!com.baidu.location.f.b.a.d || g.h().a(intent)) && intent.getAction().equals("android.net.wifi.SCAN_RESULTS")) {
                b.this.f4288a = System.currentTimeMillis() / 1000;
                b.this.p.post(new Runnable() { // from class: com.baidu.location.f.a.b.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        b.this.i();
                        synchronized (b.this.n) {
                            b.this.n.notifyAll();
                            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                                g.h().a("WifiScan finished, in callback.");
                            }
                        }
                    }
                });
            }
        }
    }

    public static b a() {
        return a.f4290a;
    }

    private k a(k kVar) {
        if (kVar != null) {
            return new k(kVar.f4335a, kVar.f4336b);
        }
        return null;
    }

    public static boolean a(k kVar, k kVar2, float f) {
        if (kVar != null && kVar2 != null) {
            List<ScanResult> list = kVar.f4335a;
            List<ScanResult> list2 = kVar2.f4335a;
            if (list == list2) {
                return true;
            }
            if (list != null && list2 != null) {
                int size = list.size();
                int size2 = list2.size();
                if (size == 0 && size2 == 0) {
                    return true;
                }
                if (size != 0 && size2 != 0) {
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        String str = list.get(i2) != null ? list.get(i2).BSSID : null;
                        if (str != null) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                }
                                String str2 = list2.get(i3) != null ? list2.get(i3).BSSID : null;
                                if (str2 != null && str.equals(str2)) {
                                    i++;
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                    if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                        g.h().a("wifi same!" + (i / size));
                    }
                    if (i >= size * f) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("wpa|wep", 2).matcher(str).find();
    }

    private String b(long j) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.valueOf((int) (j & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 8) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 16) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 24) & 255)));
        return stringBuffer.toString();
    }

    private String b(String str) {
        return str != null ? (str.contains("&") || str.contains(";")) ? str.replace("&", HXBridgeUtil.UNDERLINE_STR).replace(";", HXBridgeUtil.UNDERLINE_STR) : str : str;
    }

    private void g() {
        int i;
        try {
            if (this.e.isWifiEnabled() || this.e.isScanAlwaysAvailable()) {
                this.e.startScan();
                if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                    g.h().a("wifimanager start scan ...");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.j = System.currentTimeMillis();
        synchronized (this.n) {
            try {
                i = this.i;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (i != 0) {
                this.n.wait(i);
            }
        }
    }

    private String h() {
        DhcpInfo dhcpInfo;
        WifiManager wifiManager = this.e;
        if (wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) {
            return null;
        }
        return b(dhcpInfo.gateway);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        WifiManager wifiManager = this.e;
        if (wifiManager == null) {
            return;
        }
        try {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (scanResults != null && scanResults.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    long j = 0;
                    for (int i = 0; i < scanResults.size(); i++) {
                        if (i == 0) {
                            try {
                                j = (jCurrentTimeMillis - scanResults.get(0).timestamp) / C.MICROS_PER_SECOND;
                            } catch (Exception e) {
                                e.printStackTrace();
                                j = 0;
                            }
                            sb.append(scanResults.get(0).BSSID + ";" + Math.abs(scanResults.get(0).level) + ";" + scanResults.get(0).SSID.trim() + ";" + scanResults.get(0).frequency + ";" + j + HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                        }
                        sb.append(scanResults.get(i).BSSID + ";" + Math.abs(scanResults.get(i).level) + ";" + scanResults.get(i).SSID.trim() + ";" + scanResults.get(i).frequency + ";" + (((jCurrentTimeMillis - scanResults.get(i).timestamp) / C.MICROS_PER_SECOND) - j) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    }
                    sb.append("\t");
                    sb.append(simpleDateFormat.format(new Date(jCurrentTimeMillis)));
                    sb.append("\t");
                    sb.append(jCurrentTimeMillis);
                    sb.append("\tnull\n");
                    g.h().a(sb.toString());
                }
            }
            if (scanResults != null) {
                k kVar = new k(scanResults, System.currentTimeMillis());
                synchronized (this.o) {
                    k kVar2 = this.g;
                    if (kVar2 == null || !a(kVar, kVar2)) {
                        this.g = kVar;
                    }
                }
            }
        } catch (Exception e2) {
            if (com.baidu.location.f.b.a.f4293c) {
                e2.printStackTrace();
            }
        }
    }

    public k a(long j) {
        e eVarH;
        String str;
        if (this.e != null && j < 2147483647L) {
            boolean z = com.baidu.location.f.b.a.f4293c;
            if (z && com.baidu.location.f.b.a.d) {
                g.h().a("Wi-Fi diffTime = " + j + "mLastDiffTime = " + this.k);
            }
            if (j == this.k) {
                if (z && com.baidu.location.f.b.a.d) {
                    g.h().a("System.currentTimeMillis() = " + System.currentTimeMillis() + "wifi diffTime = " + j + ", mScanTime = " + this.j);
                }
                if (System.currentTimeMillis() - this.j > j) {
                    if (z && com.baidu.location.f.b.a.d) {
                        eVarH = g.h();
                        str = "time is over";
                        eVarH.a(str);
                    }
                    g();
                }
            } else {
                if (z && com.baidu.location.f.b.a.d) {
                    eVarH = g.h();
                    str = "diffTime is changed";
                    eVarH.a(str);
                }
                g();
            }
        }
        this.k = j;
        return this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x02b3 A[Catch: Exception -> 0x04e5, Error -> 0x04e7, TryCatch #7 {Error -> 0x04e7, blocks: (B:100:0x01f9, B:107:0x0211, B:109:0x0217, B:111:0x0223, B:113:0x0233, B:149:0x0322, B:131:0x02af, B:133:0x02b3, B:121:0x0268, B:123:0x026e, B:125:0x027a, B:127:0x028a, B:136:0x02bc, B:138:0x02c4, B:140:0x02c8, B:141:0x02eb, B:150:0x032e, B:152:0x033b, B:155:0x035a, B:157:0x0362, B:159:0x036d, B:163:0x037c, B:165:0x0386, B:167:0x0392, B:170:0x03a6, B:177:0x03ca, B:164:0x0383, B:179:0x03d2, B:181:0x03ea, B:185:0x03fd, B:188:0x0417, B:190:0x041d, B:192:0x042c, B:193:0x0444, B:195:0x044a, B:197:0x0452, B:201:0x046e, B:198:0x045b, B:200:0x0468, B:202:0x0472, B:204:0x0476, B:206:0x047a, B:207:0x0497, B:209:0x04a0, B:211:0x04c0, B:215:0x04cf, B:217:0x04d4, B:218:0x04de), top: B:249:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02b8 A[PHI: r6 r7
      0x02b8: PHI (r6v50 char) = (r6v48 char), (r6v48 char), (r6v48 char), (r6v48 char), (r6v54 char) binds: [B:119:0x0264, B:122:0x026c, B:124:0x0278, B:126:0x0288, B:115:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r7v22 java.util.Random) = 
      (r7v20 java.util.Random)
      (r7v20 java.util.Random)
      (r7v20 java.util.Random)
      (r7v20 java.util.Random)
      (r7v24 java.util.Random)
     binds: [B:119:0x0264, B:122:0x026c, B:124:0x0278, B:126:0x0288, B:115:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x033b A[Catch: Exception -> 0x04e5, Error -> 0x04e7, TryCatch #7 {Error -> 0x04e7, blocks: (B:100:0x01f9, B:107:0x0211, B:109:0x0217, B:111:0x0223, B:113:0x0233, B:149:0x0322, B:131:0x02af, B:133:0x02b3, B:121:0x0268, B:123:0x026e, B:125:0x027a, B:127:0x028a, B:136:0x02bc, B:138:0x02c4, B:140:0x02c8, B:141:0x02eb, B:150:0x032e, B:152:0x033b, B:155:0x035a, B:157:0x0362, B:159:0x036d, B:163:0x037c, B:165:0x0386, B:167:0x0392, B:170:0x03a6, B:177:0x03ca, B:164:0x0383, B:179:0x03d2, B:181:0x03ea, B:185:0x03fd, B:188:0x0417, B:190:0x041d, B:192:0x042c, B:193:0x0444, B:195:0x044a, B:197:0x0452, B:201:0x046e, B:198:0x045b, B:200:0x0468, B:202:0x0472, B:204:0x0476, B:206:0x047a, B:207:0x0497, B:209:0x04a0, B:211:0x04c0, B:215:0x04cf, B:217:0x04d4, B:218:0x04de), top: B:249:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03d2 A[Catch: Exception -> 0x04e5, Error -> 0x04e7, TryCatch #7 {Error -> 0x04e7, blocks: (B:100:0x01f9, B:107:0x0211, B:109:0x0217, B:111:0x0223, B:113:0x0233, B:149:0x0322, B:131:0x02af, B:133:0x02b3, B:121:0x0268, B:123:0x026e, B:125:0x027a, B:127:0x028a, B:136:0x02bc, B:138:0x02c4, B:140:0x02c8, B:141:0x02eb, B:150:0x032e, B:152:0x033b, B:155:0x035a, B:157:0x0362, B:159:0x036d, B:163:0x037c, B:165:0x0386, B:167:0x0392, B:170:0x03a6, B:177:0x03ca, B:164:0x0383, B:179:0x03d2, B:181:0x03ea, B:185:0x03fd, B:188:0x0417, B:190:0x041d, B:192:0x042c, B:193:0x0444, B:195:0x044a, B:197:0x0452, B:201:0x046e, B:198:0x045b, B:200:0x0468, B:202:0x0472, B:204:0x0476, B:206:0x047a, B:207:0x0497, B:209:0x04a0, B:211:0x04c0, B:215:0x04cf, B:217:0x04d4, B:218:0x04de), top: B:249:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x032e A[EDGE_INSN: B:255:0x032e->B:150:0x032e BREAK  A[LOOP:0: B:41:0x00cb->B:149:0x0322], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(int r36, boolean r37, com.baidu.location.f.k r38, int r39) {
        /*
            Method dump skipped, instruction units count: 1274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.b.a(int, boolean, com.baidu.location.f.k, int):java.lang.String");
    }

    public synchronized String a(WifiInfo wifiInfo, String str) {
        if (wifiInfo == null && str == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.l > 1000) {
            if (wifiInfo != null) {
                this.m = wifiInfo.getBSSID();
            } else {
                this.m = str;
            }
            this.l = jCurrentTimeMillis;
        }
        return this.m;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(com.baidu.location.f.k r27, int r28, java.lang.String r29, boolean r30, int r31) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.b.a(com.baidu.location.f.k, int, java.lang.String, boolean, int):java.lang.String");
    }

    public void a(int i) {
        this.i = i;
    }

    public void a(Context context, List<String> list) {
        if (this.f4289b) {
            return;
        }
        this.h = context;
        this.e = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.f = new C0072b();
        if (this.p == null) {
            this.p = new Handler(Looper.getMainLooper());
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (!list.contains("android.net.wifi.SCAN_RESULTS")) {
            list.add("android.net.wifi.SCAN_RESULTS");
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.h.registerReceiver(this.f, new IntentFilter(it.next()));
            }
        } catch (Exception e) {
            if (com.baidu.location.f.b.a.f4293c) {
                e.printStackTrace();
            }
        }
        this.f4289b = true;
        if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
            g.h().a("wifimanager start ...");
        }
    }

    public boolean a(k kVar, k kVar2) {
        List<ScanResult> list = kVar.f4335a;
        if (list == null || kVar2 == null || kVar2.f4335a == null) {
            return false;
        }
        int iMin = Math.min(list.size(), kVar2.f4335a.size());
        for (int i = 0; i < iMin; i++) {
            try {
                if (kVar.f4335a.get(i) != null) {
                    String str = kVar.f4335a.get(i).BSSID;
                    String str2 = kVar2.f4335a.get(i).BSSID;
                    if (!TextUtils.isEmpty(str) && !str.equals(str2)) {
                        return false;
                    }
                }
            } catch (Exception e) {
                if (com.baidu.location.f.b.a.f4293c) {
                    e.printStackTrace();
                }
                return false;
            }
        }
        return true;
    }

    public void b() {
        if (this.f4289b) {
            try {
                this.h.unregisterReceiver(this.f);
                this.f4288a = 0L;
            } catch (Exception e) {
                if (com.baidu.location.f.b.a.f4293c) {
                    e.printStackTrace();
                }
            }
            this.f = null;
            this.e = null;
            this.f4289b = false;
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                g.h().a("wifimanager stop ...");
            }
        }
    }

    public long c() {
        return this.j;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0030 -> B:22:0x0035). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0032 -> B:22:0x0035). Please report as a decompilation issue!!! */
    public k d() {
        k kVarA;
        synchronized (this.o) {
            kVarA = a(this.g);
        }
        if (kVarA == null || !kVarA.b()) {
            try {
                WifiManager wifiManager = this.e;
                kVarA = wifiManager != null ? new k(wifiManager.getScanResults(), this.j) : new k(null, 0L);
            } catch (Exception e) {
                if (com.baidu.location.f.b.a.f4293c) {
                    e.printStackTrace();
                }
            }
        }
        return kVarA;
    }

    public String e() {
        StringBuffer stringBuffer = new StringBuffer();
        WifiInfo wifiInfoF = a().f();
        String strA = a(wifiInfoF, (String) null);
        if (wifiInfoF == null || strA == null) {
            return null;
        }
        String strReplace = strA.replace(Constants.COLON_SEPARATOR, "");
        int rssi = wifiInfoF.getRssi();
        String strH = a().h();
        if (rssi < 0) {
            rssi = -rssi;
        }
        if (strReplace == null || rssi >= 100 || "020000000000".equals(strReplace)) {
            return null;
        }
        stringBuffer.append("&wf=");
        stringBuffer.append(strReplace);
        stringBuffer.append(";");
        stringBuffer.append("" + rssi + ";");
        String ssid = wifiInfoF.getSSID();
        if (ssid != null && (ssid.contains("&") || ssid.contains(";"))) {
            ssid = ssid.replace("&", HXBridgeUtil.UNDERLINE_STR);
        }
        stringBuffer.append(ssid);
        stringBuffer.append("&wf_n=1");
        if (strH != null) {
            stringBuffer.append("&wf_gw=");
            stringBuffer.append(strH);
        }
        return stringBuffer.toString();
    }

    public WifiInfo f() {
        try {
            WifiManager wifiManager = this.e;
            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            String strA = a(connectionInfo, (String) null);
            if (connectionInfo != null && strA != null && connectionInfo.getRssi() > -100) {
                String strReplace = strA.replace(Constants.COLON_SEPARATOR, "");
                if (!"000000000000".equals(strReplace) && !"".equals(strReplace)) {
                    if (!"020000000000".equals(strReplace)) {
                        return connectionInfo;
                    }
                }
            }
        } catch (Error | Exception unused) {
        }
        return null;
    }
}
