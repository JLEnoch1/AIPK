package defpackage;

import com.netease.nimflutter.services.FLTSystemMessageService;
import com.netease.nimlib.sdk.Observer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSystemMessageService f24401a;

    public /* synthetic */ mu0(FLTSystemMessageService fLTSystemMessageService) {
        this.f24401a = fLTSystemMessageService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSystemMessageService.observeUnreadCountChange$lambda$3(this.f24401a, ((Integer) obj).intValue());
    }
}
