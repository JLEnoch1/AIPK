package defpackage;

import com.netease.nimflutter.services.FLTSystemMessageService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSystemMessageService f24025a;

    public /* synthetic */ lu0(FLTSystemMessageService fLTSystemMessageService) {
        this.f24025a = fLTSystemMessageService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSystemMessageService.observeReceiveSystemMsg$lambda$1(this.f24025a, (SystemMessage) obj);
    }
}
