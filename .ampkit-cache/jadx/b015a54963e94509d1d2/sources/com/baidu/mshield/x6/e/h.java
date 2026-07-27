package com.baidu.mshield.x6.e;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f5681a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f5682b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f5683c = false;
    public static int d;
    public Context e;

    public class a extends com.baidu.mshield.x6.f.m.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5684b;

        public a(int i) {
            this.f5684b = i;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.c(h.this.e, this.f5684b).b();
        }
    }

    public class b extends com.baidu.mshield.x6.f.m.a {
        public b() {
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.d(h.this.e).a();
        }
    }

    public class c extends com.baidu.mshield.x6.f.m.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5687b;

        public c(int i) {
            this.f5687b = i;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.e(h.this.e, this.f5687b).a();
        }
    }

    public class d extends com.baidu.mshield.x6.f.m.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f5690c;

        public d(int i, int i2) {
            this.f5689b = i;
            this.f5690c = i2;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.e(h.this.e, this.f5689b, this.f5690c).a();
        }
    }

    public class e extends com.baidu.mshield.x6.f.m.a {
        public e() {
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new com.baidu.mshield.x6.e.b(h.this.e).a();
        }
    }

    public h(Context context) {
        this.e = context;
    }

    public void b() {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new b());
        } catch (Throwable th) {
            com.baidu.mshield.x6.f.f.b(th);
        }
    }

    public static synchronized h a(Context context) {
        if (f5681a == null) {
            f5681a = new h(context);
        }
        return f5681a;
    }

    public void a(int i, boolean z) {
        try {
            if (f5683c) {
                return;
            }
            f5683c = true;
            com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(this.e);
            if (!z && com.baidu.mshield.x6.f.f.c().equals(bVar.c())) {
                f5683c = false;
            } else {
                com.baidu.mshield.x6.f.m.c.b().a(new a(i));
            }
        } catch (Throwable th) {
            f5683c = false;
            com.baidu.mshield.x6.f.f.b(th);
        }
    }

    public void a(int i) {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new c(i));
            a(5, false);
        } catch (Throwable th) {
            com.baidu.mshield.x6.f.f.b(th);
        }
    }

    public void a(int i, int i2) {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new d(i, i2));
            a(5, false);
        } catch (Throwable th) {
            com.baidu.mshield.x6.f.f.b(th);
        }
    }

    public void a() {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new e());
        } catch (Throwable th) {
            com.baidu.mshield.x6.f.f.b(th);
        }
    }
}
