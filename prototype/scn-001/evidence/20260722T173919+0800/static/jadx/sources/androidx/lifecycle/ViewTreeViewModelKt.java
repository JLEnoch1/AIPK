package androidx.lifecycle;

import android.view.View;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeViewModelKt {
    public static final /* synthetic */ ViewModelStoreOwner findViewTreeViewModelStoreOwner(View view) {
        pn1.f(view, "view");
        return ViewTreeViewModelStoreOwner.get(view);
    }
}
