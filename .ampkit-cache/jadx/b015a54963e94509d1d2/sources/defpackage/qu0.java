package defpackage;

import com.netease.nimflutter.services.FLTUserService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.friend.model.BlackListChangedNotify;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTUserService f25710a;

    public /* synthetic */ qu0(FLTUserService fLTUserService) {
        this.f25710a = fLTUserService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTUserService.blackListChangedObserve$lambda$5(this.f25710a, (BlackListChangedNotify) obj);
    }
}
