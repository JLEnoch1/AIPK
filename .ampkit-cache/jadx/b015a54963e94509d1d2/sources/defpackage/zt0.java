package defpackage;

import com.netease.nimflutter.services.FLTQChatObserverService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.qchat.event.QChatServerUnreadInfoChangedEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zt0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTQChatObserverService f28774a;

    public /* synthetic */ zt0(FLTQChatObserverService fLTQChatObserverService) {
        this.f28774a = fLTQChatObserverService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTQChatObserverService.serverUnreadInfoChanged$lambda$29(this.f28774a, (QChatServerUnreadInfoChangedEvent) obj);
    }
}
