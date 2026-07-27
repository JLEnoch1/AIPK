package defpackage;

import com.netease.nimflutter.services.FLTUserService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.friend.model.FriendChangedNotify;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTUserService f25321a;

    public /* synthetic */ pu0(FLTUserService fLTUserService) {
        this.f25321a = fLTUserService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTUserService.friendChangedObserver$lambda$4(this.f25321a, (FriendChangedNotify) obj);
    }
}
