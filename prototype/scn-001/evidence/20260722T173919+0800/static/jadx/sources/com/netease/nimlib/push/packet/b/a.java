package com.netease.nimlib.push.packet.b;

import com.netease.nimlib.push.packet.c.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Long, Long> f16150a = new HashMap();

    public Map<String, Long> a() {
        HashMap map = new HashMap(this.f16150a.size());
        Iterator<Long> itB = b();
        while (itB.hasNext()) {
            Long next = itB.next();
            map.put(String.valueOf(next), Long.valueOf(a(next)));
        }
        return map;
    }

    public Iterator<Long> b() {
        return this.f16150a.keySet().iterator();
    }

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(com.netease.nimlib.push.packet.c.b bVar) {
        bVar.b(this.f16150a.size());
        Iterator<Long> itB = b();
        while (itB.hasNext()) {
            Long next = itB.next();
            bVar.a(next.longValue());
            bVar.a(a(next));
        }
    }

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(f fVar) {
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            a(Long.valueOf(fVar.h()), Long.valueOf(fVar.h()));
        }
    }

    public long a(Long l) {
        Long l2 = this.f16150a.get(l);
        if (l2 == null) {
            return 0L;
        }
        return l2.longValue();
    }

    public void a(Long l, Long l2) {
        this.f16150a.put(l, Long.valueOf(l2 == null ? 0L : l2.longValue()));
    }
}
