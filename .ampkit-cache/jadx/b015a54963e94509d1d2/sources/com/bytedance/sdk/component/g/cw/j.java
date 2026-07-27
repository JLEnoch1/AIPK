package com.bytedance.sdk.component.g.cw;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.j;
import com.bytedance.sdk.component.oq.oq;
import com.bytedance.sdk.component.utils.i;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.taobao.agoo.a.a.b;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j implements l.j {
    private static ThreadPoolExecutor g;
    private static boolean tl;
    private com.bytedance.sdk.component.g.j jy;
    private final Context qv;
    private int ws;
    private final boolean xt;
    private volatile boolean cw = false;
    private boolean r = true;
    private boolean up = false;
    private long m = 0;
    private long ae = 0;
    private AtomicBoolean oq = new AtomicBoolean(false);
    private volatile boolean vl = false;
    final l j = com.bytedance.sdk.component.oq.xt.j.j().j(this, "tt-net");

    public j(Context context, int i) {
        this.qv = context;
        this.xt = i.j(context);
        this.ws = i;
    }

    public static ThreadPoolExecutor ae() {
        if (g == null) {
            synchronized (j.class) {
                if (g == null) {
                    com.bytedance.sdk.component.oq.r.r rVar = new com.bytedance.sdk.component.oq.r.r(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new oq("tnc/AppConfig"));
                    g = rVar;
                    rVar.allowCoreThreadTimeOut(true);
                }
            }
        }
        return g;
    }

    private com.bytedance.sdk.component.g.j g() {
        if (this.jy == null) {
            j.C0286j c0286j = new j.C0286j();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.jy = c0286j.j(10L, timeUnit).xt(10L, timeUnit).cw(10L, timeUnit).j();
        }
        return this.jy;
    }

    private void r(boolean z) {
        if (this.up) {
            return;
        }
        if (this.r) {
            this.r = false;
            this.m = 0L;
            this.ae = 0L;
        }
        long j = z ? 360000L : 43200000L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.m > j) {
            if (jCurrentTimeMillis - this.ae > 120000 || !this.vl) {
                cw();
            }
        }
    }

    private boolean tl() {
        String[] strArrM = m();
        if (strArrM != null && strArrM.length != 0) {
            j(0);
        }
        return false;
    }

    public boolean cw() {
        com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "doRefresh: updating state " + this.oq.get());
        ae().execute(new Runnable() { // from class: com.bytedance.sdk.component.g.cw.j.2
            @Override // java.lang.Runnable
            public void run() {
                boolean zJ = com.bytedance.sdk.component.g.r.m.j(j.this.qv);
                if (zJ) {
                    j.this.ae = System.currentTimeMillis();
                    if (j.this.oq.compareAndSet(false, true)) {
                        j.this.cw(zJ);
                    } else {
                        com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "doRefresh, already running");
                    }
                }
            }
        });
        return true;
    }

    public Context getContext() {
        return this.qv;
    }

    public String[] m() {
        String[] strArrM = ae.j().j(this.ws).r() != null ? ae.j().j(this.ws).r().m() : null;
        return (strArrM == null || strArrM.length <= 0) ? new String[0] : strArrM;
    }

    public void up() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.xt) {
                r();
            } else {
                xt();
            }
        } catch (Throwable unused) {
        }
    }

    public static void xt(boolean z) {
        tl = z;
    }

    void cw(boolean z) {
        com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "doRefresh, actual request");
        r();
        this.up = true;
        if (!z) {
            this.j.sendEmptyMessage(102);
            return;
        }
        try {
            tl();
        } catch (Exception unused) {
            this.oq.set(false);
        }
    }

    synchronized void xt() {
        if (System.currentTimeMillis() - this.m > 3600000) {
            this.m = System.currentTimeMillis();
            try {
                if (ae.j().j(this.ws).tl() != null) {
                    ae.j().j(this.ws).tl().xt();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void j() {
        j(false);
    }

    public synchronized void j(boolean z) {
        if (this.xt) {
            r(z);
            return;
        }
        if (this.m <= 0) {
            try {
                ae().execute(new Runnable() { // from class: com.bytedance.sdk.component.g.cw.j.1
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.xt();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized void r() {
        if (this.vl) {
            return;
        }
        this.vl = true;
        long j = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.qv, "ss_app_config", 0).getLong("last_refresh_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > jCurrentTimeMillis) {
            j = jCurrentTimeMillis;
        }
        this.m = j;
        try {
            if (ae.j().j(this.ws).tl() != null) {
                ae.j().j(this.ws).tl().j();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(int i) {
        l lVar = this.j;
        if (lVar != null) {
            lVar.sendEmptyMessage(i);
        }
    }

    public static void j(Context context, int i) {
        j jVarJ;
        if (tl && (jVarJ = ae.j().j(i, context)) != null) {
            if (i.j(context)) {
                jVarJ.j(true);
            } else {
                jVarJ.j();
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        int i = message.what;
        if (i == 101) {
            this.up = false;
            this.m = System.currentTimeMillis();
            com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "doRefresh, succ");
            if (this.r) {
                j();
            }
            this.oq.set(false);
            return;
        }
        if (i != 102) {
            return;
        }
        this.up = false;
        if (this.r) {
            j();
        }
        com.bytedance.sdk.component.g.r.cw.xt("TNCManager", "doRefresh, error");
        this.oq.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(Object obj) throws Exception {
        JSONObject jSONObject;
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!b.JSON_SUCCESS.equals(jSONObject.getString("message"))) {
                return false;
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor editorEdit = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.qv, "ss_app_config", 0).edit();
            editorEdit.putLong("last_refresh_time", System.currentTimeMillis());
            editorEdit.apply();
        }
        if (ae.j().j(this.ws).tl() == null) {
            return true;
        }
        ae.j().j(this.ws).tl().j(jSONObject2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final int i) {
        String[] strArrM = m();
        if (strArrM != null && strArrM.length > i) {
            String str = strArrM[i];
            if (TextUtils.isEmpty(str)) {
                xt(102);
                return;
            }
            try {
                String strJ = j(str);
                if (TextUtils.isEmpty(strJ)) {
                    xt(102);
                    return;
                }
                com.bytedance.sdk.component.g.xt.cw cwVarCw = g().cw();
                cwVarCw.j(strJ);
                j(cwVarCw);
                cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.component.g.cw.j.3
                    @Override // com.bytedance.sdk.component.g.j.j
                    public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                        JSONObject jSONObject;
                        if (xtVar == null || !xtVar.tl()) {
                            j.this.j(i + 1);
                            return;
                        }
                        String string = null;
                        try {
                            jSONObject = new JSONObject(xtVar.r());
                        } catch (Exception unused) {
                            jSONObject = null;
                        }
                        if (jSONObject == null) {
                            j.this.j(i + 1);
                            return;
                        }
                        try {
                            string = jSONObject.getString("message");
                        } catch (Exception unused2) {
                        }
                        if (!b.JSON_SUCCESS.equals(string)) {
                            j.this.j(i + 1);
                            return;
                        }
                        try {
                            if (j.this.j(jSONObject)) {
                                j.this.xt(101);
                            } else {
                                j.this.j(i + 1);
                            }
                        } catch (Exception unused3) {
                        }
                    }

                    @Override // com.bytedance.sdk.component.g.j.j
                    public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                        j.this.j(i + 1);
                    }
                });
                return;
            } catch (Throwable th) {
                com.bytedance.sdk.component.g.r.cw.xt("AppConfig", "try app config exception: ".concat(String.valueOf(th)));
                return;
            }
        }
        xt(102);
    }

    private String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return "https://" + str + "/get_domains/v4/";
    }

    private void j(com.bytedance.sdk.component.g.xt.cw cwVar) {
        if (cwVar == null) {
            return;
        }
        Address addressJ = ae.j().j(this.ws).r() != null ? ae.j().j(this.ws).r().j(this.qv) : null;
        if (addressJ != null && addressJ.hasLatitude() && addressJ.hasLongitude()) {
            StringBuilder sb = new StringBuilder();
            sb.append(addressJ.getLatitude());
            cwVar.j("latitude", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(addressJ.getLongitude());
            cwVar.j("longitude", sb2.toString());
            String locality = addressJ.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                cwVar.j("city", Uri.encode(locality));
            }
        }
        if (this.cw) {
            cwVar.j("force", "1");
        }
        try {
            cwVar.j("abi", Build.SUPPORTED_ABIS[0]);
        } catch (Throwable th) {
            vl.j(th);
        }
        if (ae.j().j(this.ws).r() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(ae.j().j(this.ws).r().j());
            cwVar.j("aid", sb3.toString());
            cwVar.j("device_platform", ae.j().j(this.ws).r().cw());
            cwVar.j("channel", ae.j().j(this.ws).r().xt());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(ae.j().j(this.ws).r().r());
            cwVar.j("version_code", sb4.toString());
            cwVar.j("custom_info_1", ae.j().j(this.ws).r().up());
        }
    }

    public static void j(ThreadPoolExecutor threadPoolExecutor) {
        g = threadPoolExecutor;
    }
}
