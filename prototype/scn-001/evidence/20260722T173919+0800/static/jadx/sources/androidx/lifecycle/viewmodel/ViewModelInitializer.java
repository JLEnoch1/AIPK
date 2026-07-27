package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import defpackage.e31;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModelInitializer<T extends ViewModel> {
    private final Class<T> clazz;
    private final e31<CreationExtras, T> initializer;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelInitializer(Class<T> cls, e31<? super CreationExtras, ? extends T> e31Var) {
        pn1.f(cls, "clazz");
        pn1.f(e31Var, "initializer");
        this.clazz = cls;
        this.initializer = e31Var;
    }

    public final Class<T> getClazz$lifecycle_viewmodel_release() {
        return this.clazz;
    }

    public final e31<CreationExtras, T> getInitializer$lifecycle_viewmodel_release() {
        return this.initializer;
    }
}
