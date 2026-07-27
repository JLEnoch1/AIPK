package com.netease.nimlib.biz.c.j;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.d.k.p;
import com.netease.nimlib.biz.e.k.m;
import com.netease.nimlib.biz.e.k.t;
import com.netease.nimlib.biz.e.k.u;
import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.v2.message.V2NIMMessagePin;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessagePinState;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.g;
import com.netease.nimlib.session.n;
import com.netease.nimlib.session.o;
import com.netease.nimlib.v2.g.k;
import com.netease.nimlib.v2.i.b.f;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public class b extends i {
    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // com.netease.nimlib.biz.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.netease.nimlib.biz.e.a r2) {
        /*
            r1 = this;
            boolean r0 = r2.n()
            if (r0 != 0) goto Lb
            r0 = 0
            r1.a(r2, r0)
            return
        Lb:
            byte r0 = r2.q()
            switch(r0) {
                case 15: goto L3a;
                case 16: goto L34;
                case 17: goto L2e;
                case 18: goto L28;
                case 19: goto L22;
                case 20: goto L1c;
                case 21: goto L16;
                default: goto L12;
            }
        L12:
            switch(r0) {
                case 115: goto L28;
                case 116: goto L22;
                case 117: goto L1c;
                default: goto L15;
            }
        L15:
            goto L3f
        L16:
            com.netease.nimlib.biz.e.k.g r2 = (com.netease.nimlib.biz.e.k.g) r2
            r1.a(r2)
            goto L3f
        L1c:
            com.netease.nimlib.biz.e.k.m r2 = (com.netease.nimlib.biz.e.k.m) r2
            r1.a(r2)
            goto L3f
        L22:
            com.netease.nimlib.biz.e.k.t r2 = (com.netease.nimlib.biz.e.k.t) r2
            r1.a(r2)
            goto L3f
        L28:
            com.netease.nimlib.biz.e.k.b r2 = (com.netease.nimlib.biz.e.k.b) r2
            r1.a(r2)
            goto L3f
        L2e:
            com.netease.nimlib.biz.e.k.n r2 = (com.netease.nimlib.biz.e.k.n) r2
            r1.a(r2)
            goto L3f
        L34:
            com.netease.nimlib.biz.e.k.u r2 = (com.netease.nimlib.biz.e.k.u) r2
            r1.a(r2)
            goto L3f
        L3a:
            com.netease.nimlib.biz.e.k.c r2 = (com.netease.nimlib.biz.e.k.c) r2
            r1.a(r2)
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.biz.c.j.b.a(com.netease.nimlib.biz.e.a):void");
    }

    private void a(com.netease.nimlib.biz.e.k.c cVar) {
        long jA = cVar.a();
        com.netease.nimlib.biz.d.k.b bVar = (com.netease.nimlib.biz.d.k.b) b(cVar);
        o oVar = new o(bVar.d(), new n(a(), bVar.e(), jA, jA));
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(oVar);
        MsgDBHelper.saveMsgPin(arrayList);
        if (bVar.j() instanceof l) {
            l lVar = (l) bVar.j();
            if (bVar.j() instanceof k) {
                lVar.a(cVar.r()).o();
                com.netease.nimlib.i.c.d(oVar);
            } else {
                lVar.a(cVar.r()).a(Long.valueOf(jA)).o();
            }
        }
    }

    private void a(u uVar) {
        long jA = uVar.a();
        p pVar = (p) b(uVar);
        MessageKey messageKeyD = pVar.d();
        String strF = pVar.f();
        if (messageKeyD != null) {
            MsgDBHelper.updateMsgPin(messageKeyD.getUuid(), g.a(messageKeyD, a()), strF, jA);
        }
        if (pVar.j() instanceof l) {
            l lVar = (l) pVar.j();
            if (pVar.j() instanceof k) {
                lVar.a(uVar.r()).o();
                com.netease.nimlib.i.c.a(new f(V2NIMMessagePinState.V2NIM_MESSAGE_PIN_STEATE_UPDATED, new com.netease.nimlib.v2.i.b.e(com.netease.nimlib.v2.i.b.i.a(messageKeyD), com.netease.nimlib.e.b(), pVar.f(), pVar.e(), uVar.a())));
            } else {
                lVar.a(uVar.r()).a(Long.valueOf(jA)).o();
            }
        }
    }

    private void a(com.netease.nimlib.biz.e.k.n nVar) {
        com.netease.nimlib.biz.d.k.l lVar = (com.netease.nimlib.biz.d.k.l) b(nVar);
        MessageKey messageKeyD = lVar.d();
        if (messageKeyD != null) {
            MsgDBHelper.deleteMsgPin(messageKeyD.getUuid(), g.a(messageKeyD, a()));
        }
        if (lVar.j() instanceof l) {
            l lVar2 = (l) lVar.j();
            if (lVar.j() instanceof k) {
                lVar2.a(nVar.r()).o();
                com.netease.nimlib.i.c.b(new f(V2NIMMessagePinState.V2NIM_MESSAGE_PIN_STEATE_NOT_PINNED, new com.netease.nimlib.v2.i.b.e(com.netease.nimlib.v2.i.b.i.a(messageKeyD), com.netease.nimlib.e.b(), lVar.f(), lVar.e(), nVar.a())));
            } else {
                lVar2.a(nVar.r()).a(Long.valueOf(nVar.a())).o();
            }
        }
    }

    private void a(com.netease.nimlib.biz.e.k.b bVar) {
        o oVar = new o(bVar.a(), bVar.b());
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(oVar);
        MsgDBHelper.saveMsgPin(arrayList);
        com.netease.nimlib.i.c.a(oVar);
    }

    private void a(t tVar) {
        o oVar = new o(tVar.a(), tVar.b());
        MessageKey key = oVar.getKey();
        n pinOption = oVar.getPinOption();
        if (key != null && pinOption != null) {
            MsgDBHelper.updateMsgPin(key.getUuid(), g.a(key, a()), pinOption.getExt(), pinOption.getUpdateTime());
        }
        com.netease.nimlib.i.c.b(oVar);
    }

    private void a(m mVar) {
        o oVar = new o(mVar.a(), mVar.b());
        MessageKey key = oVar.getKey();
        if (key != null) {
            MsgDBHelper.deleteMsgPin(key.getUuid(), g.a(key, a()));
        }
        com.netease.nimlib.i.c.c(oVar);
    }

    private void a(com.netease.nimlib.biz.e.k.g gVar) {
        long jA = gVar.a();
        boolean zB = gVar.b();
        ArrayList<o> arrayListC = gVar.c();
        com.netease.nimlib.biz.d.k.f fVar = (com.netease.nimlib.biz.d.k.f) b(gVar);
        if (zB) {
            MsgDBHelper.deleteMsgPin(fVar.d());
            MsgDBHelper.saveMsgPin(arrayListC);
        }
        if (fVar == null || !(fVar.j() instanceof l)) {
            return;
        }
        l lVar = (l) fVar.j();
        if (fVar.j() instanceof k) {
            ArrayList arrayList = new ArrayList();
            if (arrayListC != null) {
                for (o oVar : arrayListC) {
                    arrayList.add(new com.netease.nimlib.v2.i.b.e(com.netease.nimlib.v2.i.b.i.a(oVar.getKey()), oVar.getPinOption().getAccount(), oVar.getPinOption().getExt(), oVar.getPinOption().getCreateTime(), oVar.getPinOption().getUpdateTime()));
                }
            }
            com.netease.nimlib.o.f.b(arrayList, new Comparator<V2NIMMessagePin>() { // from class: com.netease.nimlib.biz.c.j.b.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(V2NIMMessagePin v2NIMMessagePin, V2NIMMessagePin v2NIMMessagePin2) {
                    if (v2NIMMessagePin == null && v2NIMMessagePin2 == null) {
                        return 0;
                    }
                    if (v2NIMMessagePin == null) {
                        return 1;
                    }
                    if (v2NIMMessagePin2 == null) {
                        return -1;
                    }
                    return -Long.compare(v2NIMMessagePin.getUpdateTime(), v2NIMMessagePin2.getUpdateTime());
                }
            });
            lVar.a(arrayList).a(gVar.r()).o();
            return;
        }
        lVar.a(gVar.r()).a(new com.netease.nimlib.session.p(jA, zB, arrayListC)).o();
    }
}
