package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.t43;

/* JADX INFO: loaded from: classes.dex */
public final class InitializerViewModelFactoryKt {
    public static final /* synthetic */ <VM extends ViewModel> void initializer(InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder, e31<? super CreationExtras, ? extends VM> e31Var) {
        pn1.f(initializerViewModelFactoryBuilder, "<this>");
        pn1.f(e31Var, "initializer");
        pn1.l(4, "VM");
        initializerViewModelFactoryBuilder.addInitializer(t43.b(ViewModel.class), e31Var);
    }

    public static final ViewModelProvider.Factory viewModelFactory(e31<? super InitializerViewModelFactoryBuilder, k34> e31Var) {
        pn1.f(e31Var, "builder");
        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
        e31Var.invoke(initializerViewModelFactoryBuilder);
        return initializerViewModelFactoryBuilder.build();
    }
}
