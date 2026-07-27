package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class kt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f8148a = false;
    private static volatile String ae = null;
    private static volatile String av = null;
    private static volatile String az = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile TelephonyManager f8149c = null;
    private static volatile boolean ch = false;
    private static volatile String cw = null;
    private static volatile boolean ed = false;
    private static volatile boolean f = false;
    private static volatile String g = null;
    private static volatile boolean gq = false;
    private static volatile WifiManager gx = null;
    private static volatile boolean h = false;
    private static volatile String i = null;
    private static String j = null;
    private static volatile String jy = null;
    private static volatile boolean l = false;
    private static volatile boolean la = false;
    private static volatile String m = null;
    private static volatile String mi = null;
    private static volatile WifiInfo n = null;
    private static volatile boolean p = false;
    private static volatile String r = null;
    private static volatile boolean s = false;
    private static volatile long uf = 0;
    private static volatile String up = null;
    private static volatile boolean v = false;
    private static volatile String w = null;
    private static volatile String wq = null;
    private static volatile String ws = null;
    private static volatile boolean x = false;
    private static volatile String xt = "";
    private static AtomicBoolean tl = new AtomicBoolean(false);
    private static volatile String oq = "";
    private static volatile String qv = "";
    private static volatile boolean vl = true;
    private static volatile String kt = null;
    private static AtomicBoolean tj = new AtomicBoolean(false);
    private static AtomicBoolean rn = new AtomicBoolean(false);

    @SuppressLint({"HardwareIds"})
    public static String ae() {
        if (!TextUtils.isEmpty(up)) {
            return up;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        return j(rVarW, rVarW != null && rVarW.cw());
    }

    public static boolean av() {
        if (p) {
            return vl;
        }
        synchronized (kt.class) {
            if (p) {
                return vl;
            }
            try {
                int simState = j().getSimState();
                if (1 == simState) {
                    vl = false;
                }
                if (simState == 0) {
                    vl = false;
                }
                p = true;
            } catch (Throwable unused) {
            }
            return vl;
        }
    }

    public static String az() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if (rVarW != null && !rVarW.cw()) {
            return "";
        }
        if (!TextUtils.isEmpty(oq)) {
            return oq;
        }
        if (l) {
            return oq;
        }
        synchronized (kt.class) {
            if (l) {
                return oq;
            }
            TelephonyManager telephonyManagerJ = j();
            if (telephonyManagerJ == null) {
                return oq;
            }
            try {
                oq = telephonyManagerJ.getSimOperator();
            } catch (Throwable unused) {
            }
            l = true;
            return oq;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    @android.annotation.SuppressLint({"TrulyRandom", "HardwareIds"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static synchronized java.lang.String c() {
        /*
            java.lang.Class<com.bytedance.sdk.openadsdk.core.kt> r0 = com.bytedance.sdk.openadsdk.core.kt.class
            monitor-enter(r0)
            android.content.Context r1 = com.bytedance.sdk.openadsdk.core.v.getContext()     // Catch: java.lang.Throwable -> L2b
            r2 = 0
            if (r1 != 0) goto Lc
            monitor-exit(r0)
            return r2
        Lc:
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Exception -> L19 java.lang.Throwable -> L2b
            java.lang.String r3 = "android_id"
            java.lang.String r2 = android.provider.Settings.Secure.getString(r1, r3)     // Catch: java.lang.Exception -> L19 java.lang.Throwable -> L2b
            r1 = 1
            com.bytedance.sdk.openadsdk.core.kt.f = r1     // Catch: java.lang.Exception -> L19 java.lang.Throwable -> L2b
        L19:
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L2b
            if (r1 != 0) goto L27
            int r1 = r2.length()     // Catch: java.lang.Throwable -> L2b
            r3 = 13
            if (r1 >= r3) goto L29
        L27:
            java.lang.String r2 = ""
        L29:
            monitor-exit(r0)
            return r2
        L2b:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.kt.c():java.lang.String");
    }

    private static synchronized void ed() {
        String strValueOf;
        String strValueOf2;
        if (ed) {
            return;
        }
        if (Build.VERSION.SDK_INT < 22) {
            return;
        }
        synchronized (kt.class) {
            ed = true;
            SubscriptionManager subscriptionManager = (SubscriptionManager) v.getContext().getSystemService("telephony_subscription_service");
            if (subscriptionManager.getActiveSubscriptionInfoCount() < 2) {
                return;
            }
            List activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList();
            if (activeSubscriptionInfoList.size() < 2) {
                return;
            }
            for (int i2 = 0; i2 < 2; i2++) {
                SubscriptionInfo subscriptionInfo = (SubscriptionInfo) activeSubscriptionInfoList.get(i2);
                if (Build.VERSION.SDK_INT >= 29) {
                    strValueOf = subscriptionInfo.getMccString();
                    strValueOf2 = subscriptionInfo.getMncString();
                } else {
                    strValueOf = String.valueOf(subscriptionInfo.getMcc());
                    strValueOf2 = String.valueOf(subscriptionInfo.getMnc());
                }
                if (i2 == 0) {
                    if (!TextUtils.isEmpty(strValueOf)) {
                        jy = strValueOf;
                    }
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        az = strValueOf2;
                    }
                } else {
                    if (!TextUtils.isEmpty(strValueOf)) {
                        ws = strValueOf;
                    }
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        av = strValueOf2;
                    }
                }
            }
        }
    }

    public static String f() {
        if (!TextUtils.isEmpty(kt)) {
            return kt;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        return (rVarW == null || rVarW.r()) ? n() : rVarW.qv();
    }

    public static String g() {
        if (!TextUtils.isEmpty(m)) {
            return m;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if (rVarW == null || (rVarW.r() && rVarW.j())) {
            return rn();
        }
        return null;
    }

    private static String gq() {
        if (f8148a) {
            return g;
        }
        synchronized (kt.class) {
            if (f8148a) {
                return g;
            }
            if (x) {
                return up;
            }
            TelephonyManager telephonyManagerJ = j();
            if (telephonyManagerJ == null) {
                return g;
            }
            try {
                g = telephonyManagerJ.getSubscriberId();
            } catch (Throwable unused) {
            }
            f8148a = true;
            return g;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void gx() {
        String strUp = up("wlan0");
        if (TextUtils.isEmpty(strUp)) {
            strUp = up("eth0");
        }
        if (TextUtils.isEmpty(strUp)) {
            strUp = "DU:MM:YA:DD:RE:SS";
        }
        com.bytedance.sdk.openadsdk.core.cw.r.j().r("mac_address", strUp);
        com.bytedance.sdk.openadsdk.core.cw.r.j().r("new_mac_address", com.bytedance.sdk.component.utils.j.xt(strUp));
        kt = strUp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h() {
        synchronized (kt.class) {
            if (f) {
                return;
            }
            r = c();
            com.bytedance.sdk.openadsdk.tools.xt.xt(9, r);
        }
    }

    public static String i() {
        try {
            uf();
            if (!TextUtils.isEmpty(jy)) {
                return jy;
            }
            if (!j(uf, 60000L)) {
                return wq;
            }
            if (!av()) {
                return null;
            }
            int i2 = v.getContext().getResources().getConfiguration().mcc;
            String strValueOf = i2 != 0 ? String.valueOf(i2) : jy;
            wq = strValueOf;
            uf = System.currentTimeMillis();
            return strValueOf;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static TelephonyManager j() {
        if (f8149c != null) {
            return f8149c;
        }
        synchronized (kt.class) {
            if (f8149c != null) {
                return f8149c;
            }
            f8149c = (TelephonyManager) v.getContext().getSystemService("phone");
            return f8149c;
        }
    }

    public static String jy() {
        if (!com.bytedance.sdk.openadsdk.core.r.j.tl()) {
            return r("02:00:00:00:00:00");
        }
        new com.bytedance.sdk.openadsdk.core.r.xt("device_get_bssid").j(3).xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.kt.4
            @Override // java.lang.Runnable
            public void run() {
                String unused = kt.ae = kt.r("02:00:00:00:00:00");
            }
        });
        return TextUtils.isEmpty(ae) ? "02:00:00:00:00:00" : ae;
    }

    public static String kt() {
        uf();
        return av;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void la() {
        synchronized (kt.class) {
            if (v) {
                return;
            }
            if (x) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.core.x.xt.j(v.getContext(), "android.permission.READ_PHONE_STATE") == 0) {
                x = true;
                TelephonyManager telephonyManagerJ = j();
                if (telephonyManagerJ == null) {
                    return;
                }
                try {
                    if (Build.VERSION.SDK_INT >= 26) {
                        up = telephonyManagerJ.getImei();
                    } else {
                        up = telephonyManagerJ.getDeviceId();
                    }
                } catch (Throwable unused) {
                }
                v = true;
                com.bytedance.sdk.openadsdk.tools.xt.xt(6, up);
            }
        }
    }

    public static String m() {
        if (!TextUtils.isEmpty(r)) {
            return r;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if (rVarW != null && h.xt >= 4600 && !rVarW.m()) {
            if (h.xt >= 4900) {
                return rVarW.ws();
            }
            return null;
        }
        if (f) {
            return r;
        }
        if (com.bytedance.sdk.openadsdk.core.r.j.tl()) {
            String strAe = com.bytedance.sdk.openadsdk.core.cw.r.j().ae();
            if (!TextUtils.isEmpty(strAe)) {
                r = strAe;
                new com.bytedance.sdk.openadsdk.core.r.xt("device_get_android_id").j(5).xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.kt.1
                    @Override // java.lang.Runnable
                    public void run() {
                        kt.h();
                    }
                });
                return r;
            }
        }
        h();
        return r;
    }

    public static String mi() {
        uf();
        return az;
    }

    private static String n() {
        if (gq) {
            return kt;
        }
        synchronized (kt.class) {
            if (gq) {
                return kt;
            }
            kt = nd();
            gq = true;
            return kt;
        }
    }

    private static String nd() {
        String strCw = null;
        try {
            String strCw2 = com.bytedance.sdk.openadsdk.core.cw.r.j().cw("new_mac_address", "");
            if (!TextUtils.isEmpty(strCw2)) {
                JSONObject jSONObject = new JSONObject(strCw2);
                long j2 = jSONObject.getLong("time");
                strCw = com.bytedance.sdk.component.utils.j.cw(jSONObject.getString("value"));
                if (System.currentTimeMillis() - j2 <= 864000000) {
                    if (!TextUtils.isEmpty(strCw)) {
                        return strCw;
                    }
                }
            }
        } catch (Exception unused) {
        }
        if (com.bytedance.sdk.openadsdk.core.r.j.tl()) {
            if (!TextUtils.isEmpty(kt)) {
                strCw = kt;
            }
            if (!TextUtils.isEmpty(strCw)) {
                if (!tj.get()) {
                    new com.bytedance.sdk.openadsdk.core.r.xt("device_get_macaddress").j(5).j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.kt.6
                        @Override // java.lang.Runnable
                        public void run() {
                            kt.tj.set(false);
                        }
                    }).xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.kt.5
                        @Override // java.lang.Runnable
                        public void run() {
                            kt.tj.set(false);
                            kt.gx();
                        }
                    });
                }
                tj.set(true);
                return strCw;
            }
        }
        gx();
        return kt;
    }

    public static String oq() {
        if (!TextUtils.isEmpty(ae)) {
            return ae;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if (rVarW == null || (rVarW.r() && rVarW.j())) {
            return wq();
        }
        return null;
    }

    private static WifiManager p() {
        if (gx != null) {
            return gx;
        }
        synchronized (kt.class) {
            if (gx != null) {
                return gx;
            }
            gx = (WifiManager) v.getContext().getApplicationContext().getSystemService("wifi");
            return gx;
        }
    }

    public static String qv() {
        if (!TextUtils.isEmpty(ae) || s) {
            return ae;
        }
        if (tl.get()) {
            return null;
        }
        tl.set(true);
        com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("") { // from class: com.bytedance.sdk.openadsdk.core.kt.3
            @Override // java.lang.Runnable
            public void run() {
                kt.oq();
                kt.tl.set(false);
            }
        });
        return null;
    }

    public static String r() {
        if (!TextUtils.isEmpty(w)) {
            return w;
        }
        String strValueOf = String.valueOf(Build.TIME);
        w = strValueOf;
        return strValueOf;
    }

    private static String rn() {
        WifiInfo wifiInfoXt;
        if (ch) {
            return m;
        }
        synchronized (kt.class) {
            if (ch) {
                return m;
            }
            try {
                wifiInfoXt = xt();
            } catch (Throwable unused) {
            }
            if (wifiInfoXt == null) {
                return m;
            }
            m = wifiInfoXt.getSSID();
            ch = true;
            return m;
        }
    }

    public static String tj() {
        uf();
        return i;
    }

    @SuppressLint({"HardwareIds"})
    public static String tl() {
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if (rVarW == null || rVarW.cw()) {
            return gq();
        }
        return null;
    }

    private static void uf() {
        String strAz;
        String simOperatorName;
        String strSubstring;
        if (h) {
            return;
        }
        synchronized (kt.class) {
            if (h) {
                return;
            }
            TelephonyManager telephonyManagerJ = j();
            String strSubstring2 = null;
            try {
                strAz = telephonyManagerJ.getNetworkOperator();
            } catch (Throwable unused) {
                strAz = null;
            }
            if (TextUtils.isEmpty(strAz) || strAz.length() < 5) {
                strAz = az();
            }
            try {
                simOperatorName = telephonyManagerJ.getSimOperatorName();
            } catch (Throwable unused2) {
                simOperatorName = null;
            }
            if (TextUtils.isEmpty(strAz) || strAz.length() <= 4) {
                strSubstring = null;
            } else {
                strSubstring2 = strAz.substring(0, 3);
                strSubstring = strAz.substring(3);
            }
            if (!TextUtils.isEmpty(strSubstring2)) {
                jy = strSubstring2;
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                az = strSubstring;
            }
            if (!TextUtils.isEmpty(simOperatorName)) {
                i = simOperatorName;
            }
            ed();
            h = true;
        }
    }

    public static boolean up() {
        return f;
    }

    public static String v() {
        if (!TextUtils.isEmpty(xt)) {
            return xt;
        }
        String strJ = com.bytedance.sdk.component.utils.x.j();
        xt = strJ;
        return strJ;
    }

    public static String vl() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if (rVarW != null && !rVarW.cw()) {
            return null;
        }
        if (!TextUtils.isEmpty(mi)) {
            return mi;
        }
        if (la) {
            return mi;
        }
        synchronized (kt.class) {
            if (la) {
                return mi;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                try {
                    mi = Build.getSerial();
                } catch (Throwable unused) {
                }
            } else {
                mi = Build.SERIAL;
            }
            la = true;
            return mi;
        }
    }

    public static String w() {
        uf();
        return ws;
    }

    private static String wq() {
        if (s) {
            return ae;
        }
        synchronized (kt.class) {
            if (s) {
                return ae;
            }
            ae = jy();
            s = true;
            return ae;
        }
    }

    public static void ws() {
        TelephonyManager telephonyManagerJ;
        if (x) {
            return;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if ((rVarW == null || rVarW.cw()) && com.bytedance.sdk.openadsdk.core.x.xt.j(v.getContext(), "android.permission.READ_PHONE_STATE") == 0 && (telephonyManagerJ = j()) != null) {
            synchronized (kt.class) {
                x = true;
                if (TextUtils.isEmpty(up)) {
                    try {
                        if (Build.VERSION.SDK_INT >= 26) {
                            up = telephonyManagerJ.getImei();
                        } else {
                            up = telephonyManagerJ.getDeviceId();
                        }
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.tools.xt.xt(6, up);
                }
                if (TextUtils.isEmpty(g)) {
                    try {
                        g = telephonyManagerJ.getSubscriberId();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    public static String cw() {
        if (!TextUtils.isEmpty(cw)) {
            return cw;
        }
        String strXt = xt.j().xt("did", j);
        cw = strXt;
        return strXt;
    }

    public static String up(com.bytedance.sdk.openadsdk.core.x.j jVar) {
        if (!TextUtils.isEmpty(kt) || gq) {
            return kt;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        return (rVarW == null || jVar.xt()) ? n() : rVarW.qv();
    }

    public static WifiInfo xt() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if (rVarW != null && (!rVarW.r() || !rVarW.j())) {
            return n;
        }
        if (n != null) {
            return n;
        }
        synchronized (kt.class) {
            if (n != null) {
                return n;
            }
            WifiManager wifiManagerP = p();
            if (wifiManagerP == null) {
                return n;
            }
            n = wifiManagerP.getConnectionInfo();
            return n;
        }
    }

    public static String r(com.bytedance.sdk.openadsdk.core.x.j jVar) {
        if (TextUtils.isEmpty(ae) && !s) {
            if (jVar.xt() && jVar.cw()) {
                return wq();
            }
            return null;
        }
        return ae;
    }

    public static String cw(com.bytedance.sdk.openadsdk.core.x.j jVar) {
        if (TextUtils.isEmpty(m) && !ch) {
            if (jVar.xt() && jVar.cw()) {
                return rn();
            }
            return null;
        }
        return m;
    }

    @SuppressLint({"NewApi"})
    private static String up(String str) {
        try {
        } catch (Throwable unused) {
        }
        for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
            if (str == null || networkInterface.getName().equalsIgnoreCase(str)) {
                byte[] hardwareAddress = networkInterface.getHardwareAddress();
                if (hardwareAddress == null) {
                    return "";
                }
                StringBuilder sb = new StringBuilder();
                for (byte b2 : hardwareAddress) {
                    sb.append(String.format("%02X:", Byte.valueOf(b2)));
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
                return sb.toString();
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String r(String str) {
        try {
            WifiInfo wifiInfoXt = xt();
            if (wifiInfoXt == null) {
                return str;
            }
            String bssid = wifiInfoXt.getBSSID();
            return TextUtils.isEmpty(bssid) ? str : bssid;
        } catch (Throwable unused) {
            return str;
        }
    }

    public static void j(String str) {
        if (com.bytedance.sdk.openadsdk.j.j.j.j() != null) {
            com.bytedance.sdk.openadsdk.j.j.j.j().j(str);
        }
        if (TextUtils.isEmpty(str) || str.equals(cw)) {
            return;
        }
        xt.j().j("did", str);
        cw = str;
    }

    public static String j(com.bytedance.sdk.openadsdk.core.x.j jVar) {
        if (TextUtils.isEmpty(up) && !v) {
            return j(oq.i().w(), jVar.j());
        }
        return up;
    }

    public static String xt(com.bytedance.sdk.openadsdk.core.x.j jVar) {
        if (TextUtils.isEmpty(g) && !f8148a && !x) {
            if (jVar.j()) {
                return gq();
            }
            return null;
        }
        return g;
    }

    private static String j(com.bytedance.sdk.openadsdk.i.cw.cw.r rVar, boolean z) {
        if (rVar != null && !z) {
            String strOq = rVar.oq();
            up = strOq;
            com.bytedance.sdk.openadsdk.tools.xt.xt(6, strOq);
            return strOq;
        }
        if (v) {
            return up;
        }
        if (com.bytedance.sdk.openadsdk.core.r.j.tl()) {
            String strQv = TextUtils.isEmpty(up) ? com.bytedance.sdk.openadsdk.core.cw.r.j().qv(null) : up;
            if (!TextUtils.isEmpty(strQv)) {
                new com.bytedance.sdk.openadsdk.core.r.xt("device_get_imei").j(5).xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.kt.2
                    @Override // java.lang.Runnable
                    public void run() {
                        kt.la();
                    }
                });
                return strQv;
            }
        }
        la();
        return up;
    }

    private static boolean j(long j2, long j3) {
        return System.currentTimeMillis() - j2 > j3;
    }
}
