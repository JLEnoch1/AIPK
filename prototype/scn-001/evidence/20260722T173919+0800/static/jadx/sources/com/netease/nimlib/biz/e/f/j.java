package com.netease.nimlib.biz.e.f;

import com.netease.nimlib.biz.e.f.j;
import com.netease.nimlib.push.packet.b.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {"4", "9", "17"})
public class j extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14642c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14642c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f14642c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        a(this.f14642c);
        return null;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14642c;
    }

    private void a(List<com.netease.nimlib.push.packet.b.c> list) {
        Collections.sort(list, new Comparator() { // from class: x85
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return j.a((c) obj, (c) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2) {
        long jE = cVar.e(7) - cVar2.e(7);
        if (jE == 0) {
            return 0;
        }
        return jE > 0 ? 1 : -1;
    }
}
