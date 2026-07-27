package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTChatroomService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomKickOutEvent;
import defpackage.g13;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTChatroomService f14173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14174b;

    public /* synthetic */ e(FLTChatroomService fLTChatroomService, g13 g13Var) {
        this.f14173a = fLTChatroomService;
        this.f14174b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTChatroomService.C07791.invokeSuspend$lambda$1(this.f14173a, this.f14174b, (ChatRoomKickOutEvent) obj);
    }
}
