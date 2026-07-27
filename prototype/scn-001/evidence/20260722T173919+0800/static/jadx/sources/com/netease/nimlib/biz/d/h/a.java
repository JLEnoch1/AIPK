package com.netease.nimlib.biz.d.h;

import android.text.TextUtils;
import com.netease.nimlib.o.f;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14473b;

    public a(List<String> list, final long j) {
        this.f14473b = com.netease.nimlib.o.f.c(list, new f.b() { // from class: tl4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return this.f26530a.a(j, (String) obj);
            }
        });
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.c(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 32;
    }

    public List<com.netease.nimlib.push.packet.b.c> d() {
        return this.f14473b;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        List<com.netease.nimlib.push.packet.b.c> list = this.f14473b;
        if (list != null && !list.isEmpty()) {
            bVar.b(this.f14473b.size());
            Iterator<com.netease.nimlib.push.packet.b.c> it = this.f14473b.iterator();
            while (it.hasNext()) {
                bVar.a(it.next());
            }
            com.netease.nimlib.log.b.J("************ AckSuperTeamBatchRequest begin ****************");
            com.netease.nimlib.log.b.a(b(), c(), "ackReqList", this.f14473b);
            com.netease.nimlib.log.b.J("************ AckSuperTeamBatchRequest end ****************");
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.netease.nimlib.push.packet.b.c a(String str, long j) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (TextUtils.isEmpty(str)) {
            return cVar;
        }
        if (j < 0) {
            j = 0;
        }
        cVar.a(1, 2);
        cVar.a(2, str);
        cVar.a(3, j);
        return cVar;
    }
}
