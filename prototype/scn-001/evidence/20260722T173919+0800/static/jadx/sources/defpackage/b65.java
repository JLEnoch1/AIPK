package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.up.j;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b65 {
    private static volatile b65 f;
    private long e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<wq4> f2013b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, wq4> f2014c = new ConcurrentHashMap();
    private final CopyOnWriteArrayList<Object> d = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f2012a = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ dz4 f2015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w95 f2016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ al5 f2017c;

        a(dz4 dz4Var, w95 w95Var, al5 al5Var) {
            this.f2015a = dz4Var;
            this.f2016b = w95Var;
            this.f2017c = al5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (Object obj : b65.this.d) {
                if (!(obj instanceof x95) && (obj instanceof SoftReference)) {
                    SoftReference softReference = (SoftReference) obj;
                    if (softReference.get() instanceof x95) {
                        softReference.get();
                    }
                }
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cw f2018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f2019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2020c;

        b(cw cwVar, j jVar, String str) {
            this.f2018a = cwVar;
            this.f2019b = jVar;
            this.f2020c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (Object obj : b65.this.d) {
                if (!(obj instanceof x95) && (obj instanceof SoftReference)) {
                    SoftReference softReference = (SoftReference) obj;
                    if (softReference.get() instanceof x95) {
                        softReference.get();
                    }
                }
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cw f2021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2022b;

        c(cw cwVar, String str) {
            this.f2021a = cwVar;
            this.f2022b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (Object obj : b65.this.d) {
                if (!(obj instanceof x95) && (obj instanceof SoftReference)) {
                    SoftReference softReference = (SoftReference) obj;
                    if (softReference.get() instanceof x95) {
                        softReference.get();
                    }
                }
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cw f2024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2025b;

        d(cw cwVar, String str) {
            this.f2024a = cwVar;
            this.f2025b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (Object obj : b65.this.d) {
                if (obj instanceof x95) {
                    ((x95) obj).j(this.f2024a, this.f2025b);
                } else if (obj instanceof SoftReference) {
                    SoftReference softReference = (SoftReference) obj;
                    if (softReference.get() instanceof x95) {
                        ((x95) softReference.get()).j(this.f2024a, this.f2025b);
                    }
                }
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cw f2027a;

        e(cw cwVar) {
            this.f2027a = cwVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (Object obj : b65.this.d) {
                if (!(obj instanceof x95) && (obj instanceof SoftReference)) {
                    SoftReference softReference = (SoftReference) obj;
                    if (softReference.get() instanceof x95) {
                        softReference.get();
                    }
                }
            }
        }
    }

    private b65() {
    }

    private void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.e < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return;
        }
        this.e = jCurrentTimeMillis;
        if (this.f2013b.isEmpty()) {
            return;
        }
        r();
    }

    private void b(Context context, int i, eg5 eg5Var, dz4 dz4Var) {
        if (dz4Var == null) {
            return;
        }
        hi5 hi5Var = new hi5();
        hi5Var.xt(context).b(i, eg5Var).d(dz4Var).j();
        this.f2014c.put(dz4Var.j(), hi5Var);
    }

    public static b65 c() {
        if (f == null) {
            synchronized (b65.class) {
                if (f == null) {
                    f = new b65();
                }
            }
        }
        return f;
    }

    private synchronized void g(Context context, int i, eg5 eg5Var, dz4 dz4Var, String str) {
        if (this.f2013b.size() <= 0) {
            u(context, i, eg5Var, dz4Var, str);
            return;
        }
        wq4 wq4VarRemove = this.f2013b.remove(0);
        wq4VarRemove.xt(context).b(i, eg5Var).d(dz4Var).j(str).j();
        this.f2014c.put(str, wq4VarRemove);
        ad5.d().e(str, dz4Var.j());
    }

    private void r() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (wq4 wq4Var : this.f2013b) {
            if (!wq4Var.xt() && jCurrentTimeMillis - wq4Var.r() > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                wq4Var.tl();
                arrayList.add(wq4Var);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f2013b.removeAll(arrayList);
    }

    private synchronized void t(Context context, int i, eg5 eg5Var, dz4 dz4Var) {
        if (this.f2013b.size() <= 0) {
            b(context, i, eg5Var, dz4Var);
            return;
        }
        wq4 wq4VarRemove = this.f2013b.remove(0);
        wq4VarRemove.xt(context).b(i, eg5Var).d(dz4Var).j();
        this.f2014c.put(dz4Var.j(), wq4VarRemove);
    }

    private void u(Context context, int i, eg5 eg5Var, dz4 dz4Var, String str) {
        if (dz4Var == null) {
            return;
        }
        hi5 hi5Var = new hi5();
        hi5Var.xt(context).b(i, eg5Var).d(dz4Var).j(str).j();
        this.f2014c.put(str, hi5Var);
        ad5.d().e(str, dz4Var.j());
    }

    public hi5 e(String str) {
        Map<String, wq4> map = this.f2014c;
        if (map != null && map.size() != 0 && !TextUtils.isEmpty(str)) {
            wq4 wq4Var = ij5.f().optInt("filter_download_url_key", 0) == 1 ? this.f2014c.get(ad5.d().c(str)) : this.f2014c.get(str);
            if (wq4Var instanceof hi5) {
                return (hi5) wq4Var;
            }
        }
        return null;
    }

    public void f(Context context, int i, eg5 eg5Var, dz4 dz4Var) {
        wq4 wq4Var;
        if (dz4Var == null || TextUtils.isEmpty(dz4Var.j())) {
            return;
        }
        boolean z = ij5.f().optInt("filter_download_url_key", 0) == 1;
        String strC = ad5.d().c(dz4Var.j());
        if (!z || TextUtils.isEmpty(strC)) {
            wq4Var = this.f2014c.get(dz4Var.j());
        } else {
            wq4Var = this.f2014c.get(strC);
            if (dz4Var instanceof jz4) {
                jz4 jz4Var = (jz4) dz4Var;
                if (TextUtils.isEmpty(jz4Var.k())) {
                    jz4Var.u(strC);
                }
            }
        }
        if (wq4Var != null) {
            wq4Var.xt(context).b(i, eg5Var).d(dz4Var).j();
            return;
        }
        if (this.f2013b.isEmpty()) {
            if (z) {
                if (!TextUtils.isEmpty(strC)) {
                    u(context, i, eg5Var, dz4Var, strC);
                    return;
                }
                String strB = ad5.d().b(dz4Var);
                if (!TextUtils.isEmpty(strB)) {
                    u(context, i, eg5Var, dz4Var, strB);
                    if (dz4Var instanceof jz4) {
                        jz4 jz4Var2 = (jz4) dz4Var;
                        if (TextUtils.isEmpty(jz4Var2.k())) {
                            jz4Var2.u(strB);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            b(context, i, eg5Var, dz4Var);
            return;
        }
        if (!z) {
            t(context, i, eg5Var, dz4Var);
            return;
        }
        if (!TextUtils.isEmpty(strC)) {
            g(context, i, eg5Var, dz4Var, strC);
            return;
        }
        String strB2 = ad5.d().b(dz4Var);
        if (TextUtils.isEmpty(strB2)) {
            t(context, i, eg5Var, dz4Var);
            return;
        }
        g(context, i, eg5Var, dz4Var, strB2);
        if (dz4Var instanceof jz4) {
            jz4 jz4Var3 = (jz4) dz4Var;
            if (TextUtils.isEmpty(jz4Var3.k())) {
                jz4Var3.u(strB2);
            }
        }
    }

    public void h(cw cwVar) {
        this.f2012a.post(new e(cwVar));
    }

    public void i(cw cwVar, j jVar, String str) {
        this.f2012a.post(new b(cwVar, jVar, str));
    }

    public void j(cw cwVar, String str) {
        this.f2012a.post(new c(cwVar, str));
    }

    public void k(dz4 dz4Var, @Nullable w95 w95Var, @Nullable al5 al5Var) {
        this.f2012a.post(new a(dz4Var, w95Var, al5Var));
    }

    public void l(x95 x95Var) {
        if (x95Var != null) {
            if (com.ss.android.socialbase.downloader.jy.j.cw().xt("fix_listener_oom", false)) {
                this.d.add(new SoftReference(x95Var));
            } else {
                this.d.add(x95Var);
            }
        }
    }

    public void m(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z = ij5.f().optInt("filter_download_url_key", 0) == 1;
        String strC = ad5.d().c(str);
        wq4 wq4Var = (!z || TextUtils.isEmpty(strC)) ? this.f2014c.get(str) : this.f2014c.get(strC);
        if (wq4Var != null) {
            if (wq4Var.j(i)) {
                this.f2013b.add(wq4Var);
                if (!z || TextUtils.isEmpty(strC)) {
                    this.f2014c.remove(str);
                } else {
                    this.f2014c.remove(strC);
                    ad5.d().f(strC);
                }
            }
            a();
        }
    }

    public void n(String str, long j, int i, al5 al5Var, w95 w95Var) {
        o(str, j, i, al5Var, w95Var, null, null);
    }

    public void o(String str, long j, int i, al5 al5Var, w95 w95Var, ly4 ly4Var, v75 v75Var) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z = ij5.f().optInt("filter_download_url_key", 0) == 1;
        String strC = ad5.d().c(str);
        wq4 wq4Var = (!z || TextUtils.isEmpty(strC)) ? this.f2014c.get(str) : this.f2014c.get(strC);
        if (wq4Var != null) {
            wq4Var.j(j).e(al5Var).f(w95Var).c(ly4Var).a(v75Var).xt(i);
        }
    }

    public void p(String str, long j, int i, al5 al5Var, w95 w95Var, v75 v75Var) {
        o(str, j, i, al5Var, w95Var, null, v75Var);
    }

    public void q(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z2 = ij5.f().optInt("filter_download_url_key", 0) == 1;
        String strC = ad5.d().c(str);
        wq4 wq4Var = (!z2 || TextUtils.isEmpty(strC)) ? this.f2014c.get(str) : this.f2014c.get(strC);
        if (wq4Var != null) {
            wq4Var.j(z);
        }
    }

    public Handler s() {
        return this.f2012a;
    }

    public void v(cw cwVar, String str) {
        this.f2012a.post(new d(cwVar, str));
    }
}
