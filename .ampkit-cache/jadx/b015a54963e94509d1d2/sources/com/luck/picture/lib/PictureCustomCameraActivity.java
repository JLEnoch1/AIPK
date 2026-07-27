package com.luck.picture.lib;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.CameraView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.luck.picture.lib.camera.CustomCameraView;
import com.luck.picture.lib.camera.view.CaptureLayout;
import com.luck.picture.lib.config.PictureSelectionConfig;
import defpackage.dt;
import defpackage.ix;
import defpackage.jv2;
import defpackage.ri1;
import defpackage.tu2;
import defpackage.vh1;
import defpackage.xm2;
import defpackage.yr2;
import java.io.File;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class PictureCustomCameraActivity extends PictureSelectorCameraEmptyActivity {
    private static final String o = "PictureCustomCameraActivity";
    private CustomCameraView m;
    protected boolean n;

    class a implements dt {
        a() {
        }

        @Override // defpackage.dt
        public void a(@NonNull File file) {
            PictureCustomCameraActivity.this.f13038a.V0 = jv2.s();
            Intent intent = new Intent();
            intent.putExtra("mediaPath", file.getAbsolutePath());
            intent.putExtra("PictureSelectorConfig", PictureCustomCameraActivity.this.f13038a);
            PictureCustomCameraActivity pictureCustomCameraActivity = PictureCustomCameraActivity.this;
            if (pictureCustomCameraActivity.f13038a.f13111b) {
                pictureCustomCameraActivity.Y(intent);
            } else {
                pictureCustomCameraActivity.setResult(-1, intent);
                PictureCustomCameraActivity.this.k0();
            }
        }

        @Override // defpackage.dt
        public void b(@NonNull File file) {
            PictureCustomCameraActivity.this.f13038a.V0 = jv2.q();
            Intent intent = new Intent();
            intent.putExtra("mediaPath", file.getAbsolutePath());
            intent.putExtra("PictureSelectorConfig", PictureCustomCameraActivity.this.f13038a);
            PictureCustomCameraActivity pictureCustomCameraActivity = PictureCustomCameraActivity.this;
            if (pictureCustomCameraActivity.f13038a.f13111b) {
                pictureCustomCameraActivity.Y(intent);
            } else {
                pictureCustomCameraActivity.setResult(-1, intent);
                PictureCustomCameraActivity.this.k0();
            }
        }

        @Override // defpackage.dt
        public void onError(int i, @NonNull String str, @Nullable Throwable th) {
            Log.i(PictureCustomCameraActivity.o, "onError: " + str);
        }
    }

    private void h0() {
        if (this.m == null) {
            CustomCameraView customCameraView = new CustomCameraView(getContext());
            this.m = customCameraView;
            setContentView(customCameraView);
            i0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(File file, ImageView imageView) {
        ri1 ri1Var;
        if (this.f13038a == null || (ri1Var = PictureSelectionConfig.f13109l1) == null || file == null) {
            return;
        }
        ri1Var.b(getContext(), file.getAbsolutePath(), imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(tu2 tu2Var, View view) {
        if (!isFinishing()) {
            tu2Var.dismiss();
        }
        xm2 xm2Var = PictureSelectionConfig.m1;
        if (xm2Var != null) {
            xm2Var.onCancel();
        }
        x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(tu2 tu2Var, View view) {
        if (!isFinishing()) {
            tu2Var.dismiss();
        }
        yr2.c(getContext());
        this.n = true;
    }

    protected void i0() {
        this.m.setPictureSelectionConfig(this.f13038a);
        this.m.setBindToLifecycle((LifecycleOwner) new WeakReference(this).get());
        int i = this.f13038a.x;
        if (i > 0) {
            this.m.setRecordVideoMaxTime(i);
        }
        int i2 = this.f13038a.y;
        if (i2 > 0) {
            this.m.setRecordVideoMinTime(i2);
        }
        CameraView cameraView = this.m.getCameraView();
        if (cameraView != null && this.f13038a.l) {
            cameraView.toggleCamera();
        }
        CaptureLayout captureLayout = this.m.getCaptureLayout();
        if (captureLayout != null) {
            captureLayout.setButtonFeatures(this.f13038a.k);
        }
        this.m.setImageCallbackListener(new vh1() { // from class: ru2
            @Override // defpackage.vh1
            public final void a(File file, ImageView imageView) {
                this.f26013a.j0(file, imageView);
            }
        });
        this.m.setCameraListener(new a());
        this.m.setOnClickListener(new ix() { // from class: su2
            @Override // defpackage.ix
            public final void onClick() {
                this.f26316a.k0();
            }
        });
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, android.app.Activity
    public boolean isImmersive() {
        return false;
    }

    protected void n0(boolean z, String str) {
        if (isFinishing()) {
            return;
        }
        final tu2 tu2Var = new tu2(getContext(), R.layout.picture_wind_base_dialog);
        tu2Var.setCancelable(false);
        tu2Var.setCanceledOnTouchOutside(false);
        Button button = (Button) tu2Var.findViewById(R.id.btn_cancel);
        Button button2 = (Button) tu2Var.findViewById(R.id.btn_commit);
        button2.setText(getString(R.string.picture_go_setting));
        TextView textView = (TextView) tu2Var.findViewById(R.id.tvTitle);
        TextView textView2 = (TextView) tu2Var.findViewById(R.id.tv_content);
        textView.setText(getString(R.string.picture_prompt));
        textView2.setText(str);
        button.setOnClickListener(new View.OnClickListener() { // from class: pu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f25325a.l0(tu2Var, view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: qu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f25711a.m0(tu2Var, view);
            }
        });
        tu2Var.show();
    }

    @Override // com.luck.picture.lib.PictureSelectorCameraEmptyActivity, androidx.activity.ComponentActivity, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed, reason: merged with bridge method [inline-methods] */
    public void k0() {
        xm2 xm2Var;
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig != null && pictureSelectionConfig.f13111b && (xm2Var = PictureSelectionConfig.m1) != null) {
            xm2Var.onCancel();
        }
        x();
    }

    @Override // com.luck.picture.lib.PictureSelectorCameraEmptyActivity, com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        getWindow().setFlags(1024, 1024);
        getWindow().setFlags(TTAdConstant.KEY_CLICK_AREA, TTAdConstant.KEY_CLICK_AREA);
        getWindow().setFlags(134217728, 134217728);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        getWindow().addFlags(128);
        super.onCreate(bundle);
        if (!(yr2.a(this, "android.permission.READ_EXTERNAL_STORAGE") && yr2.a(this, "android.permission.WRITE_EXTERNAL_STORAGE"))) {
            yr2.requestPermissions(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
            return;
        }
        if (!yr2.a(this, "android.permission.CAMERA")) {
            yr2.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 2);
        } else if (yr2.a(this, "android.permission.RECORD_AUDIO")) {
            h0();
        } else {
            yr2.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 4);
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorCameraEmptyActivity, com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                n0(true, getString(R.string.picture_jurisdiction));
                return;
            } else {
                yr2.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 2);
                return;
            }
        }
        if (i != 2) {
            if (i != 4) {
                return;
            }
            if (iArr.length <= 0 || iArr[0] != 0) {
                n0(false, getString(R.string.picture_audio));
                return;
            } else {
                h0();
                return;
            }
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            n0(true, getString(R.string.picture_camera));
        } else if (yr2.a(this, "android.permission.RECORD_AUDIO")) {
            h0();
        } else {
            yr2.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 4);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.n) {
            if (!(yr2.a(this, "android.permission.READ_EXTERNAL_STORAGE") && yr2.a(this, "android.permission.WRITE_EXTERNAL_STORAGE"))) {
                n0(false, getString(R.string.picture_jurisdiction));
            } else if (!yr2.a(this, "android.permission.CAMERA")) {
                n0(false, getString(R.string.picture_camera));
            } else if (yr2.a(this, "android.permission.RECORD_AUDIO")) {
                h0();
            } else {
                n0(false, getString(R.string.picture_audio));
            }
            this.n = false;
        }
    }
}
