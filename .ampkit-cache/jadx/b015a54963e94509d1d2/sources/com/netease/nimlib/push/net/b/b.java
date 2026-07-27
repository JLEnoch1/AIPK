package com.netease.nimlib.push.net.b;

import com.netease.nimlib.biz.d.a;
import com.netease.nimlib.net.b.b.c;
import com.netease.nimlib.net.b.b.d;
import com.netease.nimlib.push.net.e;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class b extends d<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f15983b;

    public b(e eVar) {
        super(Object.class);
        this.f15983b = eVar;
    }

    @Override // com.netease.nimlib.net.b.b.d
    protected ByteBuffer b(Object obj) throws Exception {
        if (obj instanceof com.netease.nimlib.biz.d.a) {
            com.netease.nimlib.biz.d.a aVar = (com.netease.nimlib.biz.d.a) obj;
            return this.f15983b.a(new a.C0542a(aVar.i(), aVar.a().b())).b();
        }
        if (obj instanceof com.netease.nimlib.ipc.a.d) {
            com.netease.nimlib.ipc.a.d dVar = (com.netease.nimlib.ipc.a.d) obj;
            return this.f15983b.a(new a.C0542a(dVar.b(), dVar.c())).b();
        }
        throw new c("unsupport request type: " + obj.getClass().getName());
    }
}
