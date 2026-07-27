package androidx.core.view;

import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(16)
final class Api16Impl {
    public static final Api16Impl INSTANCE = new Api16Impl();

    private Api16Impl() {
    }

    @DoNotInline
    public static final void postOnAnimationDelayed(View view, Runnable runnable, long j) {
        pn1.f(view, "view");
        pn1.f(runnable, com.umeng.ccg.a.z);
        view.postOnAnimationDelayed(runnable, j);
    }
}
