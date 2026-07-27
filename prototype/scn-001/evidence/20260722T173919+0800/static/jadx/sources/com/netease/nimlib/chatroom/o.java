package com.netease.nimlib.chatroom;

import com.netease.nimlib.biz.e.a;

/* JADX INFO: loaded from: classes4.dex */
public class o extends com.netease.nimlib.biz.g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f15011a;

    public o(String str, com.netease.nimlib.biz.d.a aVar) {
        this(str, aVar, com.netease.nimlib.biz.g.a.f14839a);
    }

    @Override // com.netease.nimlib.biz.g.d
    protected boolean a() {
        this.h.i().b();
        d.e().a(this, this.f15011a);
        return true;
    }

    public String h() {
        return this.f15011a;
    }

    public o(String str, com.netease.nimlib.biz.d.a aVar, com.netease.nimlib.biz.g.a aVar2) {
        super(aVar, aVar2);
        this.f15011a = str;
    }

    @Override // com.netease.nimlib.biz.g.d
    public final void a(int i) {
        d.e().a(a.C0543a.a(b().i(), i));
    }
}
