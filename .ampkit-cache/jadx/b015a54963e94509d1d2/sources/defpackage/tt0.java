package defpackage;

import com.netease.nimflutter.services.FLTQChatObserverService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.qchat.event.QChatMessageDeleteEvent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tt0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTQChatObserverService f26579a;

    public /* synthetic */ tt0(FLTQChatObserverService fLTQChatObserverService) {
        this.f26579a = fLTQChatObserverService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTQChatObserverService.onMessageDelete$lambda$14(this.f26579a, (QChatMessageDeleteEvent) obj);
    }
}
