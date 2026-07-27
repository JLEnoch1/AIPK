package defpackage;

import com.netease.nimflutter.services.FLTSignallingService;
import com.netease.nimlib.sdk.Observer;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ku0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSignallingService f23720a;

    public /* synthetic */ ku0(FLTSignallingService fLTSignallingService) {
        this.f23720a = fLTSignallingService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSignallingService.syncChannelListObserver$lambda$11(this.f23720a, (ArrayList) obj);
    }
}
