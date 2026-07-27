package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTChatroomService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage;
import defpackage.g13;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTChatroomService f14171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14172b;

    public /* synthetic */ d(FLTChatroomService fLTChatroomService, g13 g13Var) {
        this.f14171a = fLTChatroomService;
        this.f14172b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTChatroomService.C07771.invokeSuspend$lambda$1(this.f14171a, this.f14172b, (ChatRoomMessage) obj);
    }
}
