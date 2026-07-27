package com.netease.nimlib.biz.e.d;

import java.util.Arrays;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6, 29}, b = {AgooConstants.REPORT_ENCRYPT_FAIL})
public class h extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14625c;
    private byte[] d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.d = Arrays.copyOfRange(fVar.b().array(), fVar.b().position(), fVar.b().limit());
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f14625c = cVarA.c(1);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ GetOriginalUrlResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "property", cVarA);
        com.netease.nimlib.log.b.J("************ GetOriginalUrlResponse end ****************");
        return null;
    }

    public byte[] b() {
        return this.d;
    }

    public String a() {
        return this.f14625c;
    }
}
