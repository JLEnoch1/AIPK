package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzah;
import com.google.android.gms.internal.mlkit_vision_barcode.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;
import com.google.mlkit.common.MlKitException;
import defpackage.bk;
import defpackage.bs5;
import defpackage.bw6;
import defpackage.em6;
import defpackage.ik;
import defpackage.ji1;
import defpackage.kl1;
import defpackage.ko2;
import defpackage.ml2;
import defpackage.mz2;
import defpackage.pr5;
import defpackage.sz;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f11624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzah f11625c;
    private final bw6 d;

    @Nullable
    private pr5 e;

    l(Context context, ik ikVar, bw6 bw6Var) {
        zzah zzahVar = new zzah();
        this.f11625c = zzahVar;
        this.f11624b = context;
        zzahVar.f10695a = ikVar.a();
        this.d = bw6Var;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    @WorkerThread
    public final boolean S() throws MlKitException {
        if (this.e != null) {
            return false;
        }
        try {
            pr5 pr5VarJ = bs5.b(DynamiteModule.d(this.f11624b, DynamiteModule.f10608b, "com.google.android.gms.vision.dynamite").c("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).J(ml2.e(this.f11624b), this.f11625c);
            this.e = pr5VarJ;
            if (pr5VarJ == null && !this.f11623a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                ko2.c(this.f11624b, "barcode");
                this.f11623a = true;
                b.e(this.d, zzrb.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            b.e(this.d, zzrb.NO_ERROR);
            return false;
        } catch (RemoteException e) {
            throw new MlKitException("Failed to create legacy barcode detector.", 13, e);
        } catch (DynamiteModule.LoadingException e2) {
            throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, e2);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    @WorkerThread
    public final List a(kl1 kl1Var) throws MlKitException {
        zzu[] zzuVarArrL;
        if (this.e == null) {
            S();
        }
        pr5 pr5Var = this.e;
        if (pr5Var == null) {
            throw new MlKitException("Error initializing the legacy barcode scanner.", 14);
        }
        pr5 pr5Var2 = (pr5) mz2.k(pr5Var);
        zzan zzanVar = new zzan(kl1Var.k(), kl1Var.g(), 0, 0L, sz.a(kl1Var.j()));
        try {
            int iF = kl1Var.f();
            if (iF == -1) {
                zzuVarArrL = pr5Var2.l(ml2.e(kl1Var.c()), zzanVar);
            } else if (iF == 17) {
                zzuVarArrL = pr5Var2.k(ml2.e(kl1Var.d()), zzanVar);
            } else if (iF == 35) {
                Image.Plane[] planeArr = (Image.Plane[]) mz2.k(kl1Var.i());
                zzanVar.f10697a = planeArr[0].getRowStride();
                zzuVarArrL = pr5Var2.k(ml2.e(planeArr[0].getBuffer()), zzanVar);
            } else {
                if (iF != 842094169) {
                    throw new MlKitException("Unsupported image format: " + kl1Var.f(), 3);
                }
                zzuVarArrL = pr5Var2.k(ml2.e(ji1.c().b(kl1Var, false)), zzanVar);
            }
            ArrayList arrayList = new ArrayList();
            for (zzu zzuVar : zzuVarArrL) {
                arrayList.add(new bk(new em6(zzuVar), kl1Var.e()));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new MlKitException("Failed to detect with legacy barcode detector", 13, e);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    @WorkerThread
    public final void zzb() {
        pr5 pr5Var = this.e;
        if (pr5Var != null) {
            try {
                pr5Var.D();
            } catch (RemoteException e) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e);
            }
            this.e = null;
        }
    }
}
