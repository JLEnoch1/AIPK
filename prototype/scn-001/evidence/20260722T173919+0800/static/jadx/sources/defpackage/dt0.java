package defpackage;

import com.netease.nimflutter.services.FLTEventSubscribeService;
import com.netease.nimlib.sdk.Observer;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dt0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTEventSubscribeService f20269a;

    public /* synthetic */ dt0(FLTEventSubscribeService fLTEventSubscribeService) {
        this.f20269a = fLTEventSubscribeService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTEventSubscribeService.onEventObserver$lambda$2(this.f20269a, (List) obj);
    }
}
