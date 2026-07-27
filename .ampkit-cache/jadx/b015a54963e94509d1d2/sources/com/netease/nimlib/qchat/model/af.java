package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatDimension;
import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;
import com.netease.nimlib.sdk.qchat.model.QChatUserPushConfig;

/* JADX INFO: loaded from: classes4.dex */
public class af implements QChatUserPushConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16548c;
    private Long d;
    private QChatDimension e;
    private QChatPushMsgType f;
    private long g;
    private long h;

    public static af a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        af afVar = new af();
        afVar.f16546a = cVar.c(1);
        afVar.f16547b = cVar.e(3);
        afVar.f16548c = cVar.e(4);
        if (cVar.g(9)) {
            afVar.d = Long.valueOf(cVar.e(9));
        }
        afVar.e = QChatDimension.typeOfValue(cVar.d(5));
        afVar.f = QChatPushMsgType.typeOfValue(cVar.d(6));
        afVar.g = cVar.e(7);
        afVar.h = cVar.e(8);
        return afVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUserPushConfig
    public String getAccid() {
        return this.f16546a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUserPushConfig
    public Long getChannelCategoryId() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUserPushConfig
    public long getChannelId() {
        return this.f16548c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUserPushConfig
    public long getCreateTime() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUserPushConfig
    public QChatDimension getDimension() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUserPushConfig
    public QChatPushMsgType getPushMsgType() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUserPushConfig
    public long getServerId() {
        return this.f16547b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUserPushConfig
    public long getUpdateTime() {
        return this.h;
    }
}
