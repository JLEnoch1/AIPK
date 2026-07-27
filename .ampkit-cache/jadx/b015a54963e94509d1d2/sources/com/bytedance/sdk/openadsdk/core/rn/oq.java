package com.bytedance.sdk.openadsdk.core.rn;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.system.OsConstants;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.MotionEventCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.utils.ch;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oq {
    private static volatile long av = 0;
    private static volatile long ch = 0;
    private static volatile boolean cw = false;
    private static volatile String f = null;
    private static volatile xt h = null;
    private static String j = null;
    private static volatile long jy = 0;
    private static volatile String kt = null;
    private static volatile String mi = null;
    private static volatile r p = null;
    private static volatile String tj = null;
    private static volatile long v = 0;
    private static volatile long w = 0;
    private static volatile long ws = 0;
    private static volatile String x = null;
    private static volatile boolean xt = false;
    private static AtomicBoolean r = new AtomicBoolean(false);
    private static AtomicBoolean up = new AtomicBoolean(false);
    private static AtomicInteger m = new AtomicInteger(-1);
    private static volatile boolean ae = true;
    private static long tl = 0;
    private static volatile int g = -1;
    private static volatile int oq = -1;
    private static volatile String qv = null;
    private static volatile String vl = null;
    private static volatile float az = -2.0f;
    private static volatile int i = -1;
    private static volatile long s = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile long f8162a = System.currentTimeMillis();
    private static volatile int l = -1;

    static class cw implements ch.j {
        cw() {
        }

        @Override // com.bytedance.sdk.component.utils.ch.j
        public void j(Context context, Intent intent, boolean z, int i) {
            if (oq.m.get() == i) {
                return;
            }
            oq.m.set(i);
            oq.r.set(true);
            oq.up.set(true);
            if (com.bytedance.sdk.openadsdk.core.oq.i().la()) {
                return;
            }
            com.bytedance.sdk.component.panglearmor.xt.xt.j().j(i);
        }
    }

    public static class j {
        static int j = -1;
        static float xt;

        public static int j(Context context) {
            com.bytedance.sdk.openadsdk.j.xt.xt.j(context);
            return j;
        }

        public static float xt(Context context) {
            com.bytedance.sdk.openadsdk.j.xt.xt.xt(context);
            return xt;
        }
    }

    static class r extends BroadcastReceiver {
        r() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.oq.r.1
                @Override // java.lang.Runnable
                public void run() {
                    r.this.j(intent);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(final Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = oq.ae = true;
                com.bytedance.sdk.component.utils.vl.j("DeviceUtils", com.umeng.ccg.a.f);
            } else if (!"android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                    long unused2 = oq.f8162a = System.currentTimeMillis();
                }
            } else {
                boolean unused3 = oq.ae = false;
                com.bytedance.sdk.component.utils.vl.j("DeviceUtils", com.umeng.ccg.a.g);
                if (com.bytedance.sdk.openadsdk.core.oq.i().la()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.l.ae.j(new com.bytedance.sdk.component.oq.g("updateScreenStatus") { // from class: com.bytedance.sdk.openadsdk.core.rn.oq.r.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.component.panglearmor.xt.xt.j().xt(intent.getAction());
                    }
                });
            }
        }
    }

    static class xt extends BroadcastReceiver {
        xt() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            com.bytedance.sdk.component.utils.tl.cw().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.oq.xt.1
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.j(intent);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(Intent intent) {
            int intExtra = -1;
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                boolean booleanExtra = intent.getBooleanExtra("present", false);
                if (booleanExtra) {
                    int intExtra2 = intent.getIntExtra("status", -1);
                    if (intExtra2 == -1) {
                        j.j = intExtra2;
                    } else if (intExtra2 == 2) {
                        j.j = 1;
                    } else {
                        j.j = 0;
                    }
                } else {
                    j.j = 2;
                }
                j.xt = (intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1) * 100) / intent.getIntExtra("scale", -1);
                if (!com.bytedance.sdk.openadsdk.core.oq.i().la()) {
                    com.bytedance.sdk.openadsdk.j.xt.xt.j(booleanExtra);
                }
            }
            try {
                intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
            } catch (Exception unused) {
            }
            if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) && intExtra == 3) {
                com.bytedance.sdk.component.utils.tl.j().post(new com.bytedance.sdk.component.oq.g("tt_vol") { // from class: com.bytedance.sdk.openadsdk.core.rn.oq.xt.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AudioManager audioManager = (AudioManager) com.bytedance.sdk.openadsdk.core.v.getContext().getSystemService(MediaFormat.KEY_AUDIO);
                            if (audioManager == null) {
                                return;
                            }
                            int unused2 = oq.l = audioManager.getStreamVolume(3);
                        } catch (Exception unused3) {
                        }
                    }
                });
            }
        }
    }

    public static String ae() {
        return f() ? tj : j(false)[1];
    }

    public static long av() {
        return s != -1 ? s : com.bytedance.sdk.openadsdk.core.cw.r.j().xt("dev19", -1L);
    }

    public static void az() {
        Context context = com.bytedance.sdk.openadsdk.core.v.getContext();
        if (context != null) {
            int iJy = uf.jy();
            com.bytedance.sdk.openadsdk.core.cw.r.j().j("cpu_cnt", iJy);
            uf.j = iJy;
            int iCw = uf.cw(uf.jy());
            com.bytedance.sdk.openadsdk.core.cw.r.j().j("cpu_max_freq", iCw);
            uf.xt = iCw;
            int iR = uf.r(uf.jy());
            com.bytedance.sdk.openadsdk.core.cw.r.j().j("cpu_min_freq", iR);
            uf.cw = iR;
            String strR = uf.r(context, "MemTotal");
            if (strR != null) {
                com.bytedance.sdk.openadsdk.core.cw.r.j().xt("total_memory", strR);
                uf.r = strR;
            }
            long jW = uf.w();
            com.bytedance.sdk.openadsdk.core.cw.r.j().j("internal_storage", jW);
            uf.up = jW;
            long j2 = com.bytedance.sdk.component.utils.jy.j();
            com.bytedance.sdk.openadsdk.core.cw.r.j().j("free_storage", j2);
            uf.m = j2;
            long jTj = uf.tj();
            com.bytedance.sdk.openadsdk.core.cw.r.j().j("sdcard_storage", jTj);
            uf.ae = jTj;
            boolean zV = uf.v();
            com.bytedance.sdk.openadsdk.core.cw.r.j().j("is_root", zV ? 1 : 0);
            uf.tl = zV ? 1 : 0;
        }
    }

    private static boolean f() {
        return (r.get() || j(v, 1800000L) || TextUtils.isEmpty(mi)) ? false : true;
    }

    public static String[] g() {
        if (!oq()) {
            return new String[]{"", ""};
        }
        if (!com.bytedance.sdk.openadsdk.core.r.j.tl() || TextUtils.isEmpty(kt) || TextUtils.isEmpty(f)) {
            return x();
        }
        new com.bytedance.sdk.openadsdk.core.r.xt("device_get_ip").j(5).xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.oq.1
            @Override // java.lang.Runnable
            public void run() {
                oq.x();
            }
        });
        return new String[]{kt, f};
    }

    public static int i() {
        if (l >= 0) {
            return l;
        }
        try {
            AudioManager audioManager = (AudioManager) com.bytedance.sdk.openadsdk.core.v.getContext().getSystemService(MediaFormat.KEY_AUDIO);
            if (audioManager == null) {
                return 0;
            }
            l = audioManager.getStreamVolume(3);
            return l;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static boolean j() {
        if (!ae && SystemClock.elapsedRealtime() - tl >= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
            tl = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) com.bytedance.sdk.openadsdk.core.v.getContext().getSystemService("power");
                if (powerManager != null) {
                    ae = powerManager.isInteractive();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
        }
        return ae;
    }

    public static void jy() {
        try {
            if (cw && h != null) {
                com.bytedance.sdk.openadsdk.core.v.getContext().getApplicationContext().unregisterReceiver(h);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public static String m() {
        return f() ? mi : j(false)[0];
    }

    public static boolean oq() {
        JSONArray jSONArray;
        int length;
        int i2;
        if (!com.bytedance.sdk.openadsdk.core.v.xt().pm()) {
            return true;
        }
        try {
            jSONArray = new JSONArray(com.bytedance.sdk.openadsdk.core.oq.i().a());
            length = jSONArray.length();
        } catch (JSONException unused) {
        }
        for (i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null && !jSONObjectOptJSONObject.isNull("name") && "tt_inner_isw".equals(jSONObjectOptJSONObject.optString("name"))) {
                return jSONObjectOptJSONObject.optBoolean("value", true);
            }
            return true;
        }
        return true;
    }

    public static String qv() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    public static int r() {
        if (g == -1 || up.getAndSet(false)) {
            g = com.bytedance.sdk.component.utils.ws.xt(com.bytedance.sdk.openadsdk.core.v.getContext());
        }
        return g;
    }

    public static JSONArray tl() {
        JSONArray jSONArray = new JSONArray();
        try {
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        if (NetworkInterface.getNetworkInterfaces() == null) {
            return new JSONArray();
        }
        if (!oq()) {
            return new JSONArray();
        }
        for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
            String name = networkInterface.getName();
            if ("dummy0".equals(name) || "wlan0".equals(name)) {
                Iterator it = Collections.list(networkInterface.getInetAddresses()).iterator();
                while (it.hasNext()) {
                    String hostAddress = ((InetAddress) it.next()).getHostAddress();
                    if (!TextUtils.isEmpty(hostAddress)) {
                        if (!(hostAddress.indexOf(58) < 0)) {
                            int iIndexOf = hostAddress.indexOf(37);
                            if ("dummy0".equals(name)) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("type", "client_tun");
                                if (iIndexOf >= 0) {
                                    hostAddress = hostAddress.substring(0, iIndexOf);
                                }
                                jSONObject.put("value", hostAddress.toUpperCase());
                                jSONArray.put(jSONObject);
                            } else if ("wlan0".equals(name) || "fe80".equalsIgnoreCase(hostAddress.split("::")[0])) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("type", "client_anpi");
                                if (iIndexOf >= 0) {
                                    hostAddress = hostAddress.substring(0, iIndexOf);
                                }
                                jSONObject2.put("value", hostAddress.toUpperCase());
                                jSONArray.put(jSONObject2);
                            }
                        }
                    }
                }
            }
        }
        return jSONArray;
    }

    public static void up() {
        try {
            if (xt && p != null) {
                com.bytedance.sdk.openadsdk.core.v.getContext().getApplicationContext().unregisterReceiver(p);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    private static String[] v() {
        String[] strArrG = g();
        if (TextUtils.isEmpty(strArrG[0]) && TextUtils.isEmpty(strArrG[1])) {
            com.bytedance.sdk.openadsdk.core.cw.r.j().jy("");
        }
        return strArrG;
    }

    public static float vl() {
        if (az != -2.0f && !j(av, 30000L)) {
            return az;
        }
        int i2 = -1;
        try {
            Context context = com.bytedance.sdk.openadsdk.core.v.getContext();
            if (context != null) {
                i2 = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.r("DeviceUtils", th.getMessage());
        }
        if (i2 < 0) {
            az = -1.0f;
        } else {
            az = Math.round((i2 / 255.0f) * 10.0f) / 10.0f;
        }
        av = System.currentTimeMillis();
        return az;
    }

    public static int ws() {
        if (i != -1 && !j(w, 60000L)) {
            return i;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.bytedance.sdk.openadsdk.core.v.getContext().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        i = accessibilityManager.isEnabled() ? 1 : 0;
        w = System.currentTimeMillis();
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String[] x() {
        String[] strArr = {"", ""};
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            boolean z = false;
            boolean z2 = false;
            while (it.hasNext()) {
                for (InetAddress inetAddress : j((NetworkInterface) it.next())) {
                    boolean z3 = inetAddress instanceof Inet4Address;
                    if (!z3 || !z) {
                        if (z3 || !z2) {
                            if (!xt(z3, inetAddress, strArr)) {
                                String hostAddress = inetAddress.getHostAddress();
                                if (!TextUtils.isEmpty(hostAddress) && !hostAddress.startsWith("127")) {
                                    if (z3) {
                                        com.bytedance.sdk.openadsdk.core.cw.r.j().jy(com.bytedance.sdk.component.utils.j.xt(hostAddress));
                                        strArr[0] = hostAddress;
                                        kt = hostAddress;
                                        mi = hostAddress;
                                        if (z2) {
                                            return strArr;
                                        }
                                        z = true;
                                    } else {
                                        int iIndexOf = hostAddress.indexOf(37);
                                        if (iIndexOf >= 0) {
                                            hostAddress = hostAddress.substring(0, iIndexOf);
                                        }
                                        if (cw(hostAddress)) {
                                            com.bytedance.sdk.openadsdk.core.cw.r.j().ws(com.bytedance.sdk.component.utils.j.xt(hostAddress));
                                            strArr[1] = hostAddress;
                                            f = hostAddress;
                                            tj = hostAddress;
                                            if (z) {
                                                return strArr;
                                            }
                                            z2 = true;
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            } else if (!TextUtils.isEmpty(strArr[0]) && !TextUtils.isEmpty(strArr[1])) {
                                return strArr;
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return strArr;
    }

    public static void cw() {
        m.set(com.bytedance.sdk.component.utils.ws.cw(com.bytedance.sdk.openadsdk.core.v.getContext()));
        r();
        vl();
        ws();
        j(0);
        j(1);
        j(false);
        j((String) null);
    }

    public static long xt() {
        return f8162a;
    }

    public static void r(Context context) {
        if (cw) {
            return;
        }
        try {
            h = new xt();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            context.getApplicationContext().registerReceiver(h, intentFilter);
            cw = true;
        } catch (Throwable unused) {
        }
    }

    public static void xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.cw.r.j().r("dev14", com.bytedance.sdk.component.utils.j.xt(str));
        x = str;
        ch = System.currentTimeMillis();
    }

    public static void up(Context context) {
        com.bytedance.sdk.component.utils.ch.j(new cw(), context);
    }

    public static void j(Context context) {
        if (xt) {
            return;
        }
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                ae = powerManager.isScreenOn();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        try {
            p = new r();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            context.getApplicationContext().registerReceiver(p, intentFilter);
            xt = true;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.vl.j(th2);
        }
    }

    private static boolean xt(boolean z, InetAddress inetAddress, String[] strArr) {
        Field declaredField;
        if (z) {
            try {
                if (!TextUtils.isEmpty(strArr[0])) {
                    return true;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        if (!z && !TextUtils.isEmpty(strArr[1])) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 24) {
            return j(z, inetAddress, strArr);
        }
        if (z) {
            declaredField = InetAddress.class.getDeclaredField("holder");
        } else {
            declaredField = Inet6Address.class.getDeclaredField("holder6");
        }
        declaredField.setAccessible(true);
        Object obj = declaredField.get(inetAddress);
        Class<?> cls = obj.getClass();
        if (z) {
            Field declaredField2 = cls.getDeclaredField("address");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            int iIntValue = obj2 instanceof Integer ? ((Integer) obj2).intValue() : 0;
            byte[] bArr = {(byte) ((iIntValue >>> 24) & 255), (byte) ((iIntValue >>> 16) & 255), (byte) ((iIntValue >>> 8) & 255), (byte) (iIntValue & 255)};
            String strXt = xt(bArr);
            if (bArr[0] != 127) {
                strArr[0] = strXt;
            }
        } else {
            Field declaredField3 = cls.getDeclaredField("ipaddress");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj);
            if (obj3 instanceof byte[]) {
                String strJ = j((byte[]) obj3);
                if (!cw(strJ)) {
                    return true;
                }
                strArr[1] = strJ;
            }
        }
        return true;
    }

    private static boolean cw(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt != '2' && cCharAt != '3' && cCharAt != '5') || str.length() < 2) {
            return false;
        }
        char cCharAt2 = str.charAt(1);
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            return true;
        }
        if (cCharAt2 < 'a' || cCharAt2 > 'f') {
            return cCharAt2 >= 'A' && cCharAt2 <= 'F';
        }
        return true;
    }

    private static String r(int i2) {
        List<CellInfo> allCellInfo;
        int dbm;
        WifiInfo wifiInfoXt;
        int iCw = com.bytedance.sdk.component.utils.ws.cw(com.bytedance.sdk.openadsdk.core.v.getContext());
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = com.bytedance.sdk.openadsdk.core.oq.i().w();
        if (iCw == 4) {
            if (i2 == 0) {
                try {
                    if (!rVarW.r() || (wifiInfoXt = com.bytedance.sdk.openadsdk.core.kt.xt()) == null) {
                        return "unknown";
                    }
                    return wifiInfoXt.getRssi() + "dBm";
                } catch (Throwable unused) {
                }
            }
            return "unknown";
        }
        if (rVarW.cw() && rVarW.j() && i2 == 1) {
            try {
                if (com.bytedance.sdk.openadsdk.core.kt.av()) {
                    TelephonyManager telephonyManagerJ = com.bytedance.sdk.openadsdk.core.kt.j();
                    int i3 = Build.VERSION.SDK_INT;
                    if (telephonyManagerJ == null || (allCellInfo = telephonyManagerJ.getAllCellInfo()) == null) {
                        return "unknown";
                    }
                    CellInfo cellInfo = allCellInfo.get(0);
                    if (cellInfo instanceof CellInfoGsm) {
                        dbm = ((CellInfoGsm) cellInfo).getCellSignalStrength().getDbm();
                    } else if (cellInfo instanceof CellInfoCdma) {
                        dbm = ((CellInfoCdma) cellInfo).getCellSignalStrength().getDbm();
                    } else if (cellInfo instanceof CellInfoLte) {
                        dbm = ((CellInfoLte) cellInfo).getCellSignalStrength().getDbm();
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        dbm = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getDbm();
                    } else if (i3 >= 29 && (cellInfo instanceof CellInfoNr)) {
                        dbm = ((CellInfoNr) cellInfo).getCellSignalStrength().getDbm();
                    } else if (i3 >= 29 && (cellInfo instanceof CellInfoTdscdma)) {
                        dbm = ((CellInfoTdscdma) cellInfo).getCellSignalStrength().getDbm();
                    }
                    if (Integer.MIN_VALUE == dbm) {
                        return "unknown";
                    }
                    return dbm + "dBm";
                }
            } catch (Throwable unused2) {
            }
        }
        return "unknown";
    }

    public static boolean cw(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String j(String str) {
        if (!TextUtils.isEmpty(x) && !j(ch, 1800000L)) {
            return x;
        }
        String strCw = com.bytedance.sdk.openadsdk.core.cw.r.j().cw("dev14", 1800000L);
        if (TextUtils.isEmpty(strCw)) {
            if (str == null) {
                str = m();
            }
            x = str;
        } else {
            x = com.bytedance.sdk.component.utils.j.cw(strCw);
        }
        ch = System.currentTimeMillis();
        return x;
    }

    public static String[] j(boolean z) {
        long j2;
        String strCw;
        String strCw2;
        String strMi;
        if (f()) {
            return new String[]{mi, tj};
        }
        String[] strArrV = {"", ""};
        String strW = com.bytedance.sdk.openadsdk.core.cw.r.j().w();
        long j3 = 0;
        if (strW != null) {
            try {
                JSONObject jSONObject = new JSONObject(strW);
                strCw = com.bytedance.sdk.component.utils.j.cw(jSONObject.getString("value"));
                try {
                    j2 = jSONObject.getLong("time");
                } catch (JSONException unused) {
                    j2 = 0;
                }
            } catch (JSONException unused2) {
                j2 = 0;
                strCw = null;
                strCw2 = null;
            }
        } else {
            j2 = 0;
            strCw = null;
        }
        try {
            strMi = com.bytedance.sdk.openadsdk.core.cw.r.j().mi();
        } catch (JSONException unused3) {
        }
        if (strMi != null) {
            JSONObject jSONObject2 = new JSONObject(strMi);
            strCw2 = com.bytedance.sdk.component.utils.j.cw(jSONObject2.getString("value"));
            try {
                j3 = jSONObject2.getLong("time");
            } catch (JSONException unused4) {
            }
        } else {
            strCw2 = null;
        }
        if (strCw != null || strCw2 != null) {
            strArrV[0] = strCw;
            kt = strCw;
            strArrV[1] = strCw2;
            f = strCw2;
            if (z) {
                return strArrV;
            }
        }
        if (r.getAndSet(false)) {
            strArrV = v();
            if (TextUtils.isEmpty(strArrV[0]) && TextUtils.isEmpty(strArrV[1])) {
                if (strCw == null) {
                    strCw = "";
                }
                strArrV[0] = strCw;
                strArrV[1] = strCw2 != null ? strCw2 : "";
            }
        } else {
            if (strCw != null && System.currentTimeMillis() - j2 > 3600000) {
                strCw = null;
            }
            String str = (strCw2 == null || System.currentTimeMillis() - j3 <= 3600000) ? strCw2 : null;
            if (TextUtils.isEmpty(strCw) && TextUtils.isEmpty(str)) {
                strArrV = v();
            } else {
                strArrV[0] = strCw;
                strArrV[1] = str;
            }
        }
        mi = strArrV[0];
        tj = strArrV[1];
        v = System.currentTimeMillis();
        return strArrV;
    }

    private static String xt(byte[] bArr) {
        return (bArr[0] & 255) + "." + (bArr[1] & 255) + "." + (bArr[2] & 255) + "." + (bArr[3] & 255);
    }

    public static boolean xt(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static JSONObject xt(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", com.bytedance.sdk.openadsdk.core.oq.i().f());
            jSONObject.put("name", com.bytedance.sdk.openadsdk.core.oq.i().v());
            xt(jSONObject);
            com.bytedance.sdk.openadsdk.av.xt.j(jSONObject, i2);
            jSONObject.put("is_paid_app", com.bytedance.sdk.openadsdk.core.oq.i().x());
            if (!com.bytedance.sdk.openadsdk.core.cw.r.j().ae(i2)) {
                jSONObject.put("network_speed", com.bytedance.sdk.openadsdk.core.v.j.j());
            }
            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.core.tl.j.tl());
            jSONObject.put("useful_open_sdk", com.bytedance.sdk.openadsdk.core.xt.j.xt.r.cw().xt());
            jSONObject.put("real_app_name", com.bytedance.sdk.openadsdk.core.tl.j.xt(com.bytedance.sdk.openadsdk.core.v.getContext()));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void xt(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", uf.g());
            jSONObject.put("version_code", uf.oq());
            jSONObject.put("version", uf.qv());
        } catch (Exception unused) {
        }
    }

    private static List<InetAddress> j(NetworkInterface networkInterface) {
        if (networkInterface == null) {
            return Collections.emptyList();
        }
        try {
            if (Build.VERSION.SDK_INT < 24) {
                Object objJ = x.j(networkInterface, "java.net.NetworkInterface", "addresses", null);
                if (!(objJ instanceof List)) {
                    return Collections.list(networkInterface.getInetAddresses());
                }
                return (List) objJ;
            }
            Object objJ2 = x.j(networkInterface, "java.net.NetworkInterface", "addrs", null);
            if (!(objJ2 instanceof InetAddress[])) {
                return Collections.list(networkInterface.getInetAddresses());
            }
            return Arrays.asList((InetAddress[]) objJ2);
        } catch (Throwable unused) {
            return Collections.list(networkInterface.getInetAddresses());
        }
    }

    private static boolean j(boolean z, InetAddress inetAddress, String[] strArr) {
        if (z) {
            try {
                if (!TextUtils.isEmpty(strArr[0])) {
                    return true;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        if (!z && !TextUtils.isEmpty(strArr[1])) {
            return true;
        }
        Class<?> cls = Class.forName("libcore.io.Libcore");
        Field declaredField = cls.getDeclaredField("os");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(cls);
        Method method = obj.getClass().getMethod("getnameinfo", InetAddress.class, Integer.TYPE);
        method.setAccessible(true);
        Object objInvoke = method.invoke(obj, inetAddress, Integer.valueOf(OsConstants.NI_NUMERICHOST));
        if (objInvoke == null) {
            return false;
        }
        String strSubstring = (String) objInvoke;
        if (strSubstring.startsWith("127")) {
            return true;
        }
        if (z) {
            strArr[0] = strSubstring;
            return true;
        }
        int iIndexOf = strSubstring.indexOf(37);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        if (!cw(strSubstring)) {
            return true;
        }
        strArr[1] = strSubstring;
        return true;
    }

    private static String j(byte[] bArr) {
        StringBuilder sb = new StringBuilder(39);
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = i2 << 1;
            sb.append(Integer.toHexString(((bArr[i3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr[i3 + 1] & 255)));
            if (i2 < 7) {
                sb.append(Constants.COLON_SEPARATOR);
            }
        }
        return sb.toString();
    }

    public static int j(Context context, boolean z) {
        if (oq != -1) {
            return oq;
        }
        if (z) {
            String strCw = com.bytedance.sdk.openadsdk.core.cw.r.j().cw("dev06", 2592000000L);
            try {
                if (!TextUtils.isEmpty(strCw)) {
                    oq = Integer.parseInt(strCw);
                }
            } catch (Exception unused) {
            }
            if (oq != -1) {
                return oq;
            }
        }
        if (cw(context)) {
            oq = 3;
        } else if (xt(context)) {
            oq = 2;
        } else {
            oq = 1;
        }
        if (z) {
            com.bytedance.sdk.openadsdk.core.cw.r.j().r("dev06", String.valueOf(oq));
        }
        return oq;
    }

    public static void j(JSONObject jSONObject) throws JSONException {
        if (jy.xt()) {
            jSONObject.putOpt("os_new", "harmony");
            jSONObject.putOpt("harmonyos_api", jy.up());
            jSONObject.putOpt("harmonyos_version", jy.m());
            jSONObject.putOpt("harmonyos_release_type", jy.ae());
            jSONObject.putOpt("harmonyos_build_version", jy.tl());
            jSONObject.putOpt("pure_mode", Integer.valueOf(jy.j(com.bytedance.sdk.openadsdk.core.v.getContext()) ? 1 : 2));
        } else {
            jSONObject.putOpt("os_new", "android");
        }
        jSONObject.putOpt("rom_name", Build.BRAND);
    }

    public static String j(int i2) {
        if (i2 == 0 && !TextUtils.isEmpty(qv) && !j(jy, 60000L)) {
            return qv;
        }
        if (i2 == 1 && !TextUtils.isEmpty(vl) && !j(ws, 60000L)) {
            return vl;
        }
        String strR = r(i2);
        if (i2 == 0) {
            qv = strR;
            jy = System.currentTimeMillis();
        } else if (i2 == 1) {
            vl = strR;
            ws = System.currentTimeMillis();
        }
        return strR;
    }

    private static boolean j(long j2, long j3) {
        return System.currentTimeMillis() - j2 > j3;
    }

    public static void j(long j2) {
        if (j2 == -1 || s == j2) {
            return;
        }
        s = j2;
        com.bytedance.sdk.openadsdk.core.cw.r.j().j("dev19", j2);
    }
}
