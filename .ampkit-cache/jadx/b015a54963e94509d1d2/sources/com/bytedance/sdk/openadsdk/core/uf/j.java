package com.bytedance.sdk.openadsdk.core.uf;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn.oq;
import com.bytedance.sdk.openadsdk.core.tj.st;
import com.bytedance.sdk.openadsdk.core.v;
import com.umeng.analytics.pro.bt;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static final j j = new j();
    private st ae;
    private boolean tl;
    private String xt = "";
    private String cw = "";
    private String r = "";
    private String up = "";
    private JSONArray m = new JSONArray();

    private j() {
    }

    private Long cw() {
        Long lValueOf = Long.valueOf(new StatFs(Environment.getExternalStorageDirectory().getPath()).getTotalBytes());
        this.cw = lValueOf.toString();
        return lValueOf;
    }

    public static j j() {
        return j;
    }

    private Long r() {
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        this.up = String.valueOf(jCurrentTimeMillis);
        return Long.valueOf(jCurrentTimeMillis);
    }

    private String xt() {
        Enumeration<InetAddress> inetAddresses;
        String hostAddress;
        String str = null;
        if (!oq.oq()) {
            return null;
        }
        try {
            NetworkInterface byName = NetworkInterface.getByName("wlan0");
            if (byName != null && (inetAddresses = byName.getInetAddresses()) != null) {
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if ((inetAddressNextElement instanceof Inet6Address) && inetAddressNextElement.isLinkLocalAddress() && (hostAddress = inetAddressNextElement.getHostAddress()) != null && hostAddress.startsWith("fe80")) {
                        str = hostAddress;
                    }
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
        this.xt = TextUtils.isEmpty(str) ? "" : str;
        return str;
    }

    public void j(Context context) {
        if (!v.xt().jy()) {
            this.tl = false;
            return;
        }
        if (this.tl) {
            return;
        }
        try {
            xt();
            r();
            cw();
            xt(context);
            cw(context);
            this.ae = com.bytedance.sdk.openadsdk.core.rn.v.g();
            this.tl = true;
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private JSONArray cw(Context context) {
        JSONArray jSONArray = new JSONArray();
        try {
            HashMap map = new HashMap();
            map.put("com.ss.android.ugc.aweme", bt.at);
            map.put("com.ss.android.ugc.aweme.lite", "al");
            map.put("com.dragon.read", "r");
            map.put("com.ss.android.article.news", "n");
            map.put("com.ss.android.article.lite", "nl");
            PackageManager packageManager = context.getPackageManager();
            for (Map.Entry entry : map.entrySet()) {
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo((String) entry.getKey(), 0);
                    long j2 = packageInfo.firstInstallTime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("n", entry.getValue());
                    jSONObject.put(bt.aA, j2);
                    if (TextUtils.equals((CharSequence) entry.getValue(), bt.at) || TextUtils.equals((CharSequence) entry.getValue(), "n")) {
                        jSONObject.put(bt.aF, packageInfo.lastUpdateTime);
                    }
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
            this.m = jSONArray;
        } catch (Throwable unused2) {
        }
        return jSONArray;
    }

    private ActivityManager.MemoryInfo xt(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        this.r = String.valueOf(memoryInfo.totalMem);
        return memoryInfo;
    }

    public void j(st stVar) {
        this.ae = stVar;
    }

    public void j(JSONObject jSONObject) {
        if (v.xt().jy()) {
            try {
                st stVar = this.ae;
                if (stVar != null) {
                    JSONObject jSONObjectCw = stVar.cw();
                    jSONObjectCw.put("sl", 0);
                    jSONObject.put("u_t", jSONObjectCw);
                }
                jSONObject.put("boot_time_sec", this.up);
                jSONObject.put("memory", this.r);
                jSONObject.put("disk", this.cw);
                jSONObject.put("client_tun", this.xt);
                jSONObject.put("pkg_info", this.m);
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }
}
