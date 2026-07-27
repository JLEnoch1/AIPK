package com.netease.nimlib.log.c;

import android.text.TextUtils;
import android.util.Log;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.log.LogWs;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    private static a g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f15379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f15380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f15381c;
    private InterfaceC0554a e;
    private int d = 3;
    private final Executor f = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.netease.nimlib.log.c.a$a, reason: collision with other inner class name */
    public interface InterfaceC0554a {
        boolean a();
    }

    abstract void a(String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract void b(boolean z);

    abstract void c();

    public void c(String str, String str2) {
        c(str, str2, null);
    }

    public void d(String str, String str2) {
        d(str, str2, null);
    }

    public void e(String str, String str2) {
        e(str, str2, null);
    }

    public static a a() {
        if (g == null) {
            g = new a() { // from class: com.netease.nimlib.log.c.a.1
                @Override // com.netease.nimlib.log.c.a
                void a(String str) {
                }

                @Override // com.netease.nimlib.log.c.a
                /* JADX INFO: renamed from: a */
                void b(boolean z) {
                }

                @Override // com.netease.nimlib.log.c.a
                void c() {
                }
            };
        }
        return g;
    }

    public void c(String str, String str2, Throwable th) {
        a(6, str, str2, th);
    }

    public void d(String str, String str2, Throwable th) {
        a(3, str, str2, th);
    }

    public void e(String str, String str2, Throwable th) {
        a(5, str, str2, th);
    }

    public void b() {
        if (TextUtils.isEmpty(this.f15381c)) {
            return;
        }
        a(new Runnable() { // from class: com.netease.nimlib.log.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.c();
            }
        });
    }

    public void a(String str, String str2, int i, int i2, int i3, final boolean z, InterfaceC0554a interfaceC0554a) {
        this.f15381c = com.netease.nimlib.log.c.a.a.b(str, str2);
        this.d = i;
        this.e = interfaceC0554a;
        this.f15379a = i2;
        this.f15380b = i3;
        if (i2 <= 0) {
            this.f15379a = 16777216;
        }
        if (i3 <= 0) {
            this.f15380b = 8388608;
        }
        a(new Runnable() { // from class: xl4
            @Override // java.lang.Runnable
            public final void run() {
                this.f27803a.b(z);
            }
        });
    }

    public void b(String str, String str2) {
        b(str, str2, null);
    }

    public void b(String str, String str2, Throwable th) {
        a(2, str, str2, th);
    }

    public void a(final int i, final String str, final String str2, final Throwable th) {
        if (TextUtils.isEmpty(this.f15381c) || TextUtils.isEmpty(str2)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long id = Thread.currentThread().getId();
        try {
            a(new Runnable() { // from class: com.netease.nimlib.log.c.a.3
                @Override // java.lang.Runnable
                public void run() {
                    String strA = b.a(jCurrentTimeMillis);
                    Log.println(i, str, id + HXBridgeUtil.SPLIT_MARK + str2 + '\n' + Log.getStackTraceString(th));
                    if (a.this.d <= i) {
                        if (a.this.e == null || a.this.e.a()) {
                            String strA2 = b.a(str, strA, str2, th);
                            LogWs.sendLog(strA2);
                            a.this.a(strA2);
                        }
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(Runnable runnable) {
        this.f.execute(runnable);
    }

    public void a(String str, String str2) {
        a(str, str2, null);
    }

    public void a(String str, String str2, Throwable th) {
        a(4, str, str2, th);
    }
}
