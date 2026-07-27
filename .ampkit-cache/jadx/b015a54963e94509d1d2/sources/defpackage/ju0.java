package defpackage;

import com.netease.nimflutter.services.FLTSignallingService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.avsignalling.event.InviteAckEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ju0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSignallingService f23163a;

    public /* synthetic */ ju0(FLTSignallingService fLTSignallingService) {
        this.f23163a = fLTSignallingService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSignallingService.otherClientInviteAckObserver$lambda$8(this.f23163a, (InviteAckEvent) obj);
    }
}
