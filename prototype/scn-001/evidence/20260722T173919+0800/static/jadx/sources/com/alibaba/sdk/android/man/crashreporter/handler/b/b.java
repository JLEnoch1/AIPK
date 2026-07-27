package com.alibaba.sdk.android.man.crashreporter.handler.b;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.alibaba.sdk.android.man.crashreporter.MotuCrashReporter;

/* JADX INFO: loaded from: classes.dex */
public class b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f3401a = new a() { // from class: com.alibaba.sdk.android.man.crashreporter.handler.b.b.1
        @Override // com.alibaba.sdk.android.man.crashreporter.handler.b.b.a
        public void a(String str, int i) {
        }

        @Override // com.alibaba.sdk.android.man.crashreporter.handler.b.b.a
        public void c(String str) {
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final InterfaceC0048b f119a = new InterfaceC0048b() { // from class: com.alibaba.sdk.android.man.crashreporter.handler.b.b.2
        @Override // com.alibaba.sdk.android.man.crashreporter.handler.b.b.InterfaceC0048b
        public void a(InterruptedException interruptedException) {
            Log.w("ANRWatchdog", "Interrupted: " + interruptedException.getMessage());
        }
    };
    private static final int y = 5000;
    private volatile int A;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Handler f120a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Runnable f121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f3402b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private InterfaceC0048b f122b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f123b;
    private String s;
    private final int z;

    public interface a {
        void a(String str, int i);

        void c(String str);
    }

    /* JADX INFO: renamed from: com.alibaba.sdk.android.man.crashreporter.handler.b.b$b, reason: collision with other inner class name */
    public interface InterfaceC0048b {
        void a(InterruptedException interruptedException);
    }

    public b() {
        this(5000);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("ANR-WatchDog");
        int i = 1;
        while (!isInterrupted()) {
            int i2 = this.A;
            this.f120a.post(this.f121a);
            try {
                int i3 = this.z / 1000;
                int i4 = 1;
                while (true) {
                    if (i4 > i3) {
                        break;
                    }
                    Thread.sleep(1000L);
                    if (this.A != i2) {
                        this.f3402b.a(String.valueOf(i4), 1);
                        i++;
                        if (i > 3) {
                            Thread.sleep(60000L);
                            i = 1;
                        } else {
                            Thread.sleep((i3 - i4) * 1000);
                        }
                    } else {
                        i4++;
                    }
                }
                if (this.A == i2 && MotuCrashReporter.getInstance().getCrashReporterState() == -1) {
                    this.f3402b.c(this.s);
                    return;
                }
            } catch (InterruptedException e) {
                this.f122b.a(e);
                return;
            }
        }
    }

    public b(int i) {
        this.f3402b = f3401a;
        this.f122b = f119a;
        this.f120a = new Handler(Looper.getMainLooper());
        this.s = "";
        this.f123b = false;
        this.A = 0;
        this.f121a = new Runnable() { // from class: com.alibaba.sdk.android.man.crashreporter.handler.b.b.3
            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                bVar.A = (bVar.A + 1) % 10;
            }
        };
        this.z = i;
    }

    public b a(a aVar) {
        if (aVar == null) {
            this.f3402b = f3401a;
        } else {
            this.f3402b = aVar;
        }
        return this;
    }

    public b a(InterfaceC0048b interfaceC0048b) {
        if (interfaceC0048b == null) {
            this.f122b = f119a;
        } else {
            this.f122b = interfaceC0048b;
        }
        return this;
    }

    public b a(String str) {
        if (str == null) {
            str = "";
        }
        this.s = str;
        return this;
    }

    public b a() {
        this.s = null;
        return this;
    }

    public void a(boolean z) {
        this.f123b = z;
    }
}
