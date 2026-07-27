package com.netease.nimlib.push.packet.b;

import com.netease.nimlib.push.packet.c.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, Long> f16153a = new HashMap();

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(com.netease.nimlib.push.packet.c.b bVar) {
        bVar.b(this.f16153a.size());
        Iterator<String> itA = a();
        while (itA.hasNext()) {
            String next = itA.next();
            bVar.a(next);
            bVar.a(a(next));
        }
    }

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(f fVar) {
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            a(fVar.e(), Long.valueOf(fVar.h()));
        }
    }

    public Iterator<String> a() {
        return this.f16153a.keySet().iterator();
    }

    public long a(String str) {
        Long l = this.f16153a.get(str);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public void a(String str, Long l) {
        this.f16153a.put(str, Long.valueOf(l == null ? 0L : l.longValue()));
    }
}
