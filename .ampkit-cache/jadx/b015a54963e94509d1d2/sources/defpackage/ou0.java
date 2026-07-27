package defpackage;

import com.netease.nimflutter.services.FLTUserService;
import com.netease.nimlib.sdk.Observer;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ou0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTUserService f25042a;

    public /* synthetic */ ou0(FLTUserService fLTUserService) {
        this.f25042a = fLTUserService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTUserService.userInfoChangedObserver$lambda$1(this.f25042a, (List) obj);
    }
}
