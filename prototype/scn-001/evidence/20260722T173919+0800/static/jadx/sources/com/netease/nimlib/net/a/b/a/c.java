package com.netease.nimlib.net.a.b.a;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.netease.nimlib.d.g;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static c h = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f15716a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15718c;
    private long d;
    private boolean e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15717b = true;
    private Handler f = com.netease.nimlib.c.b.a.c().a();
    private AtomicBoolean g = new AtomicBoolean(false);

    private c() {
        this.e = true;
        if (Build.VERSION.SDK_INT >= 28) {
            this.e = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "isSupportHttp:" + this.e);
        } else {
            this.e = true;
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "isSupportHttp is true!");
        }
        a(true);
    }

    public static c a() {
        return h;
    }

    private boolean e() throws Throwable {
        Context contextB = com.netease.nimlib.c.b();
        b.b(contextB);
        boolean z = false;
        try {
            String strC = b.c(contextB);
            boolean zA = !TextUtils.isEmpty(strC) ? a(strC) : false;
            try {
                if (!TextUtils.isEmpty(strC) && zA) {
                    return zA;
                }
                String strH = g.h();
                if (TextUtils.isEmpty(strH)) {
                    return zA;
                }
                for (String str : strH.split(";")) {
                    zA = a(str);
                    if (zA) {
                        return zA;
                    }
                }
                return zA;
            } catch (Exception e) {
                e = e;
                z = zA;
                com.netease.nimlib.log.c.b.a.f("NOS_LBS", "fetch nos lbs error, e=" + e.getMessage());
                e.printStackTrace();
                return z;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public synchronized void b() {
        Context contextB = com.netease.nimlib.c.b();
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", "fetch NOS LBS on SDK init...,thread = " + Thread.currentThread());
        this.f15717b = true;
        b.d(contextB);
        b(false);
        b.a(contextB);
    }

    synchronized String[] c() {
        String[] strArrA;
        strArrA = this.f15716a.a();
        boolean z = (!com.netease.nimlib.c.f().preLoadServers && this.f15716a.c() <= 0) || strArrA == null || strArrA.length == 0;
        if (this.f15716a.c() == 0) {
            b(z);
        }
        if (z) {
            strArrA = this.f15716a.a();
        }
        return strArrA;
    }

    public synchronized void d() {
        if (System.currentTimeMillis() - this.d >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            this.f15717b = true;
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "nos lbs reset all, should fetch nos lbs...");
            b(false);
            this.d = System.currentTimeMillis();
        }
    }

    private void a(boolean z) {
        String[] strArrA = new String[0];
        if (this.e) {
            strArrA = b.a(com.netease.nimlib.c.b(), com.netease.nimlib.net.a.b.d.a.f15736a);
        }
        String strI = g.i();
        this.f15716a = new d(strArrA, !TextUtils.isEmpty(strI) ? new String[]{strI} : null);
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "load cached nos upload server addresses from SP" : "update nos upload server addresses from lbs");
        sb.append(", ip count=");
        sb.append(this.f15716a.c());
        sb.append(", default ip count=");
        sb.append(this.f15716a.b());
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z) throws Throwable {
        StringBuilder sb = new StringBuilder();
        sb.append("fetch nos upload server addresses from lbs ");
        sb.append(z ? "now" : "on background");
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", sb.toString());
        e();
        if (!this.f15717b) {
            this.f15718c = System.currentTimeMillis();
        }
        if (z) {
            return;
        }
        this.g.set(false);
    }

    private void b(final boolean z) {
        if (!this.e) {
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "not support http request,fetchLBS return");
            return;
        }
        if (z || this.f15717b || System.currentTimeMillis() - this.f15718c >= 3600000) {
            Runnable runnable = new Runnable() { // from class: bv4
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f2277a.c(z);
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

    private boolean a(String str) throws Throwable {
        String strC = c(str);
        com.netease.nimlib.log.c.b.a.d("NOS_LBS", "fetch nos lbs, url=" + strC);
        com.netease.nimlib.net.a.b.c.c cVarB = b(strC);
        if (cVarB.a() == 200) {
            JSONObject jSONObjectB = cVarB.b();
            com.netease.nimlib.log.c.b.a.d("NOS_LBS", "fetch nos lbs result: " + jSONObjectB.toString());
            b.a(com.netease.nimlib.c.b(), jSONObjectB);
            a(false);
            this.f15717b = false;
            return true;
        }
        com.netease.nimlib.log.c.b.a.f("NOS_LBS", "fetch nos lbs failed, code=" + cVarB.a());
        return false;
    }

    private String c(String str) {
        return String.format("%s?version=%s&bucketname=%s", str, "1.0", "nim");
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x011e: MOVE (r9 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:59:0x011e */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.netease.nimlib.net.a.b.c.c b(java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.net.a.b.a.c.b(java.lang.String):com.netease.nimlib.net.a.b.c.c");
    }
}
