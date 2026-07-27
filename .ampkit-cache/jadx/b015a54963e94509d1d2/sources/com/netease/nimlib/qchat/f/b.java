package com.netease.nimlib.qchat.f;

import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.qchat.e;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16512a;

    public b(com.netease.nimlib.biz.d.a aVar) {
        this("Default_QChat_Id", aVar, com.netease.nimlib.biz.g.a.f14839a);
    }

    @Override // com.netease.nimlib.biz.g.d
    protected boolean a() {
        this.h.i().b();
        e.j().a(this);
        return true;
    }

    public String h() {
        return this.f16512a;
    }

    public b(String str, com.netease.nimlib.biz.d.a aVar) {
        this(str, aVar, com.netease.nimlib.biz.g.a.f14839a);
    }

    public b(String str, com.netease.nimlib.biz.d.a aVar, com.netease.nimlib.biz.g.a aVar2) {
        super(aVar, aVar2);
        this.f16512a = str;
    }

    @Override // com.netease.nimlib.biz.g.d
    public final void a(int i) {
        e.j().a(a.C0543a.a(b().i(), i));
    }
}
