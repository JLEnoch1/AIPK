package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyu;
import com.google.mlkit.common.MlKitException;
import defpackage.bk;
import defpackage.bw6;
import defpackage.gk1;
import defpackage.ik;
import defpackage.kl1;
import defpackage.ko2;
import defpackage.ml2;
import defpackage.mz2;
import defpackage.nj6;
import defpackage.nx6;
import defpackage.px6;
import defpackage.qx6;
import defpackage.sz;
import defpackage.wf1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class k implements j {
    private static final zzcs h = zzcs.zzh("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11622c;
    private final Context d;
    private final ik e;
    private final bw6 f;

    @Nullable
    private nx6 g;

    k(Context context, ik ikVar, bw6 bw6Var) {
        this.d = context;
        this.e = ikVar;
        this.f = bw6Var;
    }

    static boolean b(Context context) {
        return DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    @WorkerThread
    public final boolean S() throws MlKitException {
        if (this.g != null) {
            return this.f11621b;
        }
        if (b(this.d)) {
            this.f11621b = true;
            try {
                this.g = c(DynamiteModule.f10609c, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e) {
                throw new MlKitException("Failed to create thick barcode scanner.", 13, e);
            } catch (DynamiteModule.LoadingException e2) {
                throw new MlKitException("Failed to load the bundled barcode module.", 13, e2);
            }
        } else {
            this.f11621b = false;
            if (!ko2.a(this.d, h)) {
                if (!this.f11622c) {
                    ko2.d(this.d, zzcs.zzh("barcode", "tflite_dynamite"));
                    this.f11622c = true;
                }
                b.e(this.f, zzrb.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.g = c(DynamiteModule.f10608b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.LoadingException e3) {
                b.e(this.f, zzrb.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to create thin barcode scanner.", 13, e3);
            }
        }
        b.e(this.f, zzrb.NO_ERROR);
        return this.f11621b;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    @WorkerThread
    public final List a(kl1 kl1Var) throws MlKitException {
        if (this.g == null) {
            S();
        }
        nx6 nx6Var = (nx6) mz2.k(this.g);
        if (!this.f11620a) {
            try {
                nx6Var.l();
                this.f11620a = true;
            } catch (RemoteException e) {
                throw new MlKitException("Failed to init barcode scanner.", 13, e);
            }
        }
        int iK = kl1Var.k();
        if (kl1Var.f() == 35) {
            iK = ((Image.Plane[]) mz2.k(kl1Var.i()))[0].getRowStride();
        }
        try {
            List listK = nx6Var.k(gk1.b().a(kl1Var), new zzyu(kl1Var.f(), iK, kl1Var.g(), sz.a(kl1Var.j()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                arrayList.add(new bk(new nj6((zzyb) it.next()), kl1Var.e()));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new MlKitException("Failed to run barcode scanner.", 13, e2);
        }
    }

    @VisibleForTesting
    final nx6 c(DynamiteModule.a aVar, String str, String str2) throws RemoteException, DynamiteModule.LoadingException {
        boolean z;
        qx6 qx6VarB = px6.b(DynamiteModule.d(this.d, aVar, str).c(str2));
        ik ikVar = this.e;
        wf1 wf1VarE = ml2.e(this.d);
        int iA = ikVar.a();
        if (ikVar.d()) {
            z = true;
        } else {
            this.e.b();
            z = false;
        }
        return qx6VarB.M(wf1VarE, new zzyd(iA, z));
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    @WorkerThread
    public final void zzb() {
        nx6 nx6Var = this.g;
        if (nx6Var != null) {
            try {
                nx6Var.E();
            } catch (RemoteException e) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e);
            }
            this.g = null;
            this.f11620a = false;
        }
    }
}
