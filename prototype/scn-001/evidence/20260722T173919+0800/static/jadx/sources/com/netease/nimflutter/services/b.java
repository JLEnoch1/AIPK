package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTChatroomService;
import com.netease.nimlib.sdk.Observer;
import defpackage.g13;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTChatroomService f14167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14168b;

    public /* synthetic */ b(FLTChatroomService fLTChatroomService, g13 g13Var) {
        this.f14167a = fLTChatroomService;
        this.f14168b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTChatroomService.C07731.invokeSuspend$lambda$1(this.f14167a, this.f14168b, (List) obj);
    }
}
