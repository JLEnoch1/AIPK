package me.dm7.barcodescanner.zxing;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import defpackage.g83;
import defpackage.mw2;
import defpackage.qe1;
import defpackage.sc2;
import defpackage.vl;
import defpackage.xj0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import me.dm7.barcodescanner.core.BarcodeScannerView;

/* JADX INFO: loaded from: classes5.dex */
public class ZXingScannerView extends BarcodeScannerView {
    public static final List<BarcodeFormat> x;
    private sc2 u;
    private List<BarcodeFormat> v;
    private b w;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g83 f24189a;

        a(g83 g83Var) {
            this.f24189a = g83Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = ZXingScannerView.this.w;
            ZXingScannerView.this.w = null;
            ZXingScannerView.this.h();
            if (bVar != null) {
                bVar.a(this.f24189a);
            }
        }
    }

    public interface b {
        void a(g83 g83Var);
    }

    static {
        ArrayList arrayList = new ArrayList();
        x = arrayList;
        arrayList.add(BarcodeFormat.AZTEC);
        arrayList.add(BarcodeFormat.CODABAR);
        arrayList.add(BarcodeFormat.CODE_39);
        arrayList.add(BarcodeFormat.CODE_93);
        arrayList.add(BarcodeFormat.CODE_128);
        arrayList.add(BarcodeFormat.DATA_MATRIX);
        arrayList.add(BarcodeFormat.EAN_8);
        arrayList.add(BarcodeFormat.EAN_13);
        arrayList.add(BarcodeFormat.ITF);
        arrayList.add(BarcodeFormat.MAXICODE);
        arrayList.add(BarcodeFormat.PDF_417);
        arrayList.add(BarcodeFormat.QR_CODE);
        arrayList.add(BarcodeFormat.RSS_14);
        arrayList.add(BarcodeFormat.RSS_EXPANDED);
        arrayList.add(BarcodeFormat.UPC_A);
        arrayList.add(BarcodeFormat.UPC_E);
        arrayList.add(BarcodeFormat.UPC_EAN_EXTENSION);
    }

    public ZXingScannerView(Context context) {
        super(context);
        m();
    }

    private void m() {
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.put(DecodeHintType.POSSIBLE_FORMATS, getFormats());
        sc2 sc2Var = new sc2();
        this.u = sc2Var;
        sc2Var.e(enumMap);
    }

    public Collection<BarcodeFormat> getFormats() {
        List<BarcodeFormat> list = this.v;
        return list == null ? x : list;
    }

    public mw2 l(byte[] bArr, int i, int i2) {
        Rect rectB = b(i, i2);
        if (rectB == null) {
            return null;
        }
        try {
            return new mw2(bArr, i, i2, rectB.left, rectB.top, rectB.width(), rectB.height(), false);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        sc2 sc2Var;
        sc2 sc2Var2;
        if (this.w == null) {
            return;
        }
        try {
            Camera.Size previewSize = camera.getParameters().getPreviewSize();
            int i = previewSize.width;
            int i2 = previewSize.height;
            if (xj0.a(getContext()) == 1) {
                int rotationCount = getRotationCount();
                if (rotationCount == 1 || rotationCount == 3) {
                    i = i2;
                    i2 = i;
                }
                bArr = c(bArr, camera);
            }
            mw2 mw2VarL = l(bArr, i, i2);
            g83 g83VarD = null;
            if (mw2VarL != null) {
                try {
                    try {
                        try {
                            g83VarD = this.u.d(new vl(new qe1(mw2VarL)));
                            sc2Var = this.u;
                        } finally {
                            this.u.reset();
                        }
                    } catch (NullPointerException unused) {
                        sc2Var = this.u;
                    }
                } catch (ReaderException unused2) {
                    sc2Var = this.u;
                } catch (ArrayIndexOutOfBoundsException unused3) {
                    sc2Var = this.u;
                }
                sc2Var.reset();
                if (g83VarD == null) {
                    try {
                        g83VarD = this.u.d(new vl(new qe1(mw2VarL.f())));
                        sc2Var2 = this.u;
                    } catch (NotFoundException unused4) {
                        sc2Var2 = this.u;
                    } catch (Throwable th) {
                        throw th;
                    }
                    sc2Var2.reset();
                }
            }
            if (g83VarD != null) {
                new Handler(Looper.getMainLooper()).post(new a(g83VarD));
            } else {
                camera.setOneShotPreviewCallback(this);
            }
        } catch (RuntimeException e) {
            Log.e("ZXingScannerView", e.toString(), e);
        }
    }

    public void setFormats(List<BarcodeFormat> list) {
        this.v = list;
        m();
    }

    public void setResultHandler(b bVar) {
        this.w = bVar;
    }
}
