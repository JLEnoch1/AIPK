package defpackage;

import com.netease.nimflutter.services.FLTQChatObserverService;
import com.netease.nimlib.sdk.Observer;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class du0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTQChatObserverService f20276a;

    public /* synthetic */ du0(FLTQChatObserverService fLTQChatObserverService) {
        this.f20276a = fLTQChatObserverService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTQChatObserverService.onReceiveMessage$lambda$8(this.f20276a, (List) obj);
    }
}
