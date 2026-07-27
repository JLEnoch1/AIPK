package defpackage;

import com.netease.nimflutter.services.FLTQChatObserverService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.qchat.model.QChatTypingEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class au0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTQChatObserverService f1911a;

    public /* synthetic */ au0(FLTQChatObserverService fLTQChatObserverService) {
        this.f1911a = fLTQChatObserverService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTQChatObserverService.onReceiveTypingEvent$lambda$31(this.f1911a, (QChatTypingEvent) obj);
    }
}
