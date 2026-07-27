package com.netease.nimlib.biz.e.l;

import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.model.TeamMsgAckInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"30"})
public class x extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14714c;
    private List<String> d;
    private List<String> e;
    private String f;
    private String g;
    private String h;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f14714c = cVarA.c(104);
        this.d = com.netease.nimlib.push.packet.c.d.b(fVar);
        this.e = com.netease.nimlib.push.packet.c.d.b(fVar);
        this.f = String.valueOf(cVarA.e(0));
        this.g = cVarA.c(102);
        this.h = cVarA.c(1);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ TeamMsgAckDetailResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
        com.netease.nimlib.log.b.J("************ TeamMsgAckDetailResponse end ****************");
        return null;
    }

    public TeamMsgAckInfo a(long j) {
        if (TextUtils.isEmpty(this.h)) {
            this.h = String.valueOf(j);
        }
        return new TeamMsgAckInfo(this.f, this.g, this.h, this.d, this.e);
    }

    public String a() {
        return this.f14714c;
    }
}
