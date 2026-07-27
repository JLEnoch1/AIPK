package com.netease.nimlib.avsignalling.a;

import com.netease.nimlib.avsignalling.plugin.SignallingInteract;
import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.sdk.avsignalling.event.SyncChannelListEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class f extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            ArrayList<SyncChannelListEvent> arrayListA = ((com.netease.nimlib.avsignalling.f.f) aVar).a();
            if (com.netease.nimlib.o.b.a((Collection) arrayListA)) {
                return;
            }
            a(arrayListA);
            SignallingInteract.a(arrayListA);
            com.netease.nimlib.avsignalling.c.a.a().a(arrayListA);
            com.netease.nimlib.avsignalling.g.a.b(arrayListA);
        }
    }

    private void a(ArrayList<SyncChannelListEvent> arrayList) {
        StringBuilder sb = new StringBuilder("sync channels :[  ");
        Iterator<SyncChannelListEvent> it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getChannelFullInfo().getChannelId());
            sb.append("  ");
        }
        sb.append("]");
        com.netease.nimlib.log.c.b.a.d("SyncChannelsHandler", sb.toString());
    }
}
