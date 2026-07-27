package defpackage;

import com.netease.nim.highavailable.NativeHighAvailableGetLbsResponseCallback;
import com.netease.nimlib.c.a;
import com.netease.nimlib.push.net.lbs.c;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kw4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f23743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NativeHighAvailableGetLbsResponseCallback f23744b;

    public /* synthetic */ kw4(c cVar, NativeHighAvailableGetLbsResponseCallback nativeHighAvailableGetLbsResponseCallback) {
        this.f23743a = cVar;
        this.f23744b = nativeHighAvailableGetLbsResponseCallback;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f23743a.a(this.f23744b, (Boolean) obj);
    }
}
