package com.luck.picture.lib;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.yalantis.ucrop.UCrop;
import defpackage.cv2;
import defpackage.fm2;
import defpackage.h64;
import defpackage.ho;
import defpackage.jv2;
import defpackage.lk1;
import defpackage.md3;
import defpackage.p24;
import defpackage.q62;
import defpackage.xm2;
import defpackage.yr2;
import defpackage.zx3;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PictureSelectorCameraEmptyActivity extends PictureBaseActivity {

    class a extends PictureThreadUtils.d<LocalMedia> {
        final /* synthetic */ boolean f;
        final /* synthetic */ Intent g;

        a(boolean z, Intent intent) {
            this.f = z;
            this.g = intent;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public LocalMedia d() {
            LocalMedia localMedia = new LocalMedia();
            boolean z = this.f;
            String strD = z ? "audio/mpeg" : "";
            if (!z) {
                long jD = 0;
                if (jv2.e(PictureSelectorCameraEmptyActivity.this.f13038a.U0)) {
                    String strN = cv2.n(PictureSelectorCameraEmptyActivity.this.getContext(), Uri.parse(PictureSelectorCameraEmptyActivity.this.f13038a.U0));
                    if (!TextUtils.isEmpty(strN)) {
                        File file = new File(strN);
                        String strD2 = jv2.d(PictureSelectorCameraEmptyActivity.this.f13038a.V0);
                        localMedia.V(file.length());
                        strD = strD2;
                    }
                    if (jv2.i(strD)) {
                        int[] iArrK = q62.k(PictureSelectorCameraEmptyActivity.this.getContext(), PictureSelectorCameraEmptyActivity.this.f13038a.U0);
                        localMedia.W(iArrK[0]);
                        localMedia.H(iArrK[1]);
                    } else if (jv2.j(strD)) {
                        q62.p(PictureSelectorCameraEmptyActivity.this.getContext(), Uri.parse(PictureSelectorCameraEmptyActivity.this.f13038a.U0), localMedia);
                        jD = q62.d(PictureSelectorCameraEmptyActivity.this.getContext(), md3.a(), PictureSelectorCameraEmptyActivity.this.f13038a.U0);
                    }
                    int iLastIndexOf = PictureSelectorCameraEmptyActivity.this.f13038a.U0.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1;
                    localMedia.I(iLastIndexOf > 0 ? h64.c(PictureSelectorCameraEmptyActivity.this.f13038a.U0.substring(iLastIndexOf)) : -1L);
                    localMedia.U(strN);
                    Intent intent = this.g;
                    localMedia.y(intent != null ? intent.getStringExtra("mediaPath") : null);
                } else {
                    File file2 = new File(PictureSelectorCameraEmptyActivity.this.f13038a.U0);
                    strD = jv2.d(PictureSelectorCameraEmptyActivity.this.f13038a.V0);
                    localMedia.V(file2.length());
                    if (jv2.i(strD)) {
                        ho.a(cv2.w(PictureSelectorCameraEmptyActivity.this.getContext(), PictureSelectorCameraEmptyActivity.this.f13038a.U0), PictureSelectorCameraEmptyActivity.this.f13038a.U0);
                        int[] iArrJ = q62.j(PictureSelectorCameraEmptyActivity.this.f13038a.U0);
                        localMedia.W(iArrJ[0]);
                        localMedia.H(iArrJ[1]);
                    } else if (jv2.j(strD)) {
                        int[] iArrQ = q62.q(PictureSelectorCameraEmptyActivity.this.f13038a.U0);
                        jD = q62.d(PictureSelectorCameraEmptyActivity.this.getContext(), md3.a(), PictureSelectorCameraEmptyActivity.this.f13038a.U0);
                        localMedia.W(iArrQ[0]);
                        localMedia.H(iArrQ[1]);
                    }
                    localMedia.I(System.currentTimeMillis());
                }
                localMedia.S(PictureSelectorCameraEmptyActivity.this.f13038a.U0);
                localMedia.G(jD);
                localMedia.K(strD);
                if (md3.a() && jv2.j(localMedia.i())) {
                    localMedia.R(Environment.DIRECTORY_MOVIES);
                } else {
                    localMedia.R("Camera");
                }
                localMedia.B(PictureSelectorCameraEmptyActivity.this.f13038a.f13110a);
                localMedia.z(q62.f(PictureSelectorCameraEmptyActivity.this.getContext()));
                Context context = PictureSelectorCameraEmptyActivity.this.getContext();
                PictureSelectionConfig pictureSelectionConfig = PictureSelectorCameraEmptyActivity.this.f13038a;
                q62.v(context, localMedia, pictureSelectionConfig.d1, pictureSelectionConfig.e1);
            }
            return localMedia;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(LocalMedia localMedia) {
            int iG;
            PictureSelectorCameraEmptyActivity.this.w();
            if (!md3.a()) {
                PictureSelectorCameraEmptyActivity pictureSelectorCameraEmptyActivity = PictureSelectorCameraEmptyActivity.this;
                if (pictureSelectorCameraEmptyActivity.f13038a.i1) {
                    new com.luck.picture.lib.a(pictureSelectorCameraEmptyActivity.getContext(), PictureSelectorCameraEmptyActivity.this.f13038a.U0);
                } else {
                    pictureSelectorCameraEmptyActivity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(PictureSelectorCameraEmptyActivity.this.f13038a.U0))));
                }
            }
            PictureSelectorCameraEmptyActivity.this.X(localMedia);
            if (md3.a() || !jv2.i(localMedia.i()) || (iG = q62.g(PictureSelectorCameraEmptyActivity.this.getContext())) == -1) {
                return;
            }
            q62.t(PictureSelectorCameraEmptyActivity.this.getContext(), iG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(LocalMedia localMedia) {
        boolean zI = jv2.i(localMedia.i());
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.Y && zI) {
            String str = pictureSelectionConfig.U0;
            pictureSelectionConfig.T0 = str;
            p24.b(this, str, localMedia.i());
        } else if (pictureSelectionConfig.N && zI && !pictureSelectionConfig.E0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(localMedia);
            t(arrayList);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(localMedia);
            L(arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(List list, LocalMedia localMedia) {
        list.add(localMedia);
        C(list);
    }

    private void b0() {
        int i = this.f13038a.f13110a;
        if (i == 0 || i == 1) {
            S();
        } else if (i == 2) {
            U();
        } else {
            if (i != 3) {
                return;
            }
            T();
        }
    }

    private void i() {
        if (!yr2.a(this, "android.permission.CAMERA")) {
            yr2.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 2);
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if ((pictureSelectionConfig == null || !pictureSelectionConfig.L) ? true : yr2.a(this, "android.permission.RECORD_AUDIO")) {
            b0();
        } else {
            yr2.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 4);
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public int A() {
        return R.layout.picture_empty;
    }

    protected void Y(Intent intent) {
        boolean z = this.f13038a.f13110a == jv2.o();
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        pictureSelectionConfig.U0 = z ? y(intent) : pictureSelectionConfig.U0;
        if (TextUtils.isEmpty(this.f13038a.U0)) {
            return;
        }
        P();
        PictureThreadUtils.h(new a(z, intent));
    }

    protected void a0(Intent intent) throws Throwable {
        if (intent == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        Uri output = UCrop.getOutput(intent);
        if (output == null) {
            return;
        }
        String path = output.getPath();
        boolean zIsEmpty = TextUtils.isEmpty(path);
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        LocalMedia localMedia = new LocalMedia(pictureSelectionConfig.U0, 0L, false, pictureSelectionConfig.P ? 1 : 0, 0, pictureSelectionConfig.f13110a);
        if (md3.a()) {
            int iLastIndexOf = this.f13038a.U0.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1;
            localMedia.I(iLastIndexOf > 0 ? h64.c(this.f13038a.U0.substring(iLastIndexOf)) : -1L);
            localMedia.y(path);
            if (!zIsEmpty) {
                localMedia.V(new File(path).length());
            } else if (jv2.e(this.f13038a.U0)) {
                String strN = cv2.n(this, Uri.parse(this.f13038a.U0));
                localMedia.V(!TextUtils.isEmpty(strN) ? new File(strN).length() : 0L);
            } else {
                localMedia.V(new File(this.f13038a.U0).length());
            }
        } else {
            localMedia.I(System.currentTimeMillis());
            localMedia.V(new File(zIsEmpty ? localMedia.o() : path).length());
        }
        localMedia.E(!zIsEmpty);
        localMedia.F(path);
        localMedia.K(jv2.a(path));
        localMedia.N(-1);
        if (jv2.e(localMedia.o())) {
            if (jv2.j(localMedia.i())) {
                q62.p(getContext(), Uri.parse(localMedia.o()), localMedia);
            } else if (jv2.i(localMedia.i())) {
                int[] iArrI = q62.i(getContext(), Uri.parse(localMedia.o()));
                localMedia.W(iArrI[0]);
                localMedia.H(iArrI[1]);
            }
        } else if (jv2.j(localMedia.i())) {
            int[] iArrQ = q62.q(localMedia.o());
            localMedia.W(iArrQ[0]);
            localMedia.H(iArrQ[1]);
        } else if (jv2.i(localMedia.i())) {
            int[] iArrJ = q62.j(localMedia.o());
            localMedia.W(iArrJ[0]);
            localMedia.H(iArrJ[1]);
        }
        Context context = getContext();
        PictureSelectionConfig pictureSelectionConfig2 = this.f13038a;
        q62.u(context, localMedia, pictureSelectionConfig2.d1, pictureSelectionConfig2.e1, new fm2() { // from class: aw2
            @Override // defpackage.fm2
            public final void a(Object obj) {
                this.f1926a.Z(arrayList, (LocalMedia) obj);
            }
        });
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public void immersive() {
        int i = R.color.picture_color_transparent;
        lk1.a(this, ContextCompat.getColor(this, i), ContextCompat.getColor(this, i), this.f13039b);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, @Nullable Intent intent) throws Throwable {
        Throwable th;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 69) {
                a0(intent);
                return;
            } else {
                if (i != 909) {
                    return;
                }
                Y(intent);
                return;
            }
        }
        if (i2 == 0) {
            xm2 xm2Var = PictureSelectionConfig.m1;
            if (xm2Var != null) {
                xm2Var.onCancel();
            }
            x();
            return;
        }
        if (i2 != 96 || intent == null || (th = (Throwable) intent.getSerializableExtra(UCrop.EXTRA_ERROR)) == null) {
            return;
        }
        zx3.b(getContext(), th.getMessage());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void k0() {
        super.k0();
        x();
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig == null) {
            x();
            return;
        }
        if (pictureSelectionConfig.L) {
            return;
        }
        if (bundle == null) {
            if (yr2.a(this, "android.permission.READ_EXTERNAL_STORAGE") && yr2.a(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
                i();
            } else {
                yr2.requestPermissions(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
            }
        }
        setTheme(R.style.Picture_Theme_Translucent);
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            if (iArr.length > 0 && iArr[0] == 0) {
                yr2.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 2);
                return;
            } else {
                zx3.b(getContext(), getString(R.string.picture_jurisdiction));
                x();
                return;
            }
        }
        if (i == 2) {
            if (iArr.length > 0 && iArr[0] == 0) {
                i();
                return;
            } else {
                x();
                zx3.b(getContext(), getString(R.string.picture_camera));
                return;
            }
        }
        if (i != 4) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            i();
        } else {
            x();
            zx3.b(getContext(), getString(R.string.picture_audio));
        }
    }
}
