package com.netease.nimlib.biz.c.e;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.e.g.b;
import com.netease.nimlib.i.c;
import com.netease.nimlib.sdk.passthrough.model.PassthroughNotifyData;
import com.netease.nimlib.sdk.passthrough.model.PassthroughProxyData;

/* JADX INFO: loaded from: classes4.dex */
public class a extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof com.netease.nimlib.biz.e.g.a) {
            a(aVar, aVar.n() ? PassthroughProxyData.fromProperty(((com.netease.nimlib.biz.e.g.a) aVar).a()) : null);
        } else if (aVar instanceof b) {
            c.a(PassthroughNotifyData.fromProperty(((b) aVar).a()));
        }
    }
}
