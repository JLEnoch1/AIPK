package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.sdk.v2.V2NIMErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public class t extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.v2.l.c.t tVar = (com.netease.nimlib.v2.l.c.t) aVar;
        if (tVar.n() && (tVar.a() == null || tVar.a().isEmpty())) {
            aVar.j().a(V2NIMErrorCode.V2NIM_ERROR_CODE_REQUEST_FAILED.getCode());
        }
        a(aVar, null);
    }
}
