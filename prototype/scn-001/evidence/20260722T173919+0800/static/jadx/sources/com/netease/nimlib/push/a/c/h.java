package com.netease.nimlib.push.a.c;

import com.umeng.analytics.pro.ei;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {ei.k, 36}, b = {"1#2"})
public class h extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f15923c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f15923c = com.netease.nimlib.push.packet.c.d.b(fVar);
        return null;
    }

    public List<String> a() {
        return this.f15923c;
    }

    public void a(List<String> list) {
        this.f15923c = list;
    }
}
