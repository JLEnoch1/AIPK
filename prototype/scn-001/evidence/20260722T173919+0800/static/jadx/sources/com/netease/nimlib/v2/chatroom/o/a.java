package com.netease.nimlib.v2.chatroom.o;

import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.v2.g.i;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.netease.nimlib.v2.chatroom.a f17063a;

    public com.netease.nimlib.v2.chatroom.a a() {
        return this.f17063a;
    }

    abstract String b();

    protected int c() {
        return this.f17063a.a();
    }

    public void a(com.netease.nimlib.v2.chatroom.a aVar) {
        this.f17063a = aVar;
    }

    @Override // com.netease.nimlib.v2.g.i
    protected boolean a(String str) {
        if (!a(b(), str)) {
            com.netease.nimlib.log.c.b.a.f(b(), str + " checkV2ModeValid failed");
            return false;
        }
        com.netease.nimlib.v2.chatroom.a aVar = this.f17063a;
        if (aVar == null) {
            com.netease.nimlib.log.c.b.a.f(b(), str + " chatroomCore is null");
            a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE);
            return false;
        }
        if (aVar.e()) {
            com.netease.nimlib.log.c.b.a.f(b(), str + " chatroomCore  checkStatusInvalid failed");
            a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE);
            return false;
        }
        if (this.f17063a.f()) {
            com.netease.nimlib.log.c.b.a.f(b(), str + " chatroomCore is exit");
            a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE);
            return false;
        }
        if (this.f17063a.d() != null) {
            return true;
        }
        a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE);
        return false;
    }

    protected void a(com.netease.nimlib.biz.d.a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.b(true);
        aVar.a(e());
        this.f17063a.b(aVar);
    }

    protected void a(com.netease.nimlib.v2.chatroom.q.b bVar) {
        com.netease.nimlib.biz.d.a aVarB = bVar.b();
        aVarB.b(true);
        aVarB.a(e());
        this.f17063a.a(bVar);
    }
}
