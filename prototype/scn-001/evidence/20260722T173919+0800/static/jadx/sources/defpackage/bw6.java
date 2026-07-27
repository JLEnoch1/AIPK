package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.d0;
import com.google.android.gms.internal.mlkit_vision_barcode.zzbw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import com.google.mlkit.common.sdkinternal.a;
import com.google.mlkit.vision.barcode.internal.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class bw6 {

    @Nullable
    private static zzcs k;
    private static final zzcu l = zzcu.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rv6 f2293c;
    private final yi3 d;
    private final Task1 e;
    private final Task1 f;
    private final String g;
    private final int h;
    private final Map i = new HashMap();
    private final Map j = new HashMap();

    public bw6(Context context, final yi3 yi3Var, rv6 rv6Var, String str) {
        this.f2291a = context.getPackageName();
        this.f2292b = yz.a(context);
        this.d = yi3Var;
        this.f2293c = rv6Var;
        tw6.a();
        this.g = str;
        this.e = a.a().b(new Callable() { // from class: xv6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27880a.b();
            }
        });
        a aVarA = a.a();
        Objects.requireNonNull(yi3Var);
        this.f = aVarA.b(new Callable() { // from class: yv6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return yi3Var.a();
            }
        });
        zzcu zzcuVar = l;
        this.h = zzcuVar.containsKey(str) ? DynamiteModule.b(context, (String) zzcuVar.get(str)) : -1;
    }

    @VisibleForTesting
    static long a(List list, double d) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    @NonNull
    private static synchronized zzcs i() {
        zzcs zzcsVar = k;
        if (zzcsVar != null) {
            return zzcsVar;
        }
        LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
        d0 d0Var = new d0();
        for (int i = 0; i < locales.size(); i++) {
            d0Var.e(yz.b(locales.get(i)));
        }
        zzcs zzcsVarG = d0Var.g();
        k = zzcsVarG;
        return zzcsVarG;
    }

    @WorkerThread
    private final String j() {
        if (this.e.n()) {
            return (String) this.e.k();
        }
        return hu1.a().b(this.g);
    }

    @WorkerThread
    private final boolean k(zzrc zzrcVar, long j, long j2) {
        return this.i.get(zzrcVar) == null || j - ((Long) this.i.get(zzrcVar)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    final /* synthetic */ String b() throws Exception {
        return hu1.a().b(this.g);
    }

    final /* synthetic */ void c(qv6 qv6Var, zzrc zzrcVar, String str) {
        qv6Var.b(zzrcVar);
        String strD = qv6Var.D();
        iu6 iu6Var = new iu6();
        iu6Var.b(this.f2291a);
        iu6Var.c(this.f2292b);
        iu6Var.h(i());
        iu6Var.g(Boolean.TRUE);
        iu6Var.l(strD);
        iu6Var.j(str);
        iu6Var.i(this.f.n() ? (String) this.f.k() : this.d.a());
        iu6Var.d(10);
        iu6Var.k(Integer.valueOf(this.h));
        qv6Var.c(iu6Var);
        this.f2293c.a(qv6Var);
    }

    public final void d(qv6 qv6Var, zzrc zzrcVar) {
        e(qv6Var, zzrcVar, j());
    }

    public final void e(final qv6 qv6Var, final zzrc zzrcVar, final String str) {
        a.d().execute(new Runnable() { // from class: vv6
            @Override // java.lang.Runnable
            public final void run() {
                this.f27230a.c(qv6Var, zzrcVar, str);
            }
        });
    }

    @WorkerThread
    public final void f(aw6 aw6Var, zzrc zzrcVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(zzrcVar, jElapsedRealtime, 30L)) {
            this.i.put(zzrcVar, Long.valueOf(jElapsedRealtime));
            e(aw6Var.zza(), zzrcVar, j());
        }
    }

    final /* synthetic */ void g(zzrc zzrcVar, h hVar) {
        tx5 tx5Var = (tx5) this.j.get(zzrcVar);
        if (tx5Var != null) {
            for (Object obj : tx5Var.zzw()) {
                ArrayList arrayList = new ArrayList(tx5Var.zze(obj));
                Collections.sort(arrayList);
                qn6 qn6Var = new qn6();
                Iterator it = arrayList.iterator();
                long jLongValue = 0;
                while (it.hasNext()) {
                    jLongValue += ((Long) it.next()).longValue();
                }
                qn6Var.a(Long.valueOf(jLongValue / ((long) arrayList.size())));
                qn6Var.c(Long.valueOf(a(arrayList, 100.0d)));
                qn6Var.f(Long.valueOf(a(arrayList, 75.0d)));
                qn6Var.d(Long.valueOf(a(arrayList, 50.0d)));
                qn6Var.b(Long.valueOf(a(arrayList, 25.0d)));
                qn6Var.e(Long.valueOf(a(arrayList, 0.0d)));
                e(hVar.a(obj, arrayList.size(), qn6Var.g()), zzrcVar, j());
            }
            this.j.remove(zzrcVar);
        }
    }

    final /* synthetic */ void h(final zzrc zzrcVar, Object obj, long j, final h hVar) {
        if (!this.j.containsKey(zzrcVar)) {
            this.j.put(zzrcVar, zzbw.zzz());
        }
        ((tx5) this.j.get(zzrcVar)).zzt(obj, Long.valueOf(j));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(zzrcVar, jElapsedRealtime, 30L)) {
            this.i.put(zzrcVar, Long.valueOf(jElapsedRealtime));
            a.d().execute(new Runnable() { // from class: wv6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27569a.g(zzrcVar, hVar);
                }
            });
        }
    }
}
