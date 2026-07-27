package defpackage;

import com.netease.nimflutter.services.FLTNOSService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.nos.model.NosTransferInfo;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rt0 implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTNOSService f26009a;

    public /* synthetic */ rt0(FLTNOSService fLTNOSService) {
        this.f26009a = fLTNOSService;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTNOSService.nosTransferStatus$lambda$3(this.f26009a, (NosTransferInfo) obj);
    }
}
