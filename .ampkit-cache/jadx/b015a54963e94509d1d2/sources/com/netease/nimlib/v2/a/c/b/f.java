package com.netease.nimlib.v2.a.c.b;

import com.netease.nimlib.sdk.v2.auth.enums.V2NIMConnectStatus;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginStatus;
import com.netease.nimlib.v2.a.c.a.a;
import com.netease.nimlib.v2.a.c.a.c;
import com.netease.nimlib.v2.a.f;

/* JADX INFO: loaded from: classes4.dex */
public class f<T extends com.netease.nimlib.v2.a.f> extends a<T> {
    private final T d;

    public f(com.netease.nimlib.v2.a.c.b<T> bVar, T t) {
        super(bVar, V2NIMLoginStatus.V2NIM_LOGIN_STATUS_LOGINING, V2NIMConnectStatus.V2NIM_CONNECT_STATUS_WAITING);
        this.d = t;
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    protected a<T> a(a.b bVar) {
        return a(bVar, true, false);
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    protected a<T> a(c.f fVar) {
        this.f16875a.a(com.netease.nimlib.v2.a.c.b.h(), false, true);
        return new b(this.f16875a, this.d, false, true);
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    public void a(a<T> aVar, com.netease.nimlib.v2.a.c.a.a aVar2) {
        this.f16875a.a(aVar, aVar2, this);
    }
}
