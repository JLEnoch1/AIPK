package com.luck.picture.lib;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.jv2;
import defpackage.qk0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Activity> f13067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<Fragment> f13068b;

    private c(Activity activity) {
        this(activity, null);
    }

    public static c a(Activity activity) {
        return new c(activity);
    }

    public static List<LocalMedia> d(Bundle bundle) {
        if (bundle != null) {
            return bundle.getParcelableArrayList("selectList");
        }
        return null;
    }

    public static Intent f(List<LocalMedia> list) {
        return new Intent().putParcelableArrayListExtra("extra_result_media", (ArrayList) list);
    }

    public static void g(Bundle bundle, List<LocalMedia> list) {
        bundle.putParcelableArrayList("selectList", (ArrayList) list);
    }

    public void b(int i, List<LocalMedia> list, int i2) {
        if (qk0.a()) {
            return;
        }
        if (getActivity() == null) {
            throw new NullPointerException("Starting the PictureSelector Activity cannot be empty ");
        }
        Intent intent = new Intent(getActivity(), (Class<?>) PictureExternalPreviewActivity.class);
        intent.putParcelableArrayListExtra("previewSelectList", (ArrayList) list);
        intent.putExtra("position", i);
        getActivity().startActivity(intent);
        Activity activity = getActivity();
        if (i2 == 0) {
            i2 = R.anim.picture_anim_enter;
        }
        activity.overridePendingTransition(i2, R.anim.picture_anim_fade_in);
    }

    @Nullable
    Fragment c() {
        WeakReference<Fragment> weakReference = this.f13068b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public b e(int i) {
        return new b(this, i);
    }

    @Nullable
    Activity getActivity() {
        return this.f13067a.get();
    }

    public b h(int i) {
        return new b(this, jv2.q()).p(i);
    }

    private c(Activity activity, Fragment fragment) {
        this.f13067a = new WeakReference<>(activity);
        this.f13068b = new WeakReference<>(fragment);
    }
}
