package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_common.f;
import com.google.android.gms.internal.mlkit_vision_common.zzii;
import com.google.android.gms.internal.mlkit_vision_common.zzio;
import com.google.android.gms.internal.mlkit_vision_common.zziv;
import com.google.android.gms.internal.mlkit_vision_common.zzp;
import com.google.android.gms.internal.mlkit_vision_common.zzr;
import com.google.mlkit.common.sdkinternal.a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class fi6 {

    @Nullable
    private static zzp k;
    private static final zzr l = zzr.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rh6 f20843c;
    private final yi3 d;
    private final Task1 e;
    private final Task1 f;
    private final String g;
    private final int h;
    private final Map i = new HashMap();
    private final Map j = new HashMap();

    public fi6(Context context, final yi3 yi3Var, rh6 rh6Var, String str) {
        this.f20841a = context.getPackageName();
        this.f20842b = yz.a(context);
        this.d = yi3Var;
        this.f20843c = rh6Var;
        fj6.a();
        this.g = str;
        this.e = a.a().b(new Callable() { // from class: zh6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f28717a.a();
            }
        });
        a aVarA = a.a();
        yi3Var.getClass();
        this.f = aVarA.b(new Callable() { // from class: bi6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return yi3Var.a();
            }
        });
        zzr zzrVar = l;
        this.h = zzrVar.containsKey(str) ? DynamiteModule.b(context, (String) zzrVar.get(str)) : -1;
    }

    @NonNull
    private static synchronized zzp d() {
        zzp zzpVar = k;
        if (zzpVar != null) {
            return zzpVar;
        }
        LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
        f fVar = new f();
        for (int i = 0; i < locales.size(); i++) {
            fVar.c(yz.b(locales.get(i)));
        }
        zzp zzpVarD = fVar.d();
        k = zzpVarD;
        return zzpVarD;
    }

    final /* synthetic */ String a() throws Exception {
        return hu1.a().b(this.g);
    }

    final /* synthetic */ void b(ph6 ph6Var, zziv zzivVar, String str) {
        ph6Var.a(zzivVar);
        String strS = ph6Var.S();
        we6 we6Var = new we6();
        we6Var.b(this.f20841a);
        we6Var.c(this.f20842b);
        we6Var.h(d());
        we6Var.g(Boolean.TRUE);
        we6Var.l(strS);
        we6Var.j(str);
        we6Var.i(this.f.n() ? (String) this.f.k() : this.d.a());
        we6Var.d(10);
        we6Var.k(Integer.valueOf(this.h));
        ph6Var.c(we6Var);
        this.f20843c.a(ph6Var);
    }

    @WorkerThread
    public final void c(zi6 zi6Var, final zziv zzivVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.i.get(zzivVar) != null && jElapsedRealtime - ((Long) this.i.get(zzivVar)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.i.put(zzivVar, Long.valueOf(jElapsedRealtime));
        int i = zi6Var.f28723a;
        int i2 = zi6Var.f28724b;
        int i3 = zi6Var.f28725c;
        int i4 = zi6Var.d;
        int i5 = zi6Var.e;
        long j = zi6Var.f;
        int i6 = zi6Var.g;
        t96 t96Var = new t96();
        t96Var.d(i != -1 ? i != 35 ? i != 842094169 ? i != 16 ? i != 17 ? zzii.UNKNOWN_FORMAT : zzii.NV21 : zzii.NV16 : zzii.YV12 : zzii.YUV_420_888 : zzii.BITMAP);
        t96Var.f(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? zzio.ANDROID_MEDIA_IMAGE : zzio.FILEPATH : zzio.BYTEBUFFER : zzio.BYTEARRAY : zzio.BITMAP);
        t96Var.c(Integer.valueOf(i3));
        t96Var.e(Integer.valueOf(i4));
        t96Var.g(Integer.valueOf(i5));
        t96Var.b(Long.valueOf(j));
        t96Var.h(Integer.valueOf(i6));
        y96 y96VarJ = t96Var.j();
        ja6 ja6Var = new ja6();
        ja6Var.d(y96VarJ);
        final ph6 ph6VarD = hi6.d(ja6Var);
        final String strB = this.e.n() ? (String) this.e.k() : hu1.a().b(this.g);
        a.d().execute(new Runnable() { // from class: di6
            @Override // java.lang.Runnable
            public final void run() {
                this.f20183a.b(ph6VarD, zzivVar, strB);
            }
        });
    }
}
