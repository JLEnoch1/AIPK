package com.netease.nimlib.biz.e.l;

import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {AgooConstants.ACK_BODY_NULL})
public class f extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14700c;
    private List<com.netease.nimlib.push.packet.b.c> d;
    private long e;
    private boolean f = false;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14700c = fVar.i();
        int iG = fVar.g();
        this.d = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.d.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        this.e = fVar.h();
        this.f = fVar.k();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ GetMemberListResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "tid = " + this.f14700c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "members", this.d);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "refresh = " + this.f);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "timeTag = " + this.e);
        com.netease.nimlib.log.b.J("************ GetMemberListResponse end ****************");
        return null;
    }

    public List<com.netease.nimlib.push.packet.b.c> b() {
        return this.d;
    }

    public long c() {
        return this.e;
    }

    public boolean d() {
        return this.f;
    }

    public String a() {
        return this.f14700c;
    }
}
