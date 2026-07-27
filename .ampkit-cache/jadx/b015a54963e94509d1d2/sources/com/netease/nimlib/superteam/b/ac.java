package com.netease.nimlib.superteam.b;

import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {21, 32}, b = {"5", GlobalSetting.NATIVE_UNIFIED_AD})
public class ac extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16760c;
    private List<String> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        if (q() == 5) {
            this.d = com.netease.nimlib.push.packet.c.d.b(fVar);
        }
        this.f16760c = fVar.h();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ SuperUpdateMemberResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "timetag = " + this.f16760c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failedAccounts", this.d);
        com.netease.nimlib.log.b.J("************ SuperUpdateMemberResponse end ****************");
        return null;
    }

    public ArrayList<String> b() {
        if (this.d == null) {
            return null;
        }
        return new ArrayList<>(this.d);
    }

    @Override // com.netease.nimlib.biz.e.a
    protected boolean m() {
        return q() == 5 && r() == 813;
    }

    public long a() {
        return this.f16760c;
    }
}
