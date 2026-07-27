package com.netease.nimlib.biz.d.c;

import com.netease.nimlib.g.a.a;
import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<c> f14445b;

    public a(long j, Object obj, List<com.netease.nimlib.g.a.a> list) {
        super(j, obj);
        this.f14445b = f.c(list, new f.b() { // from class: sl4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj2) {
                return ((a) obj2).a();
            }
        });
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        if (f.c((Collection) this.f14445b)) {
            return bVar;
        }
        bVar.b(this.f14445b.size());
        Iterator<c> it = this.f14445b.iterator();
        while (it.hasNext()) {
            bVar.a(it.next());
        }
        com.netease.nimlib.log.b.J("************ AckSessionBatchRoutePassThroughRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "sessionAckTagList", this.f14445b);
        com.netease.nimlib.log.b.J("************ AckSessionBatchRoutePassThroughRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 29;
    }
}
