package com.netease.nimlib.net.trace;

import android.os.Handler;
import android.os.Looper;
import com.netease.nimlib.o.x;

/* JADX INFO: loaded from: classes4.dex */
public class TraceRoute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f15815a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f15816b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f15817c = new Handler(Looper.getMainLooper());

    public interface a {
        void a(int i, String str);

        void a(b bVar);

        void a(String str);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f15818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f15819b;

        public b() {
            this(-1, "");
        }

        public b(int i, String str) {
            this.f15818a = i;
            this.f15819b = str;
        }

        public String b() {
            return this.f15819b;
        }

        public int a() {
            return this.f15818a;
        }
    }

    static {
        x.a("traceroute");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        a aVar = this.f15816b;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    public void appendResult(final String str) {
        if (this.f15815a == null) {
            this.f15815a = new StringBuilder();
        }
        this.f15815a.append(str);
        if (this.f15816b != null) {
            this.f15817c.post(new Runnable() { // from class: my3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24437a.a(str);
                }
            });
        }
    }

    public void clearResult() {
        this.f15815a = null;
    }

    native int execute(Object[] objArr);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(b bVar) {
        a aVar = this.f15816b;
        if (aVar != null) {
            aVar.a(bVar);
        }
    }

    public synchronized b a(String str, boolean z) {
        final String[] strArr = {"traceroute", str};
        if (z) {
            new Thread(new Runnable() { // from class: ly3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24051a.b(strArr);
                }
            }, "trace_route_thread").start();
            return null;
        }
        return b(strArr);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized b b(String... strArr) {
        final b bVar;
        bVar = new b();
        bVar.f15818a = execute(strArr);
        if (bVar.f15818a == 0) {
            bVar.f15819b = this.f15815a.toString();
            this.f15817c.post(new Runnable() { // from class: jy3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23194a.b(bVar);
                }
            });
        } else {
            bVar.f15819b = "execute traceroute failed.";
            this.f15817c.post(new Runnable() { // from class: ky3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23757a.a(bVar);
                }
            });
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b bVar) {
        a aVar = this.f15816b;
        if (aVar != null) {
            aVar.a(bVar.f15818a, bVar.f15819b);
        }
    }
}
