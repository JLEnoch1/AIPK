package defpackage;

import com.netease.nimflutter.services.FLTSignallingService;
import com.netease.nimlib.sdk.Observer;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hu0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSignallingService f21993a;

    public /* synthetic */ hu0(FLTSignallingService fLTSignallingService) {
        this.f21993a = fLTSignallingService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSignallingService.offlineMessageObserver$lambda$4(this.f21993a, (ArrayList) obj);
    }
}
