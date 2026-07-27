package com.netease.nimlib.biz.e.f;

import com.netease.nimlib.sdk.msg.model.StickTopSessionInfo;
import com.netease.nimlib.session.z;
import java.util.ArrayList;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {AgooConstants.REPORT_DUPLICATE_FAIL})
public class h extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14640c;
    private boolean d;
    private ArrayList<StickTopSessionInfo> e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14640c = fVar.h();
        boolean zK = fVar.k();
        this.d = zK;
        if (!zK) {
            this.e = new ArrayList<>(0);
            return null;
        }
        int iD = com.netease.nimlib.push.packet.c.d.d(fVar);
        this.e = new ArrayList<>(iD);
        for (int i = 0; i < iD; i++) {
            this.e.add(new z(com.netease.nimlib.push.packet.c.d.a(fVar)));
        }
        return null;
    }

    public boolean b() {
        return this.d;
    }

    public ArrayList<StickTopSessionInfo> c() {
        return this.e;
    }

    public long a() {
        return this.f14640c;
    }
}
