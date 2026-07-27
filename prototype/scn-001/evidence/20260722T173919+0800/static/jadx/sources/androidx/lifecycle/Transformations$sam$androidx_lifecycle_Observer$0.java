package androidx.lifecycle;

import defpackage.Function2;
import defpackage.b41;
import defpackage.e31;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
final class Transformations$sam$androidx_lifecycle_Observer$0 implements Observer, b41 {
    private final /* synthetic */ e31 function;

    Transformations$sam$androidx_lifecycle_Observer$0(e31 e31Var) {
        pn1.f(e31Var, "function");
        this.function = e31Var;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof b41)) {
            return pn1.a(getFunctionDelegate(), ((b41) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.b41
    public final Function2<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
