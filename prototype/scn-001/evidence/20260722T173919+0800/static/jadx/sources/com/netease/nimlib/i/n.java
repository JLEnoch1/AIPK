package com.netease.nimlib.i;

import android.text.TextUtils;
import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.RequestCallback;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;

/* JADX INFO: loaded from: classes4.dex */
public class n implements AbortableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected l f15201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RequestCallback f15202b;

    public n(l lVar) {
        this.f15201a = lVar;
    }

    public final void a(int i, Object obj) {
        this.f15201a.a(i);
        this.f15201a.a(obj);
    }

    @Override // com.netease.nimlib.sdk.AbortableFuture
    public boolean abort() {
        return this.f15201a.n();
    }

    @Override // com.netease.nimlib.sdk.InvocationFuture
    public final void setCallback(RequestCallback requestCallback) {
        this.f15202b = requestCallback;
    }

    public void a() {
        com.netease.nimlib.n.a.a().c(this.f15201a);
        int iL = this.f15201a.l();
        String strM = this.f15201a.m();
        Object objK = this.f15201a.k();
        l lVar = this.f15201a;
        if (!(lVar instanceof com.netease.nimlib.v2.g.k)) {
            RequestCallback requestCallback = this.f15202b;
            if (requestCallback == null) {
                return;
            }
            if (iL == 200) {
                requestCallback.onSuccess(objK);
                return;
            } else if (objK instanceof Throwable) {
                requestCallback.onException((Throwable) objK);
                return;
            } else {
                requestCallback.onFailed(iL);
                return;
            }
        }
        if (iL == 200) {
            V2NIMSuccessCallback v2NIMSuccessCallbackS = ((com.netease.nimlib.v2.g.k) lVar).s();
            if (v2NIMSuccessCallbackS != null) {
                v2NIMSuccessCallbackS.onSuccess(objK);
                return;
            }
            return;
        }
        V2NIMFailureCallback v2NIMFailureCallbackT = ((com.netease.nimlib.v2.g.k) lVar).t();
        if (v2NIMFailureCallbackT != null) {
            if (TextUtils.isEmpty(this.f15201a.m())) {
                v2NIMFailureCallbackT.onFailure(new com.netease.nimlib.v2.f.a(iL));
            } else {
                v2NIMFailureCallbackT.onFailure(new com.netease.nimlib.v2.f.a(iL, strM));
            }
        }
    }
}
