package defpackage;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.common.moduleinstall.internal.i;

/* JADX INFO: loaded from: classes3.dex */
final class hp5 extends hm5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ns3 f21965a;

    hp5(i iVar, ns3 ns3Var) {
        this.f21965a = ns3Var;
    }

    @Override // defpackage.hm5, defpackage.do5
    public final void o0(Status status, @Nullable ModuleInstallResponse moduleInstallResponse) {
        us3.d(status, moduleInstallResponse, this.f21965a);
    }
}
