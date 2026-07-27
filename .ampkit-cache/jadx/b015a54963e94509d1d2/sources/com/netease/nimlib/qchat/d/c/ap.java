package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatCommentator;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {25}, b = {AgooConstants.ACK_PACK_NOBIND})
public class ap extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<QChatCommentator> f16393c;
    private boolean d;
    private String e;
    private int f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.d = cVarA.d(1) != 0;
        this.e = cVarA.c(3);
        this.f = cVarA.d(4);
        int iG = fVar.g();
        this.f16393c = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA2 = com.netease.nimlib.push.packet.c.d.a(fVar);
            this.f16393c.add(new QChatCommentator(cVarA2.c(1), cVarA2.c(2), cVarA2.c(3), cVarA2.e(4)));
        }
        com.netease.nimlib.log.b.J("************ QChatGetCommentatorsResponse begin ****************");
        com.netease.nimlib.log.b.a(this.f14601a.j(), this.f14601a.k(), "code = " + r());
        com.netease.nimlib.log.b.J("************ QChatGetCommentatorsResponse end ****************");
        return null;
    }

    public boolean b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }

    public List<QChatCommentator> a() {
        return this.f16393c;
    }
}
