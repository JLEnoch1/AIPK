package com.baidu.mshield.x6.e;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile f f5676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f5678c = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f fVar = f.this;
                fVar.a(fVar.f5677b);
            } catch (Throwable th) {
                com.baidu.mshield.x6.f.f.b(th);
            }
        }
    }

    public f(Context context) {
        this.f5677b = context;
    }

    public static f b(Context context) {
        if (f5676a == null) {
            synchronized (f.class) {
                if (f5676a == null) {
                    f5676a = new f(context);
                }
            }
        }
        return f5676a;
    }

    public synchronized void a(long j) {
        try {
            com.baidu.mshield.b.c.a.a("startCheckDelayTime=" + j);
            com.baidu.mshield.x6.f.c.b().postDelayed(this.f5678c, j);
        } catch (Throwable th) {
            com.baidu.mshield.x6.f.f.b(th);
        }
    }

    public final void a(Context context) {
        try {
            if (com.baidu.mshield.b.a.d.b(context)) {
                com.baidu.mshield.b.c.a.a(" doDelayWork ");
                com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(context);
                if (!com.baidu.mshield.x6.f.f.c().equals(bVar.c())) {
                    h.a(context).a(1, true);
                }
                if (bVar.n() || h.f5682b) {
                    return;
                }
                h.a(context).a(4);
            }
        } catch (Throwable th) {
            com.baidu.mshield.x6.f.f.b(th);
        }
    }
}
