package com.luck.picture.lib;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.StyleRes;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.jv2;
import defpackage.qk0;
import defpackage.ri1;
import defpackage.xm2;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PictureSelectionConfig f13065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f13066b;

    public b(c cVar, int i) {
        this.f13066b = cVar;
        PictureSelectionConfig pictureSelectionConfigB = PictureSelectionConfig.b();
        this.f13065a = pictureSelectionConfigB;
        pictureSelectionConfigB.f13110a = i;
    }

    public b a(boolean z) {
        this.f13065a.e1 = z;
        return this;
    }

    public b b(boolean z) {
        this.f13065a.d1 = z;
        return this;
    }

    public void c(xm2 xm2Var) {
        Activity activity;
        Intent intent;
        if (qk0.a() || (activity = this.f13066b.getActivity()) == null || this.f13065a == null) {
            return;
        }
        PictureSelectionConfig.m1 = (xm2) new WeakReference(xm2Var).get();
        PictureSelectionConfig pictureSelectionConfig = this.f13065a;
        pictureSelectionConfig.c1 = true;
        if (pictureSelectionConfig.f13111b && pictureSelectionConfig.L) {
            intent = new Intent(activity, (Class<?>) PictureCustomCameraActivity.class);
        } else {
            PictureSelectionConfig pictureSelectionConfig2 = this.f13065a;
            intent = new Intent(activity, (Class<?>) (pictureSelectionConfig2.f13111b ? PictureSelectorCameraEmptyActivity.class : pictureSelectionConfig2.K ? PictureSelectorWeChatStyleActivity.class : PictureSelectorActivity.class));
        }
        Fragment fragmentC = this.f13066b.c();
        if (fragmentC != null) {
            fragmentC.startActivity(intent);
        } else {
            activity.startActivity(intent);
        }
        activity.overridePendingTransition(PictureSelectionConfig.k1.f13125a, R.anim.picture_anim_fade_in);
    }

    public b d(ri1 ri1Var) {
        if (PictureSelectionConfig.f13109l1 != ri1Var) {
            PictureSelectionConfig.f13109l1 = ri1Var;
        }
        return this;
    }

    public b e(int i) {
        this.f13065a.A = i;
        return this;
    }

    public b f(boolean z) {
        this.f13065a.N = z;
        return this;
    }

    public b g(boolean z) {
        this.f13065a.Z0 = z;
        return this;
    }

    public b h(boolean z) {
        this.f13065a.z0 = z;
        return this;
    }

    public b i(boolean z) {
        this.f13065a.x0 = z;
        return this;
    }

    public b j(int i) {
        this.f13065a.p = i;
        return this;
    }

    public b k(int i) {
        PictureSelectionConfig pictureSelectionConfig = this.f13065a;
        if (pictureSelectionConfig.f13110a == jv2.s()) {
            i = 0;
        }
        pictureSelectionConfig.r = i;
        return this;
    }

    public b l(int i) {
        this.f13065a.q = i;
        return this;
    }

    public b m(int i) {
        this.f13065a.z = i;
        return this;
    }

    public void n(int i, List<LocalMedia> list) {
        c cVar = this.f13066b;
        if (cVar == null) {
            throw new NullPointerException("This PictureSelector is Null");
        }
        cVar.b(i, list, PictureSelectionConfig.k1.f13127c);
    }

    public b o(int i) {
        this.f13065a.j = i;
        return this;
    }

    public b p(@StyleRes int i) {
        this.f13065a.n = i;
        return this;
    }
}
