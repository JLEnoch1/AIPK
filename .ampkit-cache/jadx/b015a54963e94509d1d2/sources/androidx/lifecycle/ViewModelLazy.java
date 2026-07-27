package androidx.lifecycle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import defpackage.c31;
import defpackage.ce0;
import defpackage.ks1;
import defpackage.pn1;
import defpackage.ut1;
import defpackage.zr1;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModelLazy<VM extends ViewModel> implements ut1<VM> {
    private VM cached;
    private final c31<CreationExtras> extrasProducer;
    private final c31<ViewModelProvider.Factory> factoryProducer;
    private final c31<ViewModelStore> storeProducer;
    private final ks1<VM> viewModelClass;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelLazy(ks1<VM> ks1Var, c31<? extends ViewModelStore> c31Var, c31<? extends ViewModelProvider.Factory> c31Var2) {
        this(ks1Var, c31Var, c31Var2, null, 8, null);
        pn1.f(ks1Var, "viewModelClass");
        pn1.f(c31Var, "storeProducer");
        pn1.f(c31Var2, "factoryProducer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelLazy(ks1<VM> ks1Var, c31<? extends ViewModelStore> c31Var, c31<? extends ViewModelProvider.Factory> c31Var2, c31<? extends CreationExtras> c31Var3) {
        pn1.f(ks1Var, "viewModelClass");
        pn1.f(c31Var, "storeProducer");
        pn1.f(c31Var2, "factoryProducer");
        pn1.f(c31Var3, "extrasProducer");
        this.viewModelClass = ks1Var;
        this.storeProducer = c31Var;
        this.factoryProducer = c31Var2;
        this.extrasProducer = c31Var3;
    }

    public boolean isInitialized() {
        return this.cached != null;
    }

    @Override // defpackage.ut1
    public VM getValue() {
        VM vm = this.cached;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) new ViewModelProvider(this.storeProducer.invoke(), this.factoryProducer.invoke(), this.extrasProducer.invoke()).get(zr1.a(this.viewModelClass));
        this.cached = vm2;
        return vm2;
    }

    public /* synthetic */ ViewModelLazy(ks1 ks1Var, c31 c31Var, c31 c31Var2, c31 c31Var3, int i, ce0 ce0Var) {
        this(ks1Var, c31Var, c31Var2, (i & 8) != 0 ? new c31<CreationExtras.Empty>() { // from class: androidx.lifecycle.ViewModelLazy.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final CreationExtras.Empty invoke() {
                return CreationExtras.Empty.INSTANCE;
            }
        } : c31Var3);
    }
}
