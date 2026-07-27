package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatQuickCommentOperateType;
import com.netease.nimlib.sdk.qchat.model.QChatQuickComment;

/* JADX INFO: loaded from: classes4.dex */
public class v implements QChatQuickComment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f16602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f16603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16604c;
    private Long d;
    private Long e;
    private Integer f;
    private String g;
    private QChatQuickCommentOperateType h;

    public void a(QChatQuickCommentOperateType qChatQuickCommentOperateType) {
        this.h = qChatQuickCommentOperateType;
    }

    public void b(Long l) {
        this.f16603b = l;
    }

    public void c(Long l) {
        this.d = l;
    }

    public void d(Long l) {
        this.e = l;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickComment
    public Long getChannelId() {
        return this.f16603b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickComment
    public Long getMsgIdServer() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickComment
    public String getMsgSenderAccid() {
        return this.f16604c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickComment
    public Long getMsgTime() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickComment
    public String getOpeAccid() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickComment
    public QChatQuickCommentOperateType getOperateType() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickComment
    public Long getServerId() {
        return this.f16602a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickComment
    public Integer getType() {
        return this.f;
    }

    public void a(Long l) {
        this.f16602a = l;
    }

    public void b(String str) {
        this.g = str;
    }

    public void a(String str) {
        this.f16604c = str;
    }

    public void a(Integer num) {
        this.f = num;
    }
}
