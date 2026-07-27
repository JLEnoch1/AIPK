package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTPassThroughService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.passthrough.model.PassthroughNotifyData;
import defpackage.g13;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTPassThroughService f14181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14182b;

    public /* synthetic */ k(FLTPassThroughService fLTPassThroughService, g13 g13Var) {
        this.f14181a = fLTPassThroughService;
        this.f14182b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTPassThroughService.C07901.invokeSuspend$lambda$1(this.f14181a, this.f14182b, (PassthroughNotifyData) obj);
    }
}
