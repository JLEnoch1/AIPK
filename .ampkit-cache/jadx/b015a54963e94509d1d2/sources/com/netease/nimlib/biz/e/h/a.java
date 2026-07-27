package com.netease.nimlib.biz.e.h;

import com.netease.nimlib.biz.e.b;
import com.netease.nimlib.push.packet.c.d;
import com.netease.nimlib.push.packet.c.f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@b(a = {24}, b = {"1#2"})
public class a extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14645c = new ArrayList();

    @Override // com.netease.nimlib.biz.e.a
    public f a(f fVar) throws Exception {
        this.f14645c.addAll(d.b(fVar));
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatTokenResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "linkList = " + this.f14645c);
        com.netease.nimlib.log.b.J("************ QChatTokenResponse end ****************");
        return null;
    }

    public List<String> a() {
        return this.f14645c;
    }

    public void a(List<String> list) {
        this.f14645c.clear();
        this.f14645c.addAll(list);
    }
}
