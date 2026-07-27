package cn.gov.zcy.flutter.plugins.face_collection;

import android.app.Activity;
import defpackage.pn1;
import defpackage.vw3;

/* JADX INFO: loaded from: classes.dex */
public final class FaceDetectImplActivityKt {
    public static final void a(Activity activity, String str) {
        pn1.f(activity, "<this>");
        pn1.f(str, "data");
        vw3.a((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new FaceDetectImplActivityKt$saveFaceImageToCache$1(activity, str));
    }
}
