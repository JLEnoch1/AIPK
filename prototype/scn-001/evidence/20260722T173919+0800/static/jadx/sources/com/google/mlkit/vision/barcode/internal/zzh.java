package com.google.mlkit.vision.barcode.internal;

import android.graphics.Point;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import defpackage.Task1;
import defpackage.ar3;
import defpackage.bk;
import defpackage.bw6;
import defpackage.ew6;
import defpackage.fp6;
import defpackage.hb2;
import defpackage.ik;
import defpackage.ip6;
import defpackage.kl1;
import defpackage.ko2;
import defpackage.vo6;
import defpackage.vs3;
import defpackage.ww6;
import defpackage.xw6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzh extends MobileVisionBase implements BarcodeScanner {
    private static final ik m = new ik.a().a();
    private final boolean h;
    private final ik i;

    @Nullable
    @VisibleForTesting
    final ww6 j;
    private int k;
    private boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @VisibleForTesting
    zzh(@NonNull ik ikVar, @NonNull i iVar, @NonNull Executor executor, @NonNull bw6 bw6Var, @NonNull hb2 hb2Var) {
        super(iVar, executor);
        ikVar.b();
        this.i = ikVar;
        boolean zF = b.f();
        this.h = zF;
        fp6 fp6Var = new fp6();
        fp6Var.i(b.c(ikVar));
        ip6 ip6VarJ = fp6Var.j();
        vo6 vo6Var = new vo6();
        vo6Var.e(zF ? zzra.TYPE_THICK : zzra.TYPE_THIN);
        vo6Var.g(ip6VarJ);
        bw6Var.d(ew6.e(vo6Var, 1), zzrc.ON_DEVICE_BARCODE_CREATE);
        this.j = null;
    }

    private final Task1 q(@NonNull Task1 task1, final int i, final int i2) {
        return task1.o(new ar3() { // from class: com.google.mlkit.vision.barcode.internal.d
            @Override // defpackage.ar3
            public final Task1 then(Object obj) {
                return this.f11609a.m(i, i2, (List) obj);
            }
        });
    }

    @Override // com.google.mlkit.vision.common.internal.MobileVisionBase, java.io.Closeable, java.lang.AutoCloseable, com.google.mlkit.vision.barcode.BarcodeScanner
    public final synchronized void close() {
        ww6 ww6Var = this.j;
        if (ww6Var != null) {
            ww6Var.c(this.l);
            this.j.b();
        }
        super.close();
    }

    @Override // defpackage.jo2
    public final Feature[] h() {
        return this.h ? ko2.f23422a : new Feature[]{ko2.f23423b};
    }

    @Override // com.google.mlkit.vision.barcode.BarcodeScanner
    @NonNull
    public final Task1<List<bk>> j(@NonNull kl1 kl1Var) {
        return q(super.b(kl1Var), kl1Var.k(), kl1Var.g());
    }

    final /* synthetic */ Task1 m(int i, int i2, List list) throws Exception {
        if (this.j == null) {
            return vs3.d(list);
        }
        this.k++;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bk bkVar = (bk) it.next();
            if (bkVar.h() == -1) {
                arrayList2.add(bkVar);
            } else {
                arrayList.add(bkVar);
            }
        }
        if (arrayList.isEmpty()) {
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                Point[] pointArrD = ((bk) arrayList2.get(i3)).d();
                if (pointArrD != null) {
                    this.j.a(this.k, xw6.f(Arrays.asList(pointArrD), i, i2, 0.0f));
                }
            }
        } else {
            this.l = true;
        }
        if (true != this.i.d()) {
            list = arrayList;
        }
        return vs3.d(list);
    }
}
