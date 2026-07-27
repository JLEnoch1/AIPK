package com.netease.nimlib.biz.e.d;

import java.util.Arrays;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {AgooConstants.REPORT_DUPLICATE_FAIL})
public class i extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14626c;
    private byte[] d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.d = Arrays.copyOfRange(fVar.b().array(), fVar.b().position(), fVar.b().limit());
        this.f14626c = fVar.h();
        return null;
    }

    public long a() {
        return this.f14626c;
    }
}
