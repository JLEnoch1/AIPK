package com.journeyapps.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import com.google.zxing.DecodeHintType;
import com.google.zxing.client.android.R;
import defpackage.aa0;
import defpackage.ck;
import defpackage.da0;
import defpackage.dk;
import defpackage.fa0;
import defpackage.ke0;
import defpackage.q54;
import defpackage.q83;
import defpackage.w90;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BarcodeView extends CameraPreview {
    private DecodeMode B;
    private ck C;
    private fa0 D;
    private aa0 E;
    private Handler F;
    private final Handler.Callback G;

    private enum DecodeMode {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == R.id.zxing_decode_succeeded) {
                dk dkVar = (dk) message.obj;
                if (dkVar != null && BarcodeView.this.C != null && BarcodeView.this.B != DecodeMode.NONE) {
                    BarcodeView.this.C.b(dkVar);
                    if (BarcodeView.this.B == DecodeMode.SINGLE) {
                        BarcodeView.this.M();
                    }
                }
                return true;
            }
            if (i == R.id.zxing_decode_failed) {
                return true;
            }
            if (i != R.id.zxing_possible_result_points) {
                return false;
            }
            List<q83> list = (List) message.obj;
            if (BarcodeView.this.C != null && BarcodeView.this.B != DecodeMode.NONE) {
                BarcodeView.this.C.a(list);
            }
            return true;
        }
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = DecodeMode.NONE;
        this.C = null;
        this.G = new a();
        J();
    }

    private w90 G() {
        if (this.E == null) {
            this.E = H();
        }
        da0 da0Var = new da0();
        HashMap map = new HashMap();
        map.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, da0Var);
        w90 w90VarA = this.E.a(map);
        da0Var.b(w90VarA);
        return w90VarA;
    }

    private void J() {
        this.E = new ke0();
        this.F = new Handler(this.G);
    }

    private void K() {
        L();
        if (this.B == DecodeMode.NONE || !t()) {
            return;
        }
        fa0 fa0Var = new fa0(getCameraInstance(), G(), this.F);
        this.D = fa0Var;
        fa0Var.i(getPreviewFramingRect());
        this.D.k();
    }

    private void L() {
        fa0 fa0Var = this.D;
        if (fa0Var != null) {
            fa0Var.l();
            this.D = null;
        }
    }

    protected aa0 H() {
        return new ke0();
    }

    public void I(ck ckVar) {
        this.B = DecodeMode.SINGLE;
        this.C = ckVar;
        K();
    }

    public void M() {
        this.B = DecodeMode.NONE;
        this.C = null;
        L();
    }

    public aa0 getDecoderFactory() {
        return this.E;
    }

    public void setDecoderFactory(aa0 aa0Var) {
        q54.a();
        this.E = aa0Var;
        fa0 fa0Var = this.D;
        if (fa0Var != null) {
            fa0Var.j(G());
        }
    }

    @Override // com.journeyapps.barcodescanner.CameraPreview
    public void u() {
        L();
        super.u();
    }

    @Override // com.journeyapps.barcodescanner.CameraPreview
    protected void x() {
        super.x();
        K();
    }
}
