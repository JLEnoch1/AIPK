package defpackage;

import com.netease.nimflutter.services.FLTSystemMessageService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.msg.model.CustomNotification;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSystemMessageService f24646a;

    public /* synthetic */ nu0(FLTSystemMessageService fLTSystemMessageService) {
        this.f24646a = fLTSystemMessageService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSystemMessageService.observeCustomNotification$lambda$5(this.f24646a, (CustomNotification) obj);
    }
}
