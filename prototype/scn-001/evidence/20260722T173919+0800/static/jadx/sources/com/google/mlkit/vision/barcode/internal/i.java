package com.google.mlkit.vision.barcode.internal;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.mlkit_vision_barcode.d0;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqi;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import com.google.mlkit.common.MlKitException;
import defpackage.a36;
import defpackage.aw6;
import defpackage.bk;
import defpackage.bw6;
import defpackage.co6;
import defpackage.d36;
import defpackage.dw6;
import defpackage.ew6;
import defpackage.fp6;
import defpackage.gk1;
import defpackage.h36;
import defpackage.hb2;
import defpackage.ik;
import defpackage.kl1;
import defpackage.mz2;
import defpackage.o02;
import defpackage.qn;
import defpackage.qv6;
import defpackage.sn6;
import defpackage.vo6;
import defpackage.wn6;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends o02 {
    private static final gk1 j = gk1.b();

    @VisibleForTesting
    static boolean k = true;
    private final ik d;
    private final j e;
    private final bw6 f;
    private final dw6 g;
    private final qn h = new qn();
    private boolean i;

    public i(hb2 hb2Var, ik ikVar, j jVar, bw6 bw6Var) {
        mz2.l(hb2Var, "MlKitContext can not be null");
        mz2.l(ikVar, "BarcodeScannerOptions can not be null");
        this.d = ikVar;
        this.e = jVar;
        this.f = bw6Var;
        this.g = dw6.a(hb2Var.b());
    }

    @WorkerThread
    private final void m(final zzrb zzrbVar, long j2, @NonNull final kl1 kl1Var, @Nullable List list) {
        final d0 d0Var = new d0();
        final d0 d0Var2 = new d0();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bk bkVar = (bk) it.next();
                d0Var.e(b.a(bkVar.h()));
                d0Var2.e(b.b(bkVar.o()));
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        this.f.f(new aw6() { // from class: com.google.mlkit.vision.barcode.internal.g
            @Override // defpackage.aw6
            public final qv6 zza() {
                return this.f11616a.j(jElapsedRealtime, zzrbVar, d0Var, d0Var2, kl1Var);
            }
        }, zzrc.ON_DEVICE_BARCODE_DETECT);
        d36 d36Var = new d36();
        d36Var.e(zzrbVar);
        d36Var.f(Boolean.valueOf(k));
        d36Var.g(b.c(this.d));
        d36Var.c(d0Var.g());
        d36Var.d(d0Var2.g());
        final h36 h36VarH = d36Var.h();
        final h hVar = new h(this);
        final bw6 bw6Var = this.f;
        final zzrc zzrcVar = zzrc.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        com.google.mlkit.common.sdkinternal.a.d().execute(new Runnable() { // from class: zv6
            @Override // java.lang.Runnable
            public final void run() {
                bw6Var.h(zzrcVar, h36VarH, jElapsedRealtime, hVar);
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g.c(true != this.i ? 24301 : 24302, zzrbVar.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }

    @Override // defpackage.sb2
    @WorkerThread
    public final synchronized void b() throws MlKitException {
        this.i = this.e.S();
    }

    @Override // defpackage.sb2
    @WorkerThread
    public final synchronized void d() {
        this.e.zzb();
        k = true;
        vo6 vo6Var = new vo6();
        zzra zzraVar = this.i ? zzra.TYPE_THICK : zzra.TYPE_THIN;
        bw6 bw6Var = this.f;
        vo6Var.e(zzraVar);
        fp6 fp6Var = new fp6();
        fp6Var.i(b.c(this.d));
        vo6Var.g(fp6Var.j());
        bw6Var.d(ew6.d(vo6Var), zzrc.ON_DEVICE_BARCODE_CLOSE);
    }

    final /* synthetic */ qv6 j(long j2, zzrb zzrbVar, d0 d0Var, d0 d0Var2, kl1 kl1Var) {
        fp6 fp6Var = new fp6();
        co6 co6Var = new co6();
        co6Var.c(Long.valueOf(j2));
        co6Var.d(zzrbVar);
        co6Var.e(Boolean.valueOf(k));
        Boolean bool = Boolean.TRUE;
        co6Var.a(bool);
        co6Var.b(bool);
        fp6Var.h(co6Var.f());
        fp6Var.i(b.c(this.d));
        fp6Var.e(d0Var.g());
        fp6Var.f(d0Var2.g());
        int iF = kl1Var.f();
        int iC = j.c(kl1Var);
        wn6 wn6Var = new wn6();
        wn6Var.a(iF != -1 ? iF != 35 ? iF != 842094169 ? iF != 16 ? iF != 17 ? zzqi.UNKNOWN_FORMAT : zzqi.NV21 : zzqi.NV16 : zzqi.YV12 : zzqi.YUV_420_888 : zzqi.BITMAP);
        wn6Var.b(Integer.valueOf(iC));
        fp6Var.g(wn6Var.d());
        vo6 vo6Var = new vo6();
        vo6Var.e(this.i ? zzra.TYPE_THICK : zzra.TYPE_THIN);
        vo6Var.g(fp6Var.j());
        return ew6.d(vo6Var);
    }

    final /* synthetic */ qv6 k(h36 h36Var, int i, sn6 sn6Var) {
        vo6 vo6Var = new vo6();
        vo6Var.e(this.i ? zzra.TYPE_THICK : zzra.TYPE_THIN);
        a36 a36Var = new a36();
        a36Var.a(Integer.valueOf(i));
        a36Var.c(h36Var);
        a36Var.b(sn6Var);
        vo6Var.d(a36Var.e());
        return ew6.d(vo6Var);
    }

    @Override // defpackage.o02
    @WorkerThread
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final synchronized List i(@NonNull kl1 kl1Var) throws MlKitException {
        List listA;
        qn qnVar = this.h;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        qnVar.a(kl1Var);
        try {
            listA = this.e.a(kl1Var);
            m(zzrb.NO_ERROR, jElapsedRealtime, kl1Var, listA);
            k = false;
        } catch (MlKitException e) {
            m(e.getErrorCode() == 14 ? zzrb.MODEL_NOT_DOWNLOADED : zzrb.UNKNOWN_ERROR, jElapsedRealtime, kl1Var, null);
            throw e;
        }
        return listA;
    }
}
