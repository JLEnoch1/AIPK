package com.huawei.hms.availableupdate;

import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.utils.Checker;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Executor f12162b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f12163a;

    public static class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f12164a;

        /* JADX INFO: renamed from: com.huawei.hms.availableupdate.d$a$a, reason: collision with other inner class name */
        public class RunnableC0478a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f12165a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h f12166b;

            public RunnableC0478a(int i, h hVar) {
                this.f12165a = i;
                this.f12166b = hVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f12164a.a(this.f12165a, this.f12166b);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f12168a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f12169b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f12170c;
            public final /* synthetic */ File d;

            public b(int i, int i2, int i3, File file) {
                this.f12168a = i;
                this.f12169b = i2;
                this.f12170c = i3;
                this.d = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f12164a.a(this.f12168a, this.f12169b, this.f12170c, this.d);
            }
        }

        public a(g gVar) {
            this.f12164a = gVar;
        }

        @Override // com.huawei.hms.availableupdate.g
        public void a(int i, h hVar) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0478a(i, hVar));
        }

        @Override // com.huawei.hms.availableupdate.g
        public void a(int i, int i2, int i3, File file) {
            new Handler(Looper.getMainLooper()).post(new b(i, i2, i3, file));
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f12171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h f12172b;

        public b(g gVar, h hVar) {
            this.f12171a = gVar;
            this.f12172b = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f12163a.a(d.b(this.f12171a), this.f12172b);
        }
    }

    public d(f fVar) {
        Checker.checkNonNull(fVar, "update must not be null.");
        this.f12163a = fVar;
    }

    public static g b(g gVar) {
        return new a(gVar);
    }

    @Override // com.huawei.hms.availableupdate.f
    public void a() {
        this.f12163a.a();
    }

    @Override // com.huawei.hms.availableupdate.f
    public void a(g gVar, h hVar) {
        f12162b.execute(new b(gVar, hVar));
    }
}
