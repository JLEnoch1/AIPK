package com.netease.nimlib.biz.e.i;

import com.netease.nimlib.push.packet.c.d;
import com.netease.nimlib.push.packet.c.f;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {2}, b = {"8"})
public class b extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14647c;

    @Override // com.netease.nimlib.biz.e.a
    public f a(f fVar) throws Exception {
        this.f14647c = d.b(fVar);
        return null;
    }

    public List<String> a() {
        return this.f14647c;
    }
}
