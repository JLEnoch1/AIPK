package com.netease.nimlib.chatroom.b;

import com.netease.nimlib.chatroom.d.u;
import com.netease.nimlib.sdk.util.Entry;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class n extends e {
    private void g(com.netease.nimlib.biz.e.a aVar) {
        a(aVar, null);
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        }
        switch (aVar.q()) {
            case 20:
                g(aVar);
                break;
            case 21:
                a((u) aVar);
                break;
            case 22:
                a((com.netease.nimlib.chatroom.d.t) aVar);
                break;
            case 24:
                a((com.netease.nimlib.chatroom.d.j) aVar);
                break;
            case 26:
                a((com.netease.nimlib.chatroom.d.a) aVar);
                break;
        }
    }

    private void a(com.netease.nimlib.chatroom.d.a aVar) {
        a(aVar, aVar.a() == null ? null : new ArrayList(aVar.a()));
    }

    private void a(u uVar) {
        a(uVar, new Entry(uVar.a(), uVar.b()));
    }

    private void a(com.netease.nimlib.chatroom.d.t tVar) {
        a(tVar, tVar.a());
    }

    private void a(com.netease.nimlib.chatroom.d.j jVar) {
        a(jVar, null);
    }
}
