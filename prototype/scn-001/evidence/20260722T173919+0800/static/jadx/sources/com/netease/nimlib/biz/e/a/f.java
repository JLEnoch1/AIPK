package com.netease.nimlib.biz.e.a;

import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {ei.l}, b = {"3", "4"})
public class f extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14611c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14611c = com.netease.nimlib.push.packet.c.d.b(fVar);
        return null;
    }

    public ArrayList<String> a() {
        if (this.f14611c == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>(this.f14611c.size());
        arrayList.addAll(this.f14611c);
        return arrayList;
    }
}
