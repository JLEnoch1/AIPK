package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMMessagePin;
import com.netease.nimlib.sdk.v2.message.V2NIMMessagePinNotification;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessagePinState;
import com.netease.nimlib.session.o;

/* JADX INFO: loaded from: classes4.dex */
public class f implements V2NIMMessagePinNotification {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMMessagePinState f17322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V2NIMMessagePin f17323b;

    public f(V2NIMMessagePinState v2NIMMessagePinState, V2NIMMessagePin v2NIMMessagePin) {
        this.f17322a = v2NIMMessagePinState;
        this.f17323b = v2NIMMessagePin;
    }

    public static f a(o oVar, V2NIMMessagePinState v2NIMMessagePinState) {
        return new f(v2NIMMessagePinState, new e(i.a(oVar.getKey()), oVar.getPinOption().getAccount(), oVar.getPinOption().getExt(), oVar.getPinOption().getCreateTime(), oVar.getPinOption().getUpdateTime()));
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessagePinNotification
    public V2NIMMessagePin getPin() {
        return this.f17323b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessagePinNotification
    public V2NIMMessagePinState getPinState() {
        return this.f17322a;
    }

    public String toString() {
        return "V2NIMMessagePinNotificationImpl{pinState=" + this.f17322a + ", pin=" + this.f17323b + '}';
    }
}
