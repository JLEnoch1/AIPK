package com.netease.nimlib.biz.e.k;

import com.facebook.stetho.dumpapp.Framer;
import java.util.ArrayList;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {23, Framer.ENTER_FRAME_PREFIX}, b = {AgooConstants.ACK_BODY_NULL})
public class h extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14680c;
    private ArrayList<com.netease.nimlib.session.a> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        if (fVar == null) {
            this.d = new ArrayList<>(0);
            return null;
        }
        this.f14680c = fVar.h();
        int iG = fVar.g();
        this.d = new ArrayList<>(iG);
        for (int i = 0; i < iG; i++) {
            this.d.add(new com.netease.nimlib.session.a(com.netease.nimlib.push.packet.c.d.a(fVar)));
        }
        return null;
    }

    public ArrayList<com.netease.nimlib.session.a> b() {
        return this.d;
    }

    public long a() {
        return this.f14680c;
    }
}
