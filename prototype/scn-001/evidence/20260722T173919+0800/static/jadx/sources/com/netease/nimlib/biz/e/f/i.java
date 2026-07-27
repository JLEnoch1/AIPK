package com.netease.nimlib.biz.e.f;

import com.netease.nimlib.biz.e.f.i;
import com.netease.nimlib.push.packet.b.c;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {GlobalSetting.NATIVE_UNIFIED_AD})
public class i extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14641c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14641c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f14641c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ SyncSystemMessageResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "msgs", this.f14641c);
            com.netease.nimlib.log.b.J("************ SyncSystemMessageResponse end ****************");
        }
        a(this.f14641c);
        return null;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14641c;
    }

    private void a(List<com.netease.nimlib.push.packet.b.c> list) {
        Collections.sort(list, new Comparator() { // from class: m75
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return i.a((c) obj, (c) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2) {
        long jE = cVar.e(0);
        long jE2 = cVar2.e(0);
        if (jE == jE2) {
            return 0;
        }
        return jE - jE2 > 0 ? 1 : -1;
    }
}
