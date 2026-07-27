package com.luck.picture.lib;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.luck.picture.lib.PictureBaseActivity;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import defpackage.cv2;
import defpackage.hv2;
import defpackage.hw1;
import defpackage.im2;
import defpackage.iv2;
import defpackage.jq3;
import defpackage.jv2;
import defpackage.ku2;
import defpackage.l8;
import defpackage.lk1;
import defpackage.md3;
import defpackage.nu2;
import defpackage.q62;
import defpackage.tu2;
import defpackage.va4;
import defpackage.xm2;
import defpackage.yg;
import defpackage.yr2;
import defpackage.zx3;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PictureBaseActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PictureSelectionConfig f13038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f13039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f13040c;
    protected int d;
    protected int e;
    protected iv2 f;
    protected List<LocalMedia> g;
    protected Handler h;
    protected View i;
    protected boolean j = true;
    protected int k = 1;
    protected boolean l;

    class a extends PictureThreadUtils.d<List<File>> {
        final /* synthetic */ List f;

        a(List list) {
            this.f = list;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public List<File> d() throws Exception {
            return com.luck.picture.lib.compress.b.l(PictureBaseActivity.this.getContext()).u(this.f).r(PictureBaseActivity.this.f13038a.f13111b).z(PictureBaseActivity.this.f13038a.d).w(PictureBaseActivity.this.f13038a.F).x(PictureBaseActivity.this.f13038a.f).y(PictureBaseActivity.this.f13038a.g).q(PictureBaseActivity.this.f13038a.z).p();
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(List<File> list) {
            if (list == null || list.size() <= 0 || list.size() != this.f.size()) {
                PictureBaseActivity.this.L(this.f);
            } else {
                PictureBaseActivity.this.B(this.f, list);
            }
        }
    }

    class b implements im2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f13041a;

        b(List list) {
            this.f13041a = list;
        }

        @Override // defpackage.im2
        public void a(List<LocalMedia> list) {
            PictureBaseActivity.this.L(list);
        }

        @Override // defpackage.im2
        public void onError(Throwable th) {
            PictureBaseActivity.this.L(this.f13041a);
        }

        @Override // defpackage.im2
        public void onStart() {
        }
    }

    class c extends PictureThreadUtils.d<List<LocalMedia>> {
        final /* synthetic */ List f;

        c(List list) {
            this.f = list;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public List<LocalMedia> d() {
            int size = this.f.size();
            for (int i = 0; i < size; i++) {
                LocalMedia localMedia = (LocalMedia) this.f.get(i);
                if (localMedia != null && !TextUtils.isEmpty(localMedia.o())) {
                    if (((localMedia.w() || localMedia.v() || !TextUtils.isEmpty(localMedia.a())) ? false : true) && jv2.e(localMedia.o())) {
                        if (!jv2.h(localMedia.o())) {
                            localMedia.y(l8.a(PictureBaseActivity.this.getContext(), localMedia.o(), localMedia.t(), localMedia.f(), localMedia.i(), PictureBaseActivity.this.f13038a.D0));
                        }
                    } else if (localMedia.w() && localMedia.v()) {
                        localMedia.y(localMedia.c());
                    }
                    if (PictureBaseActivity.this.f13038a.E0) {
                        localMedia.O(true);
                        localMedia.Q(localMedia.a());
                    }
                }
            }
            return this.f;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(List<LocalMedia> list) {
            PictureBaseActivity.this.w();
            if (list != null) {
                PictureBaseActivity pictureBaseActivity = PictureBaseActivity.this;
                PictureSelectionConfig pictureSelectionConfig = pictureBaseActivity.f13038a;
                if (pictureSelectionConfig.f13111b && pictureSelectionConfig.o == 2 && pictureBaseActivity.g != null) {
                    list.addAll(list.size() > 0 ? list.size() - 1 : 0, PictureBaseActivity.this.g);
                }
                xm2 xm2Var = PictureSelectionConfig.m1;
                if (xm2Var != null) {
                    xm2Var.a(list);
                } else {
                    PictureBaseActivity.this.setResult(-1, com.luck.picture.lib.c.f(list));
                }
                PictureBaseActivity.this.x();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(List<LocalMedia> list, List<File> list2) {
        if (list == null || list2 == null) {
            x();
            return;
        }
        boolean zA = md3.a();
        int size = list.size();
        if (list2.size() == size) {
            for (int i = 0; i < size; i++) {
                File file = list2.get(i);
                if (file != null) {
                    String absolutePath = file.getAbsolutePath();
                    LocalMedia localMedia = list.get(i);
                    boolean z = !TextUtils.isEmpty(absolutePath) && jv2.h(absolutePath);
                    boolean zJ = jv2.j(localMedia.i());
                    localMedia.D((zJ || z) ? false : true);
                    if (zJ || z) {
                        absolutePath = null;
                    }
                    localMedia.C(absolutePath);
                    if (zA) {
                        localMedia.y(localMedia.c());
                    }
                }
            }
        }
        L(list);
    }

    private void D() {
        List<LocalMedia> arrayList = this.f13038a.C0;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.g = arrayList;
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        boolean z = this.f13038a.I0;
        this.f13039b = z;
        if (!z) {
            this.f13039b = yg.a(this, R.attr.picture_statusFontColor);
        }
        boolean z2 = this.f13038a.J0;
        this.f13040c = z2;
        if (!z2) {
            this.f13040c = yg.a(this, R.attr.picture_style_numComplete);
        }
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        boolean z3 = pictureSelectionConfig.K0;
        pictureSelectionConfig.W = z3;
        if (!z3) {
            pictureSelectionConfig.W = yg.a(this, R.attr.picture_style_checkNumMode);
        }
        int i = this.f13038a.L0;
        if (i != 0) {
            this.d = i;
        } else {
            this.d = yg.b(this, R.attr.colorPrimary);
        }
        int i2 = this.f13038a.M0;
        if (i2 != 0) {
            this.e = i2;
        } else {
            this.e = yg.b(this, R.attr.colorPrimaryDark);
        }
        if (this.f13038a.X) {
            va4.a().b(getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(tu2 tu2Var, View view) {
        if (isFinishing()) {
            return;
        }
        tu2Var.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int I(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.d() == null || localMediaFolder2.d() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.f(), localMediaFolder.f());
    }

    private void J() {
        if (PictureSelectionConfig.f13109l1 == null) {
            ku2.b().a();
        }
    }

    private void K() {
        if (this.f13038a.c1 && PictureSelectionConfig.m1 == null) {
            ku2.b().a();
        }
    }

    private void M(List<LocalMedia> list) {
        PictureThreadUtils.h(new c(list));
    }

    private void N() {
        if (this.f13038a != null) {
            PictureSelectionConfig.a();
            hw1.J();
            PictureThreadUtils.e(PictureThreadUtils.j());
        }
    }

    private void u(List<LocalMedia> list) {
        if (this.f13038a.w0) {
            PictureThreadUtils.h(new a(list));
        } else {
            com.luck.picture.lib.compress.b.l(this).u(list).q(this.f13038a.z).r(this.f13038a.f13111b).w(this.f13038a.F).z(this.f13038a.d).x(this.f13038a.f).y(this.f13038a.g).v(new b(list)).s();
        }
    }

    public abstract int A();

    protected void C(List<LocalMedia> list) {
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (!pictureSelectionConfig.N || pictureSelectionConfig.E0) {
            L(list);
        } else {
            t(list);
        }
    }

    protected void E() {
    }

    protected void F() {
    }

    public boolean G() {
        return true;
    }

    protected void L(List<LocalMedia> list) {
        if (md3.a() && this.f13038a.m) {
            P();
            M(list);
            return;
        }
        w();
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.f13111b && pictureSelectionConfig.o == 2 && this.g != null) {
            list.addAll(list.size() > 0 ? list.size() - 1 : 0, this.g);
        }
        if (this.f13038a.E0) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                LocalMedia localMedia = list.get(i);
                localMedia.O(true);
                localMedia.Q(localMedia.o());
            }
        }
        xm2 xm2Var = PictureSelectionConfig.m1;
        if (xm2Var != null) {
            xm2Var.a(list);
        } else {
            setResult(-1, com.luck.picture.lib.c.f(list));
        }
        x();
    }

    protected void O() {
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig == null || pictureSelectionConfig.f13111b) {
            return;
        }
        setRequestedOrientation(pictureSelectionConfig.j);
    }

    protected void P() {
        try {
            if (isFinishing()) {
                return;
            }
            if (this.f == null) {
                this.f = new iv2(getContext());
            }
            if (this.f.isShowing()) {
                this.f.dismiss();
            }
            this.f.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void Q(String str) {
        if (isFinishing()) {
            return;
        }
        final tu2 tu2Var = new tu2(getContext(), R.layout.picture_prompt_dialog);
        TextView textView = (TextView) tu2Var.findViewById(R.id.btnOk);
        ((TextView) tu2Var.findViewById(R.id.tv_content)).setText(str);
        textView.setOnClickListener(new View.OnClickListener() { // from class: lu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f24026a.H(tu2Var, view);
            }
        });
        tu2Var.show();
    }

    protected void R(List<LocalMediaFolder> list) {
        Collections.sort(list, new Comparator() { // from class: mu2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return PictureBaseActivity.I((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }

    protected void S() {
        String strD;
        Uri uriV;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            if (md3.a()) {
                uriV = q62.a(getApplicationContext(), this.f13038a.e);
                if (uriV == null) {
                    zx3.b(getContext(), "open is camera error，the uri is empty ");
                    if (this.f13038a.f13111b) {
                        x();
                        return;
                    }
                    return;
                }
                this.f13038a.U0 = uriV.toString();
            } else {
                PictureSelectionConfig pictureSelectionConfig = this.f13038a;
                int i = pictureSelectionConfig.f13110a;
                if (i == 0) {
                    i = 1;
                }
                if (TextUtils.isEmpty(pictureSelectionConfig.D0)) {
                    strD = "";
                } else {
                    boolean zM = jv2.m(this.f13038a.D0);
                    PictureSelectionConfig pictureSelectionConfig2 = this.f13038a;
                    pictureSelectionConfig2.D0 = !zM ? jq3.e(pictureSelectionConfig2.D0, ".jpeg") : pictureSelectionConfig2.D0;
                    PictureSelectionConfig pictureSelectionConfig3 = this.f13038a;
                    boolean z = pictureSelectionConfig3.f13111b;
                    strD = pictureSelectionConfig3.D0;
                    if (!z) {
                        strD = jq3.d(strD);
                    }
                }
                Context applicationContext = getApplicationContext();
                PictureSelectionConfig pictureSelectionConfig4 = this.f13038a;
                File fileF = cv2.f(applicationContext, i, strD, pictureSelectionConfig4.e, pictureSelectionConfig4.S0);
                this.f13038a.U0 = fileF.getAbsolutePath();
                uriV = cv2.v(this, fileF);
            }
            this.f13038a.V0 = jv2.q();
            if (this.f13038a.l) {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            }
            intent.putExtra("output", uriV);
            startActivityForResult(intent, 909);
        }
    }

    public void T() {
        if (!yr2.a(this, "android.permission.RECORD_AUDIO")) {
            yr2.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 3);
            return;
        }
        Intent intent = new Intent("android.provider.MediaStore.RECORD_SOUND");
        if (intent.resolveActivity(getPackageManager()) != null) {
            this.f13038a.V0 = jv2.o();
            startActivityForResult(intent, 909);
        }
    }

    protected void U() {
        String strD;
        Uri uriV;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            if (md3.a()) {
                uriV = q62.c(getApplicationContext(), this.f13038a.e);
                if (uriV == null) {
                    zx3.b(getContext(), "open is camera error，the uri is empty ");
                    if (this.f13038a.f13111b) {
                        x();
                        return;
                    }
                    return;
                }
                this.f13038a.U0 = uriV.toString();
            } else {
                PictureSelectionConfig pictureSelectionConfig = this.f13038a;
                int i = pictureSelectionConfig.f13110a;
                if (i == 0) {
                    i = 2;
                }
                if (TextUtils.isEmpty(pictureSelectionConfig.D0)) {
                    strD = "";
                } else {
                    boolean zM = jv2.m(this.f13038a.D0);
                    PictureSelectionConfig pictureSelectionConfig2 = this.f13038a;
                    pictureSelectionConfig2.D0 = zM ? jq3.e(pictureSelectionConfig2.D0, ".mp4") : pictureSelectionConfig2.D0;
                    PictureSelectionConfig pictureSelectionConfig3 = this.f13038a;
                    boolean z = pictureSelectionConfig3.f13111b;
                    strD = pictureSelectionConfig3.D0;
                    if (!z) {
                        strD = jq3.d(strD);
                    }
                }
                Context applicationContext = getApplicationContext();
                PictureSelectionConfig pictureSelectionConfig4 = this.f13038a;
                File fileF = cv2.f(applicationContext, i, strD, pictureSelectionConfig4.e, pictureSelectionConfig4.S0);
                this.f13038a.U0 = fileF.getAbsolutePath();
                uriV = cv2.v(this, fileF);
            }
            this.f13038a.V0 = jv2.s();
            intent.putExtra("output", uriV);
            if (this.f13038a.l) {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            }
            intent.putExtra("android.intent.extra.quickCapture", this.f13038a.f1);
            intent.putExtra("android.intent.extra.durationLimit", this.f13038a.x);
            intent.putExtra("android.intent.extra.videoQuality", this.f13038a.t);
            startActivityForResult(intent, 909);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig == null) {
            super.attachBaseContext(context);
        } else {
            super.attachBaseContext(nu2.a(context, pictureSelectionConfig.H));
        }
    }

    protected Context getContext() {
        return this;
    }

    public void immersive() {
        lk1.a(this, this.e, this.d, this.f13039b);
    }

    @Override // android.app.Activity
    public boolean isImmersive() {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f13038a = PictureSelectionConfig.c();
        hv2.d(getContext(), this.f13038a.H);
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (!pictureSelectionConfig.f13111b) {
            int i = pictureSelectionConfig.n;
            if (i == 0) {
                i = R.style.picture_default_style;
            }
            setTheme(i);
        }
        super.onCreate(bundle);
        J();
        K();
        if (G()) {
            O();
        }
        this.h = new Handler(Looper.getMainLooper());
        D();
        if (isImmersive()) {
            immersive();
        }
        int iA = A();
        if (iA != 0) {
            setContentView(iA);
        }
        F();
        E();
        this.l = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        iv2 iv2Var = this.f;
        if (iv2Var != null) {
            iv2Var.dismiss();
            this.f = null;
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 3) {
            if (iArr[0] != 0) {
                zx3.b(getContext(), getString(R.string.picture_audio));
                return;
            }
            Intent intent = new Intent("android.provider.MediaStore.RECORD_SOUND");
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivityForResult(intent, 909);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.l = true;
        bundle.putParcelable("PictureSelectorConfig", this.f13038a);
    }

    protected void t(List<LocalMedia> list) {
        P();
        u(list);
    }

    protected void v(List<LocalMediaFolder> list) {
        if (list.size() == 0) {
            LocalMediaFolder localMediaFolder = new LocalMediaFolder();
            localMediaFolder.x(getString(this.f13038a.f13110a == jv2.o() ? R.string.picture_all_audio : R.string.picture_camera_roll));
            localMediaFolder.u("");
            localMediaFolder.p(true);
            localMediaFolder.o(-1L);
            localMediaFolder.q(true);
            list.add(localMediaFolder);
        }
    }

    protected void w() {
        if (isFinishing()) {
            return;
        }
        try {
            iv2 iv2Var = this.f;
            if (iv2Var == null || !iv2Var.isShowing()) {
                return;
            }
            this.f.dismiss();
        } catch (Exception e) {
            this.f = null;
            e.printStackTrace();
        }
    }

    protected void x() {
        finish();
        if (this.f13038a.f13111b) {
            overridePendingTransition(0, R.anim.picture_anim_fade_out);
            if ((getContext() instanceof PictureSelectorCameraEmptyActivity) || (getContext() instanceof PictureCustomCameraActivity)) {
                N();
                return;
            }
            return;
        }
        overridePendingTransition(0, PictureSelectionConfig.k1.f13126b);
        if (getContext() instanceof PictureSelectorActivity) {
            N();
            if (this.f13038a.X) {
                va4.a().e();
            }
        }
    }

    protected String y(Intent intent) {
        if (intent == null || this.f13038a.f13110a != jv2.o()) {
            return "";
        }
        try {
            Uri data = intent.getData();
            return data != null ? q62.e(getContext(), data) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    protected LocalMediaFolder z(String str, String str2, List<LocalMediaFolder> list) {
        if (!jv2.e(str)) {
            str2 = str;
        }
        File parentFile = new File(str2).getParentFile();
        for (LocalMediaFolder localMediaFolder : list) {
            if (parentFile != null && localMediaFolder.h().equals(parentFile.getName())) {
                return localMediaFolder;
            }
        }
        LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
        localMediaFolder2.x(parentFile != null ? parentFile.getName() : "");
        localMediaFolder2.u(str);
        list.add(localMediaFolder2);
        return localMediaFolder2;
    }
}
