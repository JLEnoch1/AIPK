package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.dp;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelCategoryRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class cr extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            a(aVar, new QChatUpdateChannelCategoryRoleResult(((dp) aVar).a()));
        } else {
            a(aVar, null);
        }
    }
}
