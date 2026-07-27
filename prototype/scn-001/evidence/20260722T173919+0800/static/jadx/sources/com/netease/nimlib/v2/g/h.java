package com.netease.nimlib.v2.g;

import android.text.TextUtils;
import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.RequestCallback;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;

/* JADX INFO: loaded from: classes4.dex */
public class h<T> implements AbortableFuture<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.netease.nimlib.i.a f17246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RequestCallback<T> f17247b;

    public h(com.netease.nimlib.i.a aVar) {
        this.f17246a = aVar;
    }

    public final void a(int i, Object obj) {
        this.f17246a.a(i);
        this.f17246a.a(obj);
    }

    @Override // com.netease.nimlib.sdk.AbortableFuture
    public boolean abort() {
        com.netease.nimlib.i.a aVar = this.f17246a;
        if (aVar == null) {
            return false;
        }
        return aVar.n();
    }

    @Override // com.netease.nimlib.sdk.InvocationFuture
    public final void setCallback(RequestCallback<T> requestCallback) {
        this.f17247b = requestCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void a() {
        com.netease.nimlib.n.a.a().c(this.f17246a);
        int iL = this.f17246a.l();
        String strM = this.f17246a.m();
        Object objK = this.f17246a.k();
        com.netease.nimlib.i.a aVar = this.f17246a;
        if (!(aVar instanceof j)) {
            RequestCallback<T> requestCallback = this.f17247b;
            if (requestCallback == 0) {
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
            V2NIMSuccessCallback v2NIMSuccessCallbackQ = ((j) aVar).q();
            if (v2NIMSuccessCallbackQ != 0) {
                v2NIMSuccessCallbackQ.onSuccess(objK);
                return;
            }
            return;
        }
        V2NIMFailureCallback v2NIMFailureCallbackR = ((j) aVar).r();
        if (v2NIMFailureCallbackR != null) {
            if (TextUtils.isEmpty(this.f17246a.m())) {
                v2NIMFailureCallbackR.onFailure(new com.netease.nimlib.v2.f.a(iL));
            } else {
                v2NIMFailureCallbackR.onFailure(new com.netease.nimlib.v2.f.a(iL, strM));
            }
        }
    }
}
