package com.netease.nimlib.chatroom.b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class s extends e {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.v2.chatroom.n.a aVar2 = (com.netease.nimlib.v2.chatroom.n.a) aVar;
        List<com.netease.nimlib.push.packet.b.c> listC = aVar2.c();
        ArrayList arrayList = new ArrayList(listC.size());
        Iterator<com.netease.nimlib.push.packet.b.c> it = listC.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.v2.chatroom.g.e eVarA = com.netease.nimlib.v2.chatroom.g.e.a(it.next());
            if (TextUtils.isEmpty(eVarA.getRoomId())) {
                eVarA.a(aVar.j().p());
            }
            arrayList.add(eVarA);
        }
        com.netease.nimlib.v2.chatroom.g.f fVar = new com.netease.nimlib.v2.chatroom.g.f();
        fVar.a(arrayList);
        fVar.a(aVar2.a());
        fVar.a(aVar2.b());
        a(aVar, fVar);
    }
}
