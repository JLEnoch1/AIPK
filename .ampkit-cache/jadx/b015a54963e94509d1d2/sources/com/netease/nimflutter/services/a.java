package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTAuthService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.StatusCode;
import defpackage.g13;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTAuthService f14165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14166b;

    public /* synthetic */ a(FLTAuthService fLTAuthService, g13 g13Var) {
        this.f14165a = fLTAuthService;
        this.f14166b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTAuthService.C07671.invokeSuspend$lambda$1(this.f14165a, this.f14166b, (StatusCode) obj);
    }
}
