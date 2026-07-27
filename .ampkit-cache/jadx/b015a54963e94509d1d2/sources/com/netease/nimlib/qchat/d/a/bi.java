package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGetServersByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class bi extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            com.netease.nimlib.qchat.d.c.bo boVar = (com.netease.nimlib.qchat.d.c.bo) aVar;
            a(aVar, new QChatGetServersByPageResult(boVar.b(), boVar.c(), boVar.a()));
        }
    }
}
