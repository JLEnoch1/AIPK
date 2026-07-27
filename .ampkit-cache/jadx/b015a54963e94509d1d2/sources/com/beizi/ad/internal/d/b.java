package com.beizi.ad.internal.d;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.k;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.concurrent.RejectedExecutionException;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    static HashMap<String, String> j = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected k f6462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected com.beizi.ad.b.b f6463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected com.beizi.ad.internal.d.a f6464c;
    protected com.beizi.ad.internal.c d;
    protected com.beizi.ad.internal.f.c f;
    private SoftReference<com.beizi.ad.internal.f> l;
    protected e e = new e(this);
    protected boolean g = false;
    protected boolean h = false;
    protected boolean i = false;
    private final Handler m = new HandlerC0128b(this);
    private long n = -1;
    private long o = -1;
    protected boolean k = false;

    /* JADX INFO: renamed from: com.beizi.ad.internal.d.b$1, reason: invalid class name */
    class AnonymousClass1 implements com.beizi.ad.internal.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f6465a;

        @Override // com.beizi.ad.internal.f.b
        public k a() {
            return this.f6465a.f6462a;
        }

        @Override // com.beizi.ad.internal.f.b
        public boolean b() {
            return true;
        }

        @Override // com.beizi.ad.internal.f.b
        public com.beizi.ad.internal.view.c c() {
            return this.f6465a.e;
        }

        @Override // com.beizi.ad.internal.f.b
        public com.beizi.ad.i d() {
            return null;
        }

        @Override // com.beizi.ad.internal.f.b
        public String e() {
            return "";
        }

        @Override // com.beizi.ad.internal.f.b
        public String f() {
            return null;
        }

        @Override // com.beizi.ad.internal.f.b
        public String g() {
            return null;
        }

        @Override // com.beizi.ad.internal.f.b
        public void h() {
            this.f6465a.e.destroy();
        }

        @Override // com.beizi.ad.internal.f.b
        public boolean i() {
            return false;
        }

        @Override // com.beizi.ad.internal.f.b
        public com.beizi.ad.internal.f.c j() {
            return null;
        }

        @Override // com.beizi.ad.internal.f.b
        public String k() {
            return null;
        }
    }

    private class a extends com.beizi.ad.internal.h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<com.beizi.ad.internal.f> f6466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f6467b;
        private final String d;
        private final HashMap<String, Object> e;
        private final boolean f;
        private final long g;
        private final long h;

        /* synthetic */ a(b bVar, com.beizi.ad.internal.f fVar, String str, int i, HashMap map, boolean z, long j, long j2, AnonymousClass1 anonymousClass1) {
            this(fVar, str, i, map, z, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.beizi.ad.internal.h.d, android.os.AsyncTask
        /* JADX INFO: renamed from: a */
        public void onPostExecute(com.beizi.ad.internal.h.e eVar) {
            com.beizi.ad.internal.f fVar;
            com.beizi.ad.internal.f.c cVar;
            if (this.f || (fVar = this.f6466a.get()) == null) {
                return;
            }
            if (eVar == null || !eVar.a()) {
                cVar = null;
            } else {
                cVar = new com.beizi.ad.internal.f.c(eVar, b.this.f6462a);
                if (this.e.containsKey("ORIENTATION")) {
                    cVar.a(this.e.get("ORIENTATION").equals("h") ? 1 : 2);
                }
            }
            fVar.a(cVar);
        }

        private a(com.beizi.ad.internal.f fVar, String str, int i, HashMap<String, Object> map, boolean z, long j, long j2) {
            super(true, true);
            this.f6466a = new WeakReference<>(fVar);
            this.d = str;
            this.f6467b = i;
            this.e = map;
            this.f = z;
            this.g = j;
            this.h = j2;
        }

        @Override // com.beizi.ad.internal.h.d
        protected String a() {
            StringBuilder sb = new StringBuilder(this.d);
            sb.append("&errorCode=");
            sb.append(this.f6467b);
            com.beizi.ad.internal.h.a aVarA = com.beizi.ad.internal.h.a.a();
            if (!o.a(aVarA.d())) {
                sb.append("&sdkuid=");
                sb.append(Uri.encode(aVarA.d()));
            }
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

    /* JADX INFO: renamed from: com.beizi.ad.internal.d.b$b, reason: collision with other inner class name */
    static class HandlerC0128b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<b> f6469a;

        public HandlerC0128b(b bVar) {
            this.f6469a = new WeakReference<>(bVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            b bVar = this.f6469a.get();
            if (bVar == null || bVar.g) {
                return;
            }
            try {
                bVar.a(0);
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                bVar.d = null;
                bVar.f6463b = null;
                bVar.f6464c = null;
                throw th;
            }
            bVar.d = null;
            bVar.f6463b = null;
            bVar.f6464c = null;
        }
    }

    b(com.beizi.ad.internal.f fVar, com.beizi.ad.internal.d.a aVar, com.beizi.ad.internal.c cVar, k kVar, com.beizi.ad.internal.f.c cVar2) {
        if (j.isEmpty()) {
            a("1", "Baidu");
            a("4", AMPSConstants.AMPS_CHANNEL_NETWORK_NAME_GDT);
            a("43", "AFP");
        }
        this.f = cVar2;
        this.l = new SoftReference<>(fVar);
        this.f6464c = aVar;
        this.d = cVar;
        this.f6462a = kVar;
        int i = aVar == null ? 3 : !l() ? 2 : -1;
        if (i != -1) {
            a(i);
        }
    }

    private boolean l() {
        String str;
        try {
            String str2 = this.f6464c.a() + "." + this.f6462a.toString();
            String str3 = j.get(str2);
            String str4 = com.beizi.ad.internal.h.a().f.get(str2);
            if (o.a(str4)) {
                if (o.a(str3)) {
                    str = getClass().getPackage().getName() + "." + str2;
                } else {
                    str = getClass().getPackage().getName() + "." + str3;
                }
                this.f6463b = (com.beizi.ad.b.b) Class.forName(str).newInstance();
            } else {
                this.f6463b = (com.beizi.ad.b.b) Class.forName(getClass().getPackage().getName() + "." + str4).getConstructor(String.class).newInstance(str2);
            }
            return true;
        } catch (ClassCastException e) {
            a(e, this.f6464c.a());
            return false;
        } catch (ClassNotFoundException e2) {
            a(e2, this.f6464c.a());
            return false;
        } catch (IllegalAccessException e3) {
            a(e3, this.f6464c.a());
            return false;
        } catch (InstantiationException e4) {
            a(e4, this.f6464c.a());
            return false;
        } catch (LinkageError e5) {
            a(e5, this.f6464c.a());
            return false;
        } catch (NoSuchMethodException e6) {
            a(e6, this.f6464c.a());
            return false;
        } catch (InvocationTargetException e7) {
            a(e7, this.f6464c.a());
            return false;
        }
    }

    private long m() {
        long j2 = this.n;
        if (j2 <= 0) {
            return -1L;
        }
        long j3 = this.o;
        if (j3 > 0) {
            return j3 - j2;
        }
        return -1L;
    }

    void a(String str, String str2) {
        j.put(str + ".SPLASH", str2 + "Splash");
        j.put(str + ".BANNER", str2 + "Banner");
        j.put(str + ".INTERSTITIAL", str2 + "Interstitial");
        j.put(str + ".NATIVE", str2 + "Native");
        j.put(str + ".REWARDEDVIDEO", str2 + "Interstitial");
    }

    protected void b() {
        com.beizi.ad.b.b bVar = this.f6463b;
        if (bVar != null) {
            bVar.b();
        }
        this.i = true;
        this.f6463b = null;
        this.f6464c = null;
    }

    public abstract void c();

    public boolean d() {
        return this.i;
    }

    void e() {
        if (this.h || this.g) {
            return;
        }
        this.m.sendEmptyMessageDelayed(0, 15000L);
    }

    void f() {
        this.m.removeMessages(0);
    }

    protected void g() {
        this.n = System.currentTimeMillis();
    }

    protected void h() {
        this.o = System.currentTimeMillis();
    }

    public abstract void i();

    public abstract void j();

    public abstract void k();

    @SuppressLint({"InlinedApi", "NewApi"})
    private void b(int i) {
        if (this.g) {
            return;
        }
        com.beizi.ad.internal.f fVar = this.l.get();
        com.beizi.ad.internal.d.a aVar = this.f6464c;
        if (aVar == null || o.a(aVar.f())) {
            if (i == -1 || fVar == null) {
                return;
            }
            fVar.a((com.beizi.ad.internal.f.c) null);
            return;
        }
        boolean z = i == -1 ? true : (fVar == null || fVar.b() == null || fVar.b().size() <= 0) ? false : true;
        try {
            new a(this, fVar, this.f6464c.f(), i, this.f6464c.g(), z, m(), a(fVar), null).execute(new Void[0]);
        } catch (RejectedExecutionException | Exception unused) {
        }
        if (!z || i == -1 || fVar == null) {
            return;
        }
        fVar.a((com.beizi.ad.internal.f.c) null);
    }

    boolean a(Class cls) {
        if (this.g) {
            return false;
        }
        com.beizi.ad.b.b bVar = this.f6463b;
        if (bVar != null && cls != null && cls.isInstance(bVar)) {
            return true;
        }
        a(3);
        return false;
    }

    protected com.beizi.ad.b.a a() {
        com.beizi.ad.internal.f fVar = this.l.get();
        if (fVar != null) {
            return fVar.d();
        }
        return null;
    }

    private void a(Throwable th, String str) {
        if (o.a(str)) {
            return;
        }
        com.beizi.ad.internal.h.a().a(this.f6462a, str);
    }

    public void a(int i) {
        if (this.h || this.g || this.i) {
            return;
        }
        h();
        f();
        b(i);
        this.g = true;
        b();
    }

    private long a(com.beizi.ad.internal.f fVar) {
        if (fVar == null) {
            return -1L;
        }
        long j2 = this.o;
        if (j2 > 0) {
            return fVar.a(j2);
        }
        return -1L;
    }

    public void a(boolean z) {
        this.k = z;
        if (z) {
            b();
        }
    }
}
