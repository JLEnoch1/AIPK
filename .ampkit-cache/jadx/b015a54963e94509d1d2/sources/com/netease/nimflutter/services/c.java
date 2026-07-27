package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTChatroomService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.msg.model.AttachmentProgress;
import defpackage.g13;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTChatroomService f14169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14170b;

    public /* synthetic */ c(FLTChatroomService fLTChatroomService, g13 g13Var) {
        this.f14169a = fLTChatroomService;
        this.f14170b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTChatroomService.C07751.invokeSuspend$lambda$1(this.f14169a, this.f14170b, (AttachmentProgress) obj);
    }
}
