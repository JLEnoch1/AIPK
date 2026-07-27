package com.netease.nimlib.v2.q.a;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f17529a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17531c;
    private long d;
    private boolean e;
    private final a i;
    private final String j;
    private final Context k;
    private final com.netease.nimlib.v2.q.b.a l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17530b = true;
    private Handler f = com.netease.nimlib.c.b.a.c().a();
    private AtomicBoolean g = new AtomicBoolean(false);
    private final com.netease.nimlib.net.a.b.d.a h = new com.netease.nimlib.net.a.b.d.a();

    public b(Context context, String str, @NonNull com.netease.nimlib.v2.q.b.a aVar) {
        this.e = true;
        this.k = context;
        this.j = str;
        this.l = aVar;
        this.i = new a(str);
        if (Build.VERSION.SDK_INT >= 28) {
            this.e = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "isSupportHttp:" + this.e);
        } else {
            this.e = true;
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "isSupportHttp is true!");
        }
        a(true);
    }

    private void a(boolean z) {
        String[] strArrA = new String[0];
        if (this.e) {
            strArrA = this.i.a(this.k, this.l.d());
        }
        String strB = this.l.b();
        this.f17529a = new c(strArrA, !TextUtils.isEmpty(strB) ? new String[]{strB} : null);
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "load cached nos upload server addresses from SP" : "update nos upload server addresses from lbs");
        sb.append(", ip count=");
        sb.append(this.f17529a.c());
        sb.append(", default ip count=");
        sb.append(this.f17529a.b());
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z) throws Throwable {
        StringBuilder sb = new StringBuilder();
        sb.append("fetch nos upload server addresses from lbs ");
        sb.append(z ? "now" : "on background");
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", sb.toString());
        f();
        if (!this.f17530b) {
            this.f17531c = System.currentTimeMillis();
        }
        if (z) {
            return;
        }
        this.g.set(false);
    }

    private boolean f() throws Throwable {
        String strB;
        boolean zA;
        this.i.a(this.k);
        boolean z = false;
        try {
            strB = this.i.b(this.k);
            zA = !TextUtils.isEmpty(strB) ? a(strB) : false;
        } catch (Exception e) {
            e = e;
        }
        try {
            if (!TextUtils.isEmpty(strB) && zA) {
                return zA;
            }
            String strA = this.l.a();
            if (TextUtils.isEmpty(strA)) {
                return zA;
            }
            for (String str : strA.split(";")) {
                zA = a(str);
                if (zA) {
                    return zA;
                }
            }
            return zA;
        } catch (Exception e2) {
            e = e2;
            z = zA;
            com.netease.nimlib.log.c.b.a.f("NOS_LBS", "fetch nos lbs error, e=" + e.getMessage());
            e.printStackTrace();
            return z;
        }
    }

    public synchronized void b() {
        if (System.currentTimeMillis() - this.d >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            this.f17530b = true;
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "nos lbs reset all, should fetch nos lbs...");
            b(false);
            this.d = System.currentTimeMillis();
        }
    }

    public com.netease.nimlib.v2.q.b.a d() {
        return this.l;
    }

    public a e() {
        return this.i;
    }

    private String c(String str) {
        return String.format("%s?version=%s&bucketname=%s", str, "1.0", "nim");
    }

    private void b(final boolean z) {
        if (!this.e) {
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "not support http request,fetchLBS return");
            return;
        }
        if (z || this.f17530b || System.currentTimeMillis() - this.f17531c >= 3600000) {
            Runnable runnable = new Runnable() { // from class: ds4
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f20266a.c(z);
                }
            };
            if (z) {
                runnable.run();
            } else {
                if (this.g.get()) {
                    return;
                }
                this.f.post(runnable);
                this.g.set(true);
            }
        }
    }

    public com.netease.nimlib.net.a.b.d.a c() {
        return this.h;
    }

    synchronized String[] a() {
        String[] strArrA;
        strArrA = this.f17529a.a();
        boolean z = this.f17529a.c() <= 0 || strArrA.length == 0;
        if (this.f17529a.c() == 0) {
            b(z);
        }
        if (z) {
            strArrA = this.f17529a.a();
        }
        return strArrA;
    }

    private boolean a(String str) throws Throwable {
        String strC = c(str);
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", "fetch nos lbs, url=" + strC);
        com.netease.nimlib.net.a.b.c.c cVarB = b(strC);
        if (cVarB.a() == 200) {
            JSONObject jSONObjectB = cVarB.b();
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "fetch nos lbs result: " + jSONObjectB.toString());
            this.i.a(this.k, jSONObjectB);
            a(false);
            this.f17530b = false;
            return true;
        }
        com.netease.nimlib.log.c.b.a.f("NOS_LBS", "fetch nos lbs failed, code=" + cVarB.a());
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x011a: MOVE (r9 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:59:0x011a */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.netease.nimlib.net.a.b.c.c b(java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.v2.q.a.b.b(java.lang.String):com.netease.nimlib.net.a.b.c.c");
    }
}
