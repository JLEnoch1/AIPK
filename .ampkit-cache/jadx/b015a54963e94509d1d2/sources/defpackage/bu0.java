package defpackage;

import com.netease.nimflutter.services.FLTQChatObserverService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.qchat.event.QChatMultiSpotLoginEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTQChatObserverService f2264a;

    public /* synthetic */ bu0(FLTQChatObserverService fLTQChatObserverService) {
        this.f2264a = fLTQChatObserverService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTQChatObserverService.multiSpotLogin$lambda$3(this.f2264a, (QChatMultiSpotLoginEvent) obj);
    }
}
