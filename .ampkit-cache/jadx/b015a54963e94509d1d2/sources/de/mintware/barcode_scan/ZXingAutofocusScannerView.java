package de.mintware.barcode_scan;

import android.content.Context;
import android.hardware.Camera;
import com.umeng.analytics.pro.f;
import defpackage.pn1;
import defpackage.vt;
import me.dm7.barcodescanner.zxing.ZXingScannerView;

/* JADX INFO: loaded from: classes5.dex */
public final class ZXingAutofocusScannerView extends ZXingScannerView {
    private boolean y;
    private boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZXingAutofocusScannerView(Context context) {
        super(context);
        pn1.f(context, f.X);
    }

    @Override // me.dm7.barcodescanner.core.BarcodeScannerView
    public void setAutoFocus(boolean z) {
        if (this.z) {
            super.setAutoFocus(this.y);
        }
    }

    @Override // me.dm7.barcodescanner.core.BarcodeScannerView
    public void setupCameraPreview(vt vtVar) {
        Camera camera;
        Camera.Parameters parameters;
        if (vtVar != null && (camera = vtVar.f27202a) != null && (parameters = camera.getParameters()) != null) {
            try {
                this.z = parameters.getSupportedFocusModes().contains("auto");
                parameters.setFocusMode("continuous-picture");
                vtVar.f27202a.setParameters(parameters);
            } catch (Exception unused) {
                this.y = true;
            }
        }
        super.setupCameraPreview(vtVar);
    }
}
