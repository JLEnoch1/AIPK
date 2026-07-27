package defpackage;

import com.netease.nimflutter.services.FLTQChatObserverService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.qchat.event.QChatSystemNotificationUpdateEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yt0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTQChatObserverService f28505a;

    public /* synthetic */ yt0(FLTQChatObserverService fLTQChatObserverService) {
        this.f28505a = fLTQChatObserverService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTQChatObserverService.onSystemNotificationUpdate$lambda$27(this.f28505a, (QChatSystemNotificationUpdateEvent) obj);
    }
}
