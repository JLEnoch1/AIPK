package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTChatroomService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomStatusChangeData;
import defpackage.g13;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTChatroomService f14175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14176b;

    public /* synthetic */ f(FLTChatroomService fLTChatroomService, g13 g13Var) {
        this.f14175a = fLTChatroomService;
        this.f14176b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTChatroomService.C07811.invokeSuspend$lambda$1(this.f14175a, this.f14176b, (ChatRoomStatusChangeData) obj);
    }
}
