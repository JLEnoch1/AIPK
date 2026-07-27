package defpackage;

import com.netease.nimflutter.services.FLTQChatObserverService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.qchat.event.QChatMessageRevokeEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTQChatObserverService f21362a;

    public /* synthetic */ fu0(FLTQChatObserverService fLTQChatObserverService) {
        this.f21362a = fLTQChatObserverService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTQChatObserverService.onMessageRevoke$lambda$12(this.f21362a, (QChatMessageRevokeEvent) obj);
    }
}
