package com.example.app_barcode_scanner_plugin;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.journeyapps.barcodescanner.ViewfinderView;
import com.journeyapps.barcodescanner.d;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class CustomScannerActivity extends Activity implements DecoratedBarcodeView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f8937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DecoratedBarcodeView f8938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f8939c;
    private TextView d;
    private ImageView e;
    private ViewfinderView f;

    private boolean d() {
        return getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    @Override // com.journeyapps.barcodescanner.DecoratedBarcodeView.a
    public void a() {
        this.d.setText(R.string.turn_on_flashlight);
        this.e.setBackgroundResource(R.drawable.electric_hand);
    }

    @Override // com.journeyapps.barcodescanner.DecoratedBarcodeView.a
    public void b() {
        this.d.setText(R.string.turn_off_flashlight);
        this.e.setBackgroundResource(R.drawable.electric_hand_on);
    }

    public void back(View view) {
        finish();
    }

    public void c(boolean z) {
        this.f.setLaserVisibility(z);
    }

    public void changeMaskColor(View view) {
        Random random = new Random();
        this.f.setMaskColor(Color.argb(100, random.nextInt(256), random.nextInt(256), random.nextInt(256)));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(4);
        if (getActionBar() != null) {
            getActionBar().hide();
        }
        setContentView(R.layout.activity_custom_scanner);
        DecoratedBarcodeView decoratedBarcodeView = (DecoratedBarcodeView) findViewById(R.id.zxing_barcode_scanner);
        this.f8938b = decoratedBarcodeView;
        decoratedBarcodeView.setTorchListener(this);
        View viewFindViewById = findViewById(R.id.switch_flashlight);
        this.f8939c = viewFindViewById;
        this.d = (TextView) viewFindViewById.findViewById(R.id.switch_flashlight_button);
        ImageView imageView = (ImageView) this.f8939c.findViewById(R.id.iv_electric_hand);
        this.e = imageView;
        imageView.setBackgroundResource(R.drawable.electric_hand);
        this.f = (ViewfinderView) findViewById(R.id.zxing_viewfinder_view);
        if (!d()) {
            this.f8939c.setVisibility(8);
        }
        d dVar = new d(this, this.f8938b);
        this.f8937a = dVar;
        dVar.p(getIntent(), bundle);
        this.f8937a.E(false);
        this.f8937a.l();
        changeMaskColor(null);
        c(true);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f8937a.u();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return this.f8938b.onKeyDown(i, keyEvent) || super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f8937a.v();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.f8937a.w(i, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f8937a.x();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f8937a.y(bundle);
    }

    public void switchFlashlight(View view) {
        if (getString(R.string.turn_on_flashlight).contentEquals(this.d.getText())) {
            this.f8938b.i();
        } else {
            this.f8938b.h();
        }
    }
}
