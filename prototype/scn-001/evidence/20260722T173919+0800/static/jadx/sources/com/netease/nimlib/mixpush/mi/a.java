package com.netease.nimlib.mixpush.mi;

import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.xiaomi.mipush.sdk.MiPushClient;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15493c;
    private Runnable d;

    /* JADX INFO: renamed from: com.netease.nimlib.mixpush.mi.a$a, reason: collision with other inner class name */
    public static class C0559a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f15495a = new a();
    }

    private void d() {
        com.netease.nimlib.log.b.l("mi register timer start");
        this.f15493c = System.currentTimeMillis();
        this.f15492b = true;
        h().postDelayed(this.d, 250L);
    }

    private void e() {
        com.netease.nimlib.log.b.l("mi register timer stop");
        this.f15491a = 0;
        this.f15492b = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (System.currentTimeMillis() - this.f15493c > PushUIConfig.dismissTime) {
            g();
        }
    }

    private void g() {
        com.netease.nimlib.log.b.l("mi register timer time out");
        String regId = MiPushClient.getRegId(com.netease.nimlib.c.b());
        if (!TextUtils.isEmpty(regId)) {
            com.netease.nimlib.mixpush.c.d.a(5).onToken(regId);
            return;
        }
        int i = this.f15491a;
        if (i >= 3) {
            com.netease.nimlib.mixpush.c.d.a(5).onToken(null);
        } else {
            this.f15491a = i + 1;
            this.f15493c = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Handler h() {
        return com.netease.nimlib.c.b.a.b(com.netease.nimlib.c.b());
    }

    private a() {
        this.f15491a = 0;
        this.f15492b = false;
        this.f15493c = 0L;
        this.d = new Runnable() { // from class: com.netease.nimlib.mixpush.mi.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f15492b) {
                    a.this.f();
                }
                if (a.this.f15492b) {
                    a.this.h().postDelayed(this, 250L);
                }
            }
        };
    }

    public static a c() {
        return C0559a.f15495a;
    }

    public void a() {
        d();
    }

    public void b() {
        e();
    }
}
