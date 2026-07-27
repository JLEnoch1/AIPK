package com.netease.nimlib.v2.chatroom.n;

import com.netease.nimlib.chatroom.d.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {36}, b = {"37"})
public class a extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17060c;
    private String d;
    private List<com.netease.nimlib.push.packet.b.c> e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f17060c = fVar.f() == 0;
        this.d = fVar.e();
        int iG = fVar.g();
        this.e = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.e.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2ChatroomMemberQueryByRoleResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "result", this.e);
        com.netease.nimlib.log.b.J("************ V2ChatroomMemberQueryByRoleResponse end ****************");
        return null;
    }

    public boolean b() {
        return this.f17060c;
    }

    public List<com.netease.nimlib.push.packet.b.c> c() {
        return this.e;
    }

    public String a() {
        return this.d;
    }
}
