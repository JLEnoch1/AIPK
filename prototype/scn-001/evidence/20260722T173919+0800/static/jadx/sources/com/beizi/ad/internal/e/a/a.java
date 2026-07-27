package com.beizi.ad.internal.e.a;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.beizi.ad.i;
import com.beizi.ad.internal.f;
import com.beizi.ad.internal.f.c;
import com.beizi.ad.internal.h;
import com.beizi.ad.internal.h.d;
import com.beizi.ad.internal.h.e;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.k;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f6503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f f6504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.beizi.ad.internal.d.a f6505c;
    int f;
    boolean d = false;
    boolean e = false;
    private boolean g = false;
    private final Handler h = new b(this);
    private long i = -1;
    private long j = -1;

    /* JADX INFO: renamed from: com.beizi.ad.internal.e.a.a$1, reason: invalid class name */
    class AnonymousClass1 implements com.beizi.ad.internal.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f6506a;

        @Override // com.beizi.ad.internal.f.b
        public k a() {
            return k.NATIVE;
        }

        @Override // com.beizi.ad.internal.f.b
        public boolean b() {
            return true;
        }

        @Override // com.beizi.ad.internal.f.b
        public com.beizi.ad.internal.view.c c() {
            return null;
        }

        @Override // com.beizi.ad.internal.f.b
        public i d() {
            return this.f6506a;
        }

        @Override // com.beizi.ad.internal.f.b
        public String e() {
            return "";
        }

        @Override // com.beizi.ad.internal.f.b
        public String f() {
            return this.f6506a.f();
        }

        @Override // com.beizi.ad.internal.f.b
        public String g() {
            return null;
        }

        @Override // com.beizi.ad.internal.f.b
        public void h() {
            this.f6506a.h();
        }

        @Override // com.beizi.ad.internal.f.b
        public boolean i() {
            return false;
        }

        @Override // com.beizi.ad.internal.f.b
        public c j() {
            return null;
        }

        @Override // com.beizi.ad.internal.f.b
        public String k() {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.e.a.a$a, reason: collision with other inner class name */
    private class AsyncTaskC0130a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f f6507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f6508b;
        private final String d;
        private final HashMap<String, Object> e;
        private final boolean f;
        private final long g;
        private final long h;

        /* synthetic */ AsyncTaskC0130a(a aVar, f fVar, String str, int i, HashMap map, boolean z, long j, long j2, AnonymousClass1 anonymousClass1) {
            this(fVar, str, i, map, z, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.beizi.ad.internal.h.d, android.os.AsyncTask
        /* JADX INFO: renamed from: a */
        public void onPostExecute(e eVar) {
            f fVar;
            c cVar;
            if (this.f || (fVar = this.f6507a) == null) {
                return;
            }
            if (eVar == null || !eVar.a()) {
                cVar = null;
            } else {
                cVar = new c(eVar, k.NATIVE);
                if (this.e.containsKey("ORIENTATION")) {
                    cVar.a("ORIENTATION", this.e.get("ORIENTATION"));
                }
            }
            fVar.a(cVar);
        }

        private AsyncTaskC0130a(f fVar, String str, int i, HashMap<String, Object> map, boolean z, long j, long j2) {
            super(true, true);
            this.f6507a = fVar;
            this.d = str;
            this.f6508b = i;
            this.e = map;
            this.f = z;
            this.g = j;
            this.h = j2;
        }

        @Override // com.beizi.ad.internal.h.d
        protected String a() {
            StringBuilder sb = new StringBuilder(this.d);
            sb.append("&reason=");
            sb.append(this.f6508b);
            sb.append("&uid=");
            sb.append(Uri.encode(com.beizi.ad.internal.h.a.a().d()));
            if (this.g > 0) {
                sb.append("&latency=");
                sb.append(Uri.encode(String.valueOf(this.g)));
            }
            if (this.h > 0) {
                sb.append("&total_latency=");
                sb.append(Uri.encode(String.valueOf(this.h)));
            }
            return sb.toString();
        }
    }

    static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<a> f6510a;

        public b(a aVar) {
            this.f6510a = new WeakReference<>(aVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            a aVar = this.f6510a.get();
            if (aVar == null || aVar.e) {
                return;
            }
            try {
                aVar.a(0);
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                aVar.f6505c = null;
                throw th;
            }
            aVar.f6505c = null;
        }
    }

    private a(com.beizi.ad.internal.d.a aVar, f fVar, c cVar) {
        if (aVar == null) {
            this.f = 3;
        } else {
            this.f6504b = fVar;
            this.f6505c = aVar;
            this.f6503a = cVar;
            b();
            d();
            try {
                com.beizi.ad.internal.e.a.b bVar = (com.beizi.ad.internal.e.a.b) Class.forName(aVar.a()).newInstance();
                if (fVar.c() != null) {
                    bVar.a(fVar.c().b(), aVar.e(), aVar.b(), this, fVar.d());
                } else {
                    this.f = 1;
                }
            } catch (ClassCastException e) {
                a(e, aVar.a());
            } catch (ClassNotFoundException e2) {
                a(e2, aVar.a());
            } catch (IllegalAccessException e3) {
                a(e3, aVar.a());
            } catch (InstantiationException e4) {
                a(e4, aVar.a());
            } catch (LinkageError e5) {
                a(e5, aVar.a());
            }
        }
        int i = this.f;
        if (i != -1) {
            a(i);
        }
    }

    public static a a(com.beizi.ad.internal.d.a aVar, f fVar, c cVar) {
        return new a(aVar, fVar, cVar);
    }

    @SuppressLint({"InlinedApi", "NewApi"})
    private void b(int i) {
        if (this.e) {
            return;
        }
        f fVar = this.f6504b;
        com.beizi.ad.internal.d.a aVar = this.f6505c;
        if (aVar == null || o.a(aVar.f())) {
            if (i == -1 || fVar == null) {
                return;
            }
            fVar.a((c) null);
            return;
        }
        boolean z = i == -1 ? true : (fVar == null || fVar.b() == null || fVar.b().size() <= 0) ? false : true;
        try {
            new AsyncTaskC0130a(this, fVar, this.f6505c.f(), i, this.f6505c.g(), z, f(), a(fVar), null).executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
        } catch (RejectedExecutionException | Exception unused) {
        }
        if (!z || i == -1 || fVar == null) {
            return;
        }
        fVar.a((c) null);
    }

    private long f() {
        long j = this.i;
        if (j <= 0) {
            return -1L;
        }
        long j2 = this.j;
        if (j2 > 0) {
            return j2 - j;
        }
        return -1L;
    }

    void c() {
        this.h.removeMessages(0);
    }

    protected void d() {
        this.i = System.currentTimeMillis();
    }

    protected void e() {
        this.j = System.currentTimeMillis();
    }

    private void a(Throwable th, String str) {
        if (!o.a(str)) {
            h.a().a(k.NATIVE, str);
        }
        this.f = 3;
    }

    protected void a() {
        this.f6505c = null;
    }

    public void a(int i) {
        if (this.d || this.e) {
            return;
        }
        e();
        c();
        b(i);
        this.e = true;
        a();
    }

    private long a(f fVar) {
        if (fVar == null) {
            return -1L;
        }
        long j = this.j;
        if (j > 0) {
            return fVar.a(j);
        }
        return -1L;
    }

    void b() {
        if (this.d || this.e) {
            return;
        }
        this.h.sendEmptyMessageDelayed(0, 15000L);
    }

    public void a(boolean z) {
        this.g = z;
        if (z) {
            a();
        }
    }
}
