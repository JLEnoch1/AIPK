package com.netease.nimlib.biz.e.a;

import com.netease.nimlib.sdk.event.model.Event;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {ei.l}, b = {"9"})
public class a extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.f.a> f14607c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG;
        if (fVar.a() <= 0 || (iG = fVar.g()) <= 0) {
            return null;
        }
        this.f14607c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f14607c.add(new com.netease.nimlib.f.a(com.netease.nimlib.push.packet.c.d.a(fVar)));
        }
        return null;
    }

    public ArrayList<Event> a() {
        if (this.f14607c == null) {
            return null;
        }
        ArrayList<Event> arrayList = new ArrayList<>(this.f14607c.size());
        Iterator<com.netease.nimlib.f.a> it = this.f14607c.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
