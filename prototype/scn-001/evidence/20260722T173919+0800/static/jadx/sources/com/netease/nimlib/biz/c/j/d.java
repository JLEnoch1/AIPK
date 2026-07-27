package com.netease.nimlib.biz.c.j;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.d.k.n;
import com.netease.nimlib.biz.e.k.q;
import com.netease.nimlib.biz.e.k.r;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.z;

/* JADX INFO: loaded from: classes4.dex */
public class d extends i {
    private void b(com.netease.nimlib.biz.e.k.d dVar) {
        z zVarA = dVar.a();
        MsgDBHelper.updateStickTopSession(zVarA.getSessionId(), zVarA.getSessionType(), zVarA.getExt(), zVarA.getUpdateTime());
        a(zVarA.getUpdateTime());
        a(dVar, zVarA);
    }

    private void c(com.netease.nimlib.biz.e.k.d dVar) {
        z zVarA = dVar.a();
        MsgDBHelper.saveStickTopSession(zVarA);
        a(zVarA.getUpdateTime());
        com.netease.nimlib.i.c.a(zVarA);
    }

    private void d(com.netease.nimlib.biz.e.k.d dVar) {
        z zVarA = dVar.a();
        MsgDBHelper.updateStickTopSession(zVarA.getSessionId(), zVarA.getSessionType(), zVarA.getExt(), zVarA.getUpdateTime());
        a(zVarA.getUpdateTime());
        com.netease.nimlib.i.c.c(zVarA);
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        }
        byte bQ = aVar.q();
        switch (bQ) {
            case 12:
                a((com.netease.nimlib.biz.e.k.d) aVar);
                break;
            case 13:
                a((r) aVar);
                break;
            case 14:
                b((com.netease.nimlib.biz.e.k.d) aVar);
                break;
            default:
                switch (bQ) {
                    case 112:
                        c((com.netease.nimlib.biz.e.k.d) aVar);
                        break;
                    case 113:
                        a((q) aVar);
                        break;
                    case 114:
                        d((com.netease.nimlib.biz.e.k.d) aVar);
                        break;
                }
                break;
        }
    }

    private void a(com.netease.nimlib.biz.e.k.d dVar) {
        z zVarA = dVar.a();
        MsgDBHelper.saveStickTopSession(zVarA);
        a(zVarA.getUpdateTime());
        a(dVar, zVarA);
    }

    private void a(r rVar) {
        long jA = rVar.a();
        MsgDBHelper.deleteStickTopSession(((n) b(rVar)).d());
        a(jA);
        a(rVar, null);
    }

    private void a(q qVar) {
        long jA = qVar.a();
        z zVarB = qVar.b();
        MsgDBHelper.deleteStickTopSession(zVarB.getSessionId());
        a(jA);
        com.netease.nimlib.i.c.b(zVarB);
    }

    private void a(long j) {
        if (j > l.K()) {
            l.x(j);
        }
    }
}
