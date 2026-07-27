package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import defpackage.aa0;
import defpackage.ck;
import defpackage.dk;
import defpackage.ke0;
import defpackage.q83;
import defpackage.s90;
import defpackage.sc2;
import defpackage.t90;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class DecoratedBarcodeView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BarcodeView f13010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewfinderView f13011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f13012c;
    private a d;

    public interface a {
        void a();

        void b();
    }

    private class b implements ck {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ck f13013a;

        public b(ck ckVar) {
            this.f13013a = ckVar;
        }

        @Override // defpackage.ck
        public void a(List<q83> list) {
            Iterator<q83> it = list.iterator();
            while (it.hasNext()) {
                DecoratedBarcodeView.this.f13011b.a(it.next());
            }
            this.f13013a.a(list);
        }

        @Override // defpackage.ck
        public void b(dk dkVar) {
            this.f13013a.b(dkVar);
        }
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(attributeSet);
    }

    private void c(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_view);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.zxing_view_zxing_scanner_layout, R.layout.zxing_barcode_scanner);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(R.id.zxing_barcode_surface);
        this.f13010a = barcodeView;
        if (barcodeView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
        }
        barcodeView.q(attributeSet);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(R.id.zxing_viewfinder_view);
        this.f13011b = viewfinderView;
        if (viewfinderView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        viewfinderView.setCameraPreview(this.f13010a);
        this.f13012c = (TextView) findViewById(R.id.zxing_status_view);
    }

    public void b(ck ckVar) {
        this.f13010a.I(new b(ckVar));
    }

    public void d(Intent intent) {
        int intExtra;
        Set<BarcodeFormat> setA = s90.a(intent);
        Map<DecodeHintType, ?> mapA = t90.a(intent);
        CameraSettings cameraSettings = new CameraSettings();
        if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
            cameraSettings.i(intExtra);
        }
        if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
            i();
        }
        String stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
        if (stringExtra != null) {
            setStatusText(stringExtra);
        }
        int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
        String stringExtra2 = intent.getStringExtra("CHARACTER_SET");
        new sc2().e(mapA);
        this.f13010a.setCameraSettings(cameraSettings);
        this.f13010a.setDecoderFactory(new ke0(setA, mapA, stringExtra2, intExtra2));
    }

    public void e() {
        this.f13010a.u();
    }

    public void f() {
        this.f13010a.v();
    }

    public void g() {
        this.f13010a.y();
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(R.id.zxing_barcode_surface);
    }

    public CameraSettings getCameraSettings() {
        return this.f13010a.getCameraSettings();
    }

    public aa0 getDecoderFactory() {
        return this.f13010a.getDecoderFactory();
    }

    public TextView getStatusView() {
        return this.f13012c;
    }

    public ViewfinderView getViewFinder() {
        return this.f13011b;
    }

    public void h() {
        this.f13010a.setTorch(false);
        a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void i() {
        this.f13010a.setTorch(true);
        a aVar = this.d;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            i();
            return true;
        }
        if (i == 25) {
            h();
            return true;
        }
        if (i == 27 || i == 80) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.f13010a.setCameraSettings(cameraSettings);
    }

    public void setDecoderFactory(aa0 aa0Var) {
        this.f13010a.setDecoderFactory(aa0Var);
    }

    public void setStatusText(String str) {
        TextView textView = this.f13012c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTorchListener(a aVar) {
        this.d = aVar;
    }
}
