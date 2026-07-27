package com.netease.nimlib.biz.d.l;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14545b;

    public a(List<Pair<String, Long>> list) {
        if (list == null) {
            return;
        }
        this.f14545b = new ArrayList(list.size());
        for (Pair<String, Long> pair : list) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            cVar.a(0, (String) pair.first);
            cVar.a(1, ((Long) pair.second).longValue());
            this.f14545b.add(cVar);
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        List<com.netease.nimlib.push.packet.b.c> list = this.f14545b;
        if (list != null) {
            bVar.b(list.size());
            Iterator<com.netease.nimlib.push.packet.b.c> it = this.f14545b.iterator();
            while (it.hasNext()) {
                bVar.a(it.next());
            }
        }
        com.netease.nimlib.log.b.J("************AckTeamMsgRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "messages", this.f14545b);
        com.netease.nimlib.log.b.J("************ AckTeamMsgRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 28;
    }
}
