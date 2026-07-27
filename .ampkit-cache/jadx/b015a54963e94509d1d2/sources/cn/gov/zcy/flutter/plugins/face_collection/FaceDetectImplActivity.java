package cn.gov.zcy.flutter.plugins.face_collection;

import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import cn.gov.zcy.flutter.plugins.face_collection.c;
import com.baidu.idl.face.platform.FaceStatusNewEnum;
import com.baidu.idl.face.platform.model.ImageInfo;
import com.baidu.idl.face.platform.ui.FaceDetectActivity;
import defpackage.ce0;
import defpackage.pn1;
import java.util.HashMap;
import kotlin.collections.k;

/* JADX INFO: loaded from: classes.dex */
public final class FaceDetectImplActivity extends FaceDetectActivity implements c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2540b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f2541a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private final void c() {
        c cVar = new c(this);
        cVar.b(this);
        cVar.setCanceledOnTouchOutside(false);
        cVar.setCancelable(false);
        cVar.show();
        onPause();
        this.f2541a = cVar;
    }

    @Override // cn.gov.zcy.flutter.plugins.face_collection.c.a
    public void a() {
        c cVar = this.f2541a;
        if (cVar != null) {
            cVar.dismiss();
        }
        View view = this.mViewBg;
        if (view != null) {
            view.setVisibility(8);
        }
        onResume();
    }

    @Override // cn.gov.zcy.flutter.plugins.face_collection.c.a
    public void b() {
        c cVar = this.f2541a;
        if (cVar != null) {
            cVar.dismiss();
        }
        setResult(1003);
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        setResult(1004);
        super.onBackPressed();
    }

    @Override // com.baidu.idl.face.platform.ui.FaceDetectActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 1002);
        }
    }

    @Override // com.baidu.idl.face.platform.ui.FaceDetectActivity, com.baidu.idl.face.platform.IDetectStrategyCallback
    public void onDetectCompletion(FaceStatusNewEnum faceStatusNewEnum, String str, HashMap<String, ImageInfo> map, HashMap<String, ImageInfo> map2) {
        pn1.f(faceStatusNewEnum, "status");
        super.onDetectCompletion(faceStatusNewEnum, str, map, map2);
        if (faceStatusNewEnum == FaceStatusNewEnum.OK && this.mIsCompletion) {
            String str2 = this.mBmpStr;
            pn1.e(str2, "mBmpStr");
            FaceDetectImplActivityKt.a(this, str2);
        } else if (faceStatusNewEnum == FaceStatusNewEnum.DetectRemindCodeTimeout) {
            View view = this.mViewBg;
            if (view != null) {
                view.setVisibility(0);
            }
            c();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        pn1.f(strArr, "permissions");
        pn1.f(iArr, "grantResults");
        if (i == 1002) {
            int iX = k.x(strArr, "android.permission.CAMERA");
            if (iX < 0 || iArr[iX] != 0) {
                setResult(1002);
                finish();
            }
        }
    }
}
