package defpackage;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.internal.i;

/* JADX INFO: loaded from: classes3.dex */
final class ep5 extends hm5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ns3 f20546a;

    ep5(i iVar, ns3 ns3Var) {
        this.f20546a = ns3Var;
    }

    @Override // defpackage.hm5, defpackage.do5
    public final void p0(Status status, @Nullable ModuleAvailabilityResponse moduleAvailabilityResponse) {
        us3.d(status, moduleAvailabilityResponse, this.f20546a);
    }
}
