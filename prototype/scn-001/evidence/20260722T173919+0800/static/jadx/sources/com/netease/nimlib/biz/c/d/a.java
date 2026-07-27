package com.netease.nimlib.biz.c.d;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.e.f.e;
import com.netease.nimlib.sdk.msg.model.RoamMsgHasMoreOption;
import com.netease.nimlib.session.MsgDBHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof e) {
            a((e) aVar);
        }
    }

    private void a(e eVar) {
        List<com.netease.nimlib.push.packet.b.c> listA = eVar.a();
        ArrayList arrayList = new ArrayList(listA.size());
        Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.push.packet.b.c next = it.next();
            try {
                arrayList.add(new RoamMsgHasMoreOption(next));
            } catch (Exception e) {
                e.printStackTrace();
                StringBuilder sb = new StringBuilder();
                sb.append("createRoamMsgHasMoreOption err, msg=");
                sb.append(next == null ? "null" : next.toString());
                com.netease.nimlib.log.c.b.a.d("SyncRoamMsgHasMoreResponseHandler", sb.toString());
            }
        }
        MsgDBHelper.saveRoamMsgHasMore(arrayList);
        com.netease.nimlib.i.c.i(arrayList);
    }
}
