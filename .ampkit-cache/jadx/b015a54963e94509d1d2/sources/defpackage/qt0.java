package defpackage;

import com.netease.nimflutter.services.FLTNOSService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.nos.model.NosTransferProgress;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qt0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTNOSService f25701a;

    public /* synthetic */ qt0(FLTNOSService fLTNOSService) {
        this.f25701a = fLTNOSService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTNOSService.nosTransferProgress$lambda$1(this.f25701a, (NosTransferProgress) obj);
    }
}
