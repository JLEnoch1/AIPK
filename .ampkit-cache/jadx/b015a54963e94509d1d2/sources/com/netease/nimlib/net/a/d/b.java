package com.netease.nimlib.net.a.d;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.netease.nimlib.c.b.b;
import com.netease.nimlib.net.a.d.a;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f15754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15755b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.c.b.b f15756c;
    private Handler d;

    public interface a {
        void onResponse(String str, int i, Throwable th);
    }

    /* JADX INFO: renamed from: com.netease.nimlib.net.a.d.b$b, reason: collision with other inner class name */
    public class RunnableC0565b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f15758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Map<String, String> f15759c;
        private String d;
        private a e;
        private boolean f;
        private boolean g;
        private Object h;

        public RunnableC0565b(String str, Map<String, String> map, String str2, a aVar, boolean z, boolean z2, Object obj) {
            this.f15758b = str;
            this.f15759c = map;
            this.d = str2;
            this.e = aVar;
            this.f = z;
            this.g = z2;
            this.h = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            final a.C0564a<String> c0564aA = this.f ? com.netease.nimlib.net.a.d.a.a(this.f15758b, this.f15759c, this.d, this.h) : com.netease.nimlib.net.a.d.a.a(this.f15758b, this.f15759c, this.h);
            if (this.g) {
                b.this.d.post(new Runnable() { // from class: com.netease.nimlib.net.a.d.b.b.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public void run() {
                        if (RunnableC0565b.this.e != null) {
                            a aVar = RunnableC0565b.this.e;
                            a.C0564a c0564a = c0564aA;
                            aVar.onResponse((String) c0564a.f15753c, c0564a.f15751a, c0564a.f15752b);
                        }
                    }
                });
                return;
            }
            a aVar = this.e;
            if (aVar != null) {
                aVar.onResponse(c0564aA.f15753c, c0564aA.f15751a, c0564aA.f15752b);
            }
        }
    }

    private b() {
    }

    public static synchronized b a() {
        if (f15754a == null) {
            f15754a = new b();
        }
        return f15754a;
    }

    public void a(Context context) {
        if (this.f15755b) {
            return;
        }
        this.f15756c = new com.netease.nimlib.c.b.b("NIM_SDK_HTTP", new b.a(1, 2, 30000, true));
        this.d = new Handler(Looper.getMainLooper());
        this.f15755b = true;
    }

    public void a(String str, Map<String, String> map, a aVar) {
        a(str, map, true, null, aVar);
    }

    public void a(String str, Map<String, String> map, boolean z, Object obj, a aVar) {
        a(com.netease.nimlib.net.a.c.b.a(str, map), null, null, false, z, obj, aVar);
    }

    public void a(String str, Map<String, String> map, String str2, boolean z, Object obj, a aVar) {
        a(str, map, str2, true, z, obj, aVar);
    }

    public void a(String str, Map<String, String> map, String str2, boolean z, boolean z2, Object obj, a aVar) {
        if (this.f15755b) {
            this.f15756c.execute(new RunnableC0565b(str, map, str2, aVar, z, z2, obj));
        }
    }
}
