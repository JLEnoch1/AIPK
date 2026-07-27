package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes3.dex */
public interface vb2 extends d<a.d.c> {
    @NonNull
    Task1<ModuleAvailabilityResponse> b(@NonNull jo2... jo2VarArr);

    @NonNull
    @ResultIgnorabilityUnspecified
    Task1<ModuleInstallResponse> c(@NonNull wb2 wb2Var);
}
