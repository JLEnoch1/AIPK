package com.netease.nimlib.superteam.a;

import com.netease.nimlib.o.f;
import com.netease.nimlib.superteam.c;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar == null || !aVar.n()) {
            a(aVar, null);
        } else if (aVar instanceof com.netease.nimlib.superteam.b.f) {
            a((com.netease.nimlib.superteam.b.f) aVar);
        }
    }

    private void a(com.netease.nimlib.superteam.b.f fVar) {
        a(fVar, com.netease.nimlib.o.f.b(fVar.a(), true, new f.b() { // from class: w45
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return c.a((com.netease.nimlib.push.packet.b.c) obj);
            }
        }));
    }
}
