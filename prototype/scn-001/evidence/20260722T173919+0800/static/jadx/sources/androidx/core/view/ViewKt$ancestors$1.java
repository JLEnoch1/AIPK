package androidx.core.view;

import android.view.ViewParent;
import defpackage.e31;
import defpackage.pn1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class ViewKt$ancestors$1 extends FunctionReferenceImpl implements e31<ViewParent, ViewParent> {
    public static final ViewKt$ancestors$1 INSTANCE = new ViewKt$ancestors$1();

    ViewKt$ancestors$1() {
        super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
    }

    @Override // defpackage.e31
    public final ViewParent invoke(ViewParent viewParent) {
        pn1.f(viewParent, "p0");
        return viewParent.getParent();
    }
}
