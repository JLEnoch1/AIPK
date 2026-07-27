package defpackage;

import com.netease.nimflutter.services.FLTUserService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.friend.model.MuteListChangedNotify;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ru0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTUserService f26010a;

    public /* synthetic */ ru0(FLTUserService fLTUserService) {
        this.f26010a = fLTUserService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTUserService.muteListChangedObserve$lambda$6(this.f26010a, (MuteListChangedNotify) obj);
    }
}
