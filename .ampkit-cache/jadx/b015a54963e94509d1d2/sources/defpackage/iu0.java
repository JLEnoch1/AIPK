package defpackage;

import com.netease.nimflutter.services.FLTSignallingService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.avsignalling.event.MemberUpdateEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class iu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSignallingService f22864a;

    public /* synthetic */ iu0(FLTSignallingService fLTSignallingService) {
        this.f22864a = fLTSignallingService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSignallingService.memberUpdateObserver$lambda$6(this.f22864a, (MemberUpdateEvent) obj);
    }
}
