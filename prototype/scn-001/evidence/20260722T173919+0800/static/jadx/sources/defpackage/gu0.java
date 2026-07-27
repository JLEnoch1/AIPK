package defpackage;

import com.netease.nimflutter.services.FLTSignallingService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSignallingService f21653a;

    public /* synthetic */ gu0(FLTSignallingService fLTSignallingService) {
        this.f21653a = fLTSignallingService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSignallingService.onlineMessageObserver$lambda$1(this.f21653a, (ChannelCommonEvent) obj);
    }
}
