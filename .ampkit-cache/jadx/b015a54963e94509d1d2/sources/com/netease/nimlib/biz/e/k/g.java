package com.netease.nimlib.biz.e.k;

import com.facebook.stetho.dumpapp.Framer;
import java.util.ArrayList;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {23, Framer.ENTER_FRAME_PREFIX}, b = {AgooConstants.REPORT_MESSAGE_NULL})
public class g extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14679c;
    private boolean d;
    private ArrayList<com.netease.nimlib.session.o> e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14679c = fVar.h();
        boolean zK = fVar.k();
        this.d = zK;
        if (!zK) {
            this.e = new ArrayList<>(0);
            return null;
        }
        int iD = com.netease.nimlib.push.packet.c.d.d(fVar);
        this.e = new ArrayList<>(iD);
        for (int i = 0; i < iD; i++) {
            this.e.add(com.netease.nimlib.session.o.a(com.netease.nimlib.push.packet.c.d.a(fVar)));
        }
        return null;
    }

    public boolean b() {
        return this.d;
    }

    public ArrayList<com.netease.nimlib.session.o> c() {
        return this.e;
    }

    public long a() {
        return this.f14679c;
    }
}
