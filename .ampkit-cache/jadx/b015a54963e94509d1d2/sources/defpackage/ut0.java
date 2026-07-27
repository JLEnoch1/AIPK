package defpackage;

import com.netease.nimflutter.services.FLTQChatObserverService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.qchat.event.QChatUnreadInfoChangedEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ut0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTQChatObserverService f26885a;

    public /* synthetic */ ut0(FLTQChatObserverService fLTQChatObserverService) {
        this.f26885a = fLTQChatObserverService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTQChatObserverService.onUnreadInfoChanged$lambda$16(this.f26885a, (QChatUnreadInfoChangedEvent) obj);
    }
}
