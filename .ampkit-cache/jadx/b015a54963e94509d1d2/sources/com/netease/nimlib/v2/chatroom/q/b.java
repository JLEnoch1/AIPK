package com.netease.nimlib.v2.chatroom.q;

import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.biz.g.c;
import com.netease.nimlib.biz.g.d;

/* JADX INFO: loaded from: classes4.dex */
public class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.netease.nimlib.v2.chatroom.a f17084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f17085b;

    public b(com.netease.nimlib.v2.chatroom.a aVar, d dVar) {
        this(aVar, dVar.b(), com.netease.nimlib.biz.g.a.f14839a);
        this.f17085b = dVar;
    }

    @Override // com.netease.nimlib.biz.g.d
    protected boolean a() {
        this.h.i().b();
        this.f17084a.a(this);
        return true;
    }

    public b(com.netease.nimlib.v2.chatroom.a aVar, com.netease.nimlib.biz.d.a aVar2) {
        this(aVar, aVar2, com.netease.nimlib.biz.g.a.f14839a);
    }

    @Override // com.netease.nimlib.biz.g.d
    public final void a(int i) {
        this.f17084a.a(a.C0543a.a(b().i(), i));
    }

    public b(com.netease.nimlib.v2.chatroom.a aVar, com.netease.nimlib.biz.d.a aVar2, com.netease.nimlib.biz.g.a aVar3) {
        super(aVar2, aVar3);
        this.f17085b = null;
        this.f17084a = aVar;
    }

    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
    public void a(com.netease.nimlib.biz.e.a aVar) {
        d dVar = this.f17085b;
        if (dVar != null) {
            dVar.a(aVar);
        } else {
            super.a(aVar);
        }
    }
}
