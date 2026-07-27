package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.model.CutInfo;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class p24 {
    public static UCrop.Options a(Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        PictureSelectionConfig pictureSelectionConfigC = PictureSelectionConfig.c();
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        int iB = 0;
        if (pictureCropParameterStyle != null) {
            i3 = pictureCropParameterStyle.e;
            z = pictureCropParameterStyle.f13122a;
            i = pictureCropParameterStyle.f13123b;
            if (i == 0) {
                i = 0;
            }
            i2 = pictureCropParameterStyle.f13124c;
            if (i2 == 0) {
                i2 = 0;
            }
            int i5 = pictureCropParameterStyle.d;
            if (i5 != 0) {
                iB = i5;
            }
        } else {
            boolean zA = pictureSelectionConfigC.I0;
            if (!zA) {
                zA = yg.a(context, R.attr.picture_statusFontColor);
            }
            z = zA;
            int iB2 = pictureSelectionConfigC.N0;
            if (iB2 == 0) {
                iB2 = yg.b(context, R.attr.picture_crop_toolbar_bg);
            }
            i = iB2;
            int iB3 = pictureSelectionConfigC.O0;
            if (iB3 == 0) {
                iB3 = yg.b(context, R.attr.picture_crop_status_color);
            }
            i2 = iB3;
            int i6 = pictureSelectionConfigC.P0;
            iB = i6 != 0 ? i6 : yg.b(context, R.attr.picture_crop_title_color);
            i3 = 0;
        }
        UCrop.Options options = pictureSelectionConfigC.B0;
        if (options == null) {
            options = new UCrop.Options();
        }
        options.isOpenWhiteStatusBar(z);
        options.setToolbarColor(i);
        options.setStatusBarColor(i2);
        options.setToolbarWidgetColor(iB);
        options.setCircleDimmedLayer(pictureSelectionConfigC.k0);
        options.setDimmedLayerColor(pictureSelectionConfigC.n0);
        options.setDimmedLayerBorderColor(pictureSelectionConfigC.o0);
        options.setCircleStrokeWidth(pictureSelectionConfigC.p0);
        options.setShowCropFrame(pictureSelectionConfigC.q0);
        options.setDragFrameEnabled(pictureSelectionConfigC.y0);
        options.setShowCropGrid(pictureSelectionConfigC.r0);
        options.setScaleEnabled(pictureSelectionConfigC.u0);
        options.setRotateEnabled(pictureSelectionConfigC.t0);
        options.isMultipleSkipCrop(pictureSelectionConfigC.J);
        options.setHideBottomControls(pictureSelectionConfigC.s0);
        options.setCompressionQuality(pictureSelectionConfigC.u);
        options.setRenameCropFileName(pictureSelectionConfigC.h);
        options.isCamera(pictureSelectionConfigC.f13111b);
        options.setNavBarColor(i3);
        options.isWithVideoImage(pictureSelectionConfigC.A0);
        options.setFreeStyleCropEnabled(pictureSelectionConfigC.Z);
        options.setCropExitAnimation(PictureSelectionConfig.k1.f);
        options.withAspectRatio(pictureSelectionConfigC.B, pictureSelectionConfigC.C);
        options.isMultipleRecyclerAnimation(pictureSelectionConfigC.I);
        int i7 = pictureSelectionConfigC.D;
        if (i7 > 0 && (i4 = pictureSelectionConfigC.E) > 0) {
            options.withMaxResultSize(i7, i4);
        }
        return options;
    }

    public static void b(Activity activity, String str, String str2) {
        String str3;
        if (qk0.a()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            zx3.b(activity.getApplicationContext(), activity.getString(R.string.picture_not_crop_data));
            return;
        }
        PictureSelectionConfig pictureSelectionConfigC = PictureSelectionConfig.c();
        boolean zH = jv2.h(str);
        String strReplace = str2.replace("image/", ".");
        String strM = cv2.m(activity.getApplicationContext());
        if (TextUtils.isEmpty(pictureSelectionConfigC.h)) {
            str3 = c90.d("IMG_CROP_") + strReplace;
        } else {
            str3 = pictureSelectionConfigC.h;
        }
        UCrop.of((zH || md3.a()) ? Uri.parse(str) : Uri.fromFile(new File(str)), Uri.fromFile(new File(strM, str3))).withOptions(a(activity)).startAnimationActivity(activity, PictureSelectionConfig.k1.e);
    }

    public static void c(Activity activity, ArrayList<CutInfo> arrayList) {
        String strD;
        if (qk0.a()) {
            return;
        }
        if (arrayList == null || arrayList.size() == 0) {
            zx3.b(activity.getApplicationContext(), activity.getString(R.string.picture_not_crop_data));
            return;
        }
        PictureSelectionConfig pictureSelectionConfigC = PictureSelectionConfig.c();
        UCrop.Options optionsA = a(activity);
        optionsA.setCutListData(arrayList);
        int size = arrayList.size();
        int i = 0;
        if (pictureSelectionConfigC.f13110a == jv2.n() && pictureSelectionConfigC.A0) {
            if (jv2.j(size > 0 ? arrayList.get(0).getMimeType() : "")) {
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        CutInfo cutInfo = arrayList.get(i2);
                        if (cutInfo != null && jv2.i(cutInfo.getMimeType())) {
                            i = i2;
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                }
            }
        }
        if (i < size) {
            CutInfo cutInfo2 = arrayList.get(i);
            Uri uriFromFile = TextUtils.isEmpty(cutInfo2.getAndroidQToPath()) ? (jv2.h(cutInfo2.getPath()) || md3.a()) ? Uri.parse(cutInfo2.getPath()) : Uri.fromFile(new File(cutInfo2.getPath())) : Uri.fromFile(new File(cutInfo2.getAndroidQToPath()));
            String strReplace = cutInfo2.getMimeType().replace("image/", ".");
            String strM = cv2.m(activity);
            if (TextUtils.isEmpty(pictureSelectionConfigC.h)) {
                strD = c90.d("IMG_CROP_") + strReplace;
            } else {
                strD = (pictureSelectionConfigC.f13111b || size == 1) ? pictureSelectionConfigC.h : jq3.d(pictureSelectionConfigC.h);
            }
            UCrop.of(uriFromFile, Uri.fromFile(new File(strM, strD))).withOptions(optionsA).startAnimationMultipleCropActivity(activity, PictureSelectionConfig.k1.e);
        }
    }
}
