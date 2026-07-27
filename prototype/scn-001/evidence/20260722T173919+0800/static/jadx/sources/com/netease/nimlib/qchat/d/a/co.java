package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.di;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateCategoryInfoOfChannelResult;

/* JADX INFO: loaded from: classes4.dex */
public class co extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateCategoryInfoOfChannelResult(((di) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
