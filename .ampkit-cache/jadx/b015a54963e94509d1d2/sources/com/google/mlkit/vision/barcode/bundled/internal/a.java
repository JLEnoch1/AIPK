package com.google.mlkit.vision.barcode.bundled.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.o;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.q;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.t;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzam;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzao;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzap;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaq;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzar;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzas;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzau;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzav;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzax;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzay;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzba;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbe;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.MultiScaleDecodingOptions;
import com.google.android.libraries.barhopper.MultiScaleDetectionOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import defpackage.ar5;
import defpackage.by6;
import defpackage.eq5;
import defpackage.ff6;
import defpackage.fm6;
import defpackage.fu6;
import defpackage.gk1;
import defpackage.gr5;
import defpackage.gw5;
import defpackage.it5;
import defpackage.j66;
import defpackage.js5;
import defpackage.l16;
import defpackage.lk;
import defpackage.lq5;
import defpackage.mk;
import defpackage.ml2;
import defpackage.mt5;
import defpackage.mz2;
import defpackage.oj6;
import defpackage.q86;
import defpackage.qz5;
import defpackage.to6;
import defpackage.wc6;
import defpackage.wf1;
import defpackage.wq5;
import defpackage.wr5;
import defpackage.yu5;
import defpackage.zv5;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
final class a extends yu5 {
    private static final int[] d = {5, 7, 7, 7, 5, 5};
    private static final double[][] e = {new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, new double[]{0.5d, 1.0d}, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzba f11603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private BarhopperV3 f11604c;

    a(Context context, zzba zzbaVar) {
        this.f11602a = context;
        this.f11603b = zzbaVar;
    }

    private final RecognitionOptions f() {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        recognitionOptions.a(this.f11603b.q());
        recognitionOptions.f(this.f11603b.w());
        recognitionOptions.b(true);
        recognitionOptions.c(true);
        return recognitionOptions;
    }

    @Nullable
    private static zzan i(@Nullable ff6 ff6Var, @Nullable String str, String str2) {
        if (ff6Var == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new zzan(ff6Var.L(), ff6Var.J(), ff6Var.G(), ff6Var.H(), ff6Var.I(), ff6Var.K(), ff6Var.O(), matcher.find() ? matcher.group(1) : null);
    }

    private final lk j(ByteBuffer byteBuffer, zzcc zzccVar, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = (BarhopperV3) mz2.k(this.f11604c);
        if (((ByteBuffer) mz2.k(byteBuffer)).isDirect()) {
            return barhopperV3.d(zzccVar.D(), zzccVar.q(), byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.g(zzccVar.D(), zzccVar.q(), byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.g(zzccVar.D(), zzccVar.q(), bArr, recognitionOptions);
    }

    private final List k(wf1 wf1Var, zzcc zzccVar, RecognitionOptions recognitionOptions) {
        lk lkVarH;
        zzar zzarVar;
        zzau zzauVar;
        zzav zzavVar;
        zzax zzaxVar;
        zzaw zzawVar;
        zzas zzasVar;
        zzao zzaoVar;
        zzap zzapVar;
        zzaq zzaqVar;
        int i;
        Point[] pointArr;
        int i2;
        zzau[] zzauVarArr;
        zzar[] zzarVarArr;
        zzam[] zzamVarArr;
        int iW = zzccVar.w();
        int i3 = -1;
        if (iW == -1) {
            lkVarH = ((BarhopperV3) mz2.k(this.f11604c)).h((Bitmap) ml2.c(wf1Var), recognitionOptions);
        } else if (iW == 17) {
            lkVarH = j((ByteBuffer) ml2.c(wf1Var), zzccVar, recognitionOptions);
        } else if (iW != 35) {
            if (iW != 842094169) {
                throw new IllegalArgumentException("Unsupported image format: " + zzccVar.w());
            }
            lkVarH = j((ByteBuffer) ml2.c(wf1Var), zzccVar, recognitionOptions);
        } else {
            lkVarH = j(((Image) mz2.k((Image) ml2.c(wf1Var))).getPlanes()[0].getBuffer(), zzccVar, recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        Matrix matrixD = gk1.b().d(zzccVar.D(), zzccVar.q(), zzccVar.A());
        for (zv5 zv5Var : lkVarH.I()) {
            if (zv5Var.H() > 0 && matrixD != null) {
                float[] fArr = new float[8];
                List listX = zv5Var.X();
                int iH = zv5Var.H();
                for (int i4 = 0; i4 < iH; i4++) {
                    int i5 = i4 + i4;
                    fArr[i5] = ((ar5) listX.get(i4)).G();
                    fArr[i5 + 1] = ((ar5) listX.get(i4)).H();
                }
                matrixD.mapPoints(fArr);
                int iA = zzccVar.A();
                for (int i6 = 0; i6 < iH; i6++) {
                    mt5 mt5Var = (mt5) zv5Var.l();
                    int i7 = i6 + i6;
                    wq5 wq5VarI = ar5.I();
                    wq5VarI.p((int) fArr[i7]);
                    wq5VarI.q((int) fArr[i7 + 1]);
                    mt5Var.p((i6 + iA) % iH, (ar5) wq5VarI.U());
                    zv5Var = (zv5) mt5Var.U();
                }
            }
            if (zv5Var.c0()) {
                fu6 fu6VarN = zv5Var.N();
                zzarVar = new zzar(fu6VarN.L() + i3, fu6VarN.I(), fu6VarN.K(), fu6VarN.J());
            } else {
                zzarVar = null;
            }
            if (zv5Var.e0()) {
                t tVarI = zv5Var.I();
                zzauVar = new zzau(tVarI.J() + i3, tVarI.I());
            } else {
                zzauVar = null;
            }
            if (zv5Var.f0()) {
                gr5 gr5VarP = zv5Var.P();
                zzavVar = new zzav(gr5VarP.I(), gr5VarP.J());
            } else {
                zzavVar = null;
            }
            if (zv5Var.h0()) {
                js5 js5VarR = zv5Var.R();
                zzaxVar = new zzax(js5VarR.J(), js5VarR.I(), js5VarR.K() + i3);
            } else {
                zzaxVar = null;
            }
            if (zv5Var.g0()) {
                wr5 wr5VarQ = zv5Var.Q();
                zzawVar = new zzaw(wr5VarQ.I(), wr5VarQ.J());
            } else {
                zzawVar = null;
            }
            if (zv5Var.d0()) {
                by6 by6VarO = zv5Var.O();
                zzasVar = new zzas(by6VarO.G(), by6VarO.H());
            } else {
                zzasVar = null;
            }
            if (zv5Var.Z()) {
                oj6 oj6VarK = zv5Var.K();
                zzaoVar = new zzao(oj6VarK.O(), oj6VarK.K(), oj6VarK.L(), oj6VarK.M(), oj6VarK.N(), i(oj6VarK.H(), zv5Var.T().zzn() ? zv5Var.T().zzt() : null, "DTSTART:([0-9TZ]*)"), i(oj6VarK.G(), zv5Var.T().zzn() ? zv5Var.T().zzt() : null, "DTEND:([0-9TZ]*)"));
            } else {
                zzaoVar = null;
            }
            if (zv5Var.a0()) {
                fm6 fm6VarL = zv5Var.L();
                q qVarG = fm6VarL.G();
                zzat zzatVar = qVarG != null ? new zzat(qVarG.J(), qVarG.N(), qVarG.M(), qVarG.I(), qVarG.L(), qVarG.K(), qVarG.O()) : null;
                String strJ = fm6VarL.J();
                String strK = fm6VarL.K();
                List listN = fm6VarL.N();
                if (listN.isEmpty()) {
                    zzauVarArr = null;
                } else {
                    zzau[] zzauVarArr2 = new zzau[listN.size()];
                    for (int i8 = 0; i8 < listN.size(); i8++) {
                        zzauVarArr2[i8] = new zzau(((t) listN.get(i8)).J() + i3, ((t) listN.get(i8)).I());
                    }
                    zzauVarArr = zzauVarArr2;
                }
                List listM = fm6VarL.M();
                if (listM.isEmpty()) {
                    zzarVarArr = null;
                } else {
                    zzar[] zzarVarArr2 = new zzar[listM.size()];
                    int i9 = 0;
                    while (i9 < listM.size()) {
                        zzarVarArr2[i9] = new zzar(((fu6) listM.get(i9)).L() + i3, ((fu6) listM.get(i9)).I(), ((fu6) listM.get(i9)).K(), ((fu6) listM.get(i9)).J());
                        i9++;
                        i3 = -1;
                    }
                    zzarVarArr = zzarVarArr2;
                }
                String[] strArr = (String[]) fm6VarL.O().toArray(new String[0]);
                List listL = fm6VarL.L();
                if (listL.isEmpty()) {
                    zzamVarArr = null;
                } else {
                    zzam[] zzamVarArr2 = new zzam[listL.size()];
                    for (int i10 = 0; i10 < listL.size(); i10++) {
                        zzamVarArr2[i10] = new zzam(((o) listL.get(i10)).I() - 1, (String[]) ((o) listL.get(i10)).H().toArray(new String[0]));
                    }
                    zzamVarArr = zzamVarArr2;
                }
                zzapVar = new zzap(zzatVar, strJ, strK, zzauVarArr, zzarVarArr, strArr, zzamVarArr);
            } else {
                zzapVar = null;
            }
            if (zv5Var.b0()) {
                to6 to6VarM = zv5Var.M();
                zzaqVar = new zzaq(to6VarM.N(), to6VarM.P(), to6VarM.Y(), to6VarM.W(), to6VarM.Q(), to6VarM.K(), to6VarM.I(), to6VarM.J(), to6VarM.L(), to6VarM.X(), to6VarM.R(), to6VarM.O(), to6VarM.M(), to6VarM.T());
            } else {
                zzaqVar = null;
            }
            switch (zv5Var.i0() - 1) {
                case 0:
                    i = 0;
                    break;
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 8;
                    break;
                case 5:
                    i = 16;
                    break;
                case 6:
                    i = 32;
                    break;
                case 7:
                    i = 64;
                    break;
                case 8:
                    i = 128;
                    break;
                case 9:
                    i = 256;
                    break;
                case 10:
                    i = 512;
                    break;
                case 11:
                    i = 1024;
                    break;
                case 12:
                    i = 2048;
                    break;
                case 13:
                    i = 4096;
                    break;
                default:
                    i = -1;
                    break;
            }
            String strW = zv5Var.W();
            String strZzt = zv5Var.T().zzn() ? zv5Var.T().zzt() : null;
            byte[] bArrZzw = zv5Var.T().zzw();
            List listX2 = zv5Var.X();
            if (listX2.isEmpty()) {
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[listX2.size()];
                for (int i11 = 0; i11 < listX2.size(); i11++) {
                    pointArr2[i11] = new Point(((ar5) listX2.get(i11)).G(), ((ar5) listX2.get(i11)).H());
                }
                pointArr = pointArr2;
            }
            switch (zv5Var.G() - 1) {
                case 1:
                    i2 = 1;
                    break;
                case 2:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 3;
                    break;
                case 4:
                    i2 = 4;
                    break;
                case 5:
                    i2 = 5;
                    break;
                case 6:
                    i2 = 6;
                    break;
                case 7:
                    i2 = 7;
                    break;
                case 8:
                    i2 = 8;
                    break;
                case 9:
                    i2 = 9;
                    break;
                case 10:
                    i2 = 10;
                    break;
                case 11:
                    i2 = 11;
                    break;
                case 12:
                    i2 = 12;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            arrayList.add(new zzay(i, strW, strZzt, bArrZzw, pointArr, i2, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
            i3 = -1;
        }
        return arrayList;
    }

    @Override // defpackage.cv5
    public final void D() {
        if (this.f11604c != null) {
            return;
        }
        this.f11604c = new BarhopperV3();
        j66 j66VarG = q86.G();
        qz5 qz5VarG = l16.G();
        int i = 16;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            it5 it5VarG = gw5.G();
            it5VarG.r(i);
            it5VarG.s(i);
            for (int i4 = 0; i4 < d[i3]; i4++) {
                double[] dArr = e[i2];
                double d2 = dArr[0] * 320.0d;
                float fSqrt = (float) Math.sqrt(dArr[1]);
                float f = (float) d2;
                it5VarG.p(f / fSqrt);
                it5VarG.q(f * fSqrt);
                i2++;
            }
            i += i;
            qz5VarG.p(it5VarG);
        }
        j66VarG.p(qz5VarG);
        try {
            InputStream inputStreamOpen = this.f11602a.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            try {
                InputStream inputStreamOpen2 = this.f11602a.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                try {
                    InputStream inputStreamOpen3 = this.f11602a.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                    try {
                        BarhopperV3 barhopperV3 = (BarhopperV3) mz2.k(this.f11604c);
                        wc6 wc6VarG = mk.G();
                        j66VarG.q(zzdf.zzs(inputStreamOpen));
                        wc6VarG.p(j66VarG);
                        eq5 eq5VarG = lq5.G();
                        eq5VarG.p(zzdf.zzs(inputStreamOpen2));
                        eq5VarG.q(zzdf.zzs(inputStreamOpen3));
                        wc6VarG.q(eq5VarG);
                        barhopperV3.b(wc6VarG.U());
                        if (inputStreamOpen3 != null) {
                            inputStreamOpen3.close();
                        }
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException e2) {
            throw new IllegalStateException("Failed to open Barcode models", e2);
        }
    }

    @Override // defpackage.cv5
    public final void E() {
        BarhopperV3 barhopperV3 = this.f11604c;
        if (barhopperV3 != null) {
            barhopperV3.close();
            this.f11604c = null;
        }
    }

    @Override // defpackage.cv5
    public final void F(zzbe zzbeVar) {
        D();
    }

    @Override // defpackage.cv5
    public final List I(wf1 wf1Var, zzcc zzccVar, zzbc zzbcVar) {
        RecognitionOptions recognitionOptionsF = f();
        MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
        multiScaleDecodingOptions.a(zzbcVar.q().A());
        multiScaleDecodingOptions.b(zzbcVar.q().q());
        multiScaleDecodingOptions.c(zzbcVar.q().w());
        recognitionOptionsF.d(multiScaleDecodingOptions);
        MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
        multiScaleDetectionOptions.a(zzbcVar.q().A());
        recognitionOptionsF.e(multiScaleDetectionOptions);
        recognitionOptionsF.g(zzbcVar.w());
        return k(wf1Var, zzccVar, recognitionOptionsF);
    }

    @Override // defpackage.cv5
    public final List P(wf1 wf1Var, zzcc zzccVar) {
        return k(wf1Var, zzccVar, f());
    }
}
