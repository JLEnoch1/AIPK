package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f5498a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f5499b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f5500c = -1;
    private int d;
    private int e;
    private Context f;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f5501a;

        a(String str) {
            this.f5501a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int unused = c.f5499b = c.this.f.getSharedPreferences("ad_auth", 0).getInt(this.f5501a, 0);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f5503a;

        b(String str) {
            this.f5503a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int unused = c.f5500c = c.this.f.getSharedPreferences("ad_auth", 0).getInt(this.f5503a, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.c$c, reason: collision with other inner class name */
    class RunnableC0102c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f5505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5506b;

        RunnableC0102c(String str, int i) {
            this.f5505a = str;
            this.f5506b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f.getSharedPreferences("ad_auth", 0).edit().putInt(this.f5505a, this.f5506b).apply();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f5508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5509b;

        d(String str, int i) {
            this.f5508a = str;
            this.f5509b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f.getSharedPreferences("ad_auth", 0).edit().putInt(this.f5508a, this.f5509b).apply();
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f5511a = new c(null);
    }

    /* synthetic */ c(a aVar) {
        this();
    }

    public void c(int i) {
        if (i == -1 && (i = a("ad_key")) == -101) {
            return;
        }
        this.d = i;
        a("ad_key", i);
    }

    public void d(int i) {
        if (i == -1 && (i = b("ad_key_user")) == -101) {
            return;
        }
        this.e = i;
        b("ad_key_user", i);
    }

    public boolean e() {
        int i = this.d;
        return i >= 0 && (i & 65536) == 65536;
    }

    public boolean f() {
        int i = this.d;
        return i >= 0 && (i & 1073741824) == 1073741824;
    }

    public boolean g() {
        int i = this.d;
        return i >= 0 && (i & 1) == 1;
    }

    public boolean h() {
        int i = this.e;
        return i >= 0 && (i & 268435456) == 268435456;
    }

    public boolean i() {
        int i = this.d;
        return i >= 0 && (i & 1024) == 1024;
    }

    private c() {
    }

    private int b(String str) {
        if (this.f == null) {
            return -101;
        }
        if (f5500c == -1) {
            f5498a.execute(new b(str));
        }
        return f5500c;
    }

    public static c a() {
        return e.f5511a;
    }

    public void a(Context context) {
        this.f = context;
    }

    public boolean c() {
        int i = this.d;
        return i >= 0 && (i & TTAdConstant.KEY_CLICK_AREA) == 67108864;
    }

    public boolean d() {
        int i = this.d;
        return i >= 0 && (i & 134217728) == 134217728;
    }

    private int a(String str) {
        if (this.f == null) {
            return -101;
        }
        if (f5499b == -1) {
            f5498a.execute(new a(str));
        }
        return f5499b;
    }

    private void b(String str, int i) {
        if (this.f == null) {
            return;
        }
        f5500c = i;
        f5498a.execute(new d(str, i));
    }

    private void a(String str, int i) {
        if (this.f == null) {
            return;
        }
        f5499b = i;
        f5498a.execute(new RunnableC0102c(str, i));
    }

    public boolean b() {
        int i = this.d;
        return i >= 0 && (i & 33554432) == 33554432;
    }
}
