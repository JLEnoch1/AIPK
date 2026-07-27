package com.bytedance.sdk.openadsdk.core;

import android.util.SparseArray;
import java.io.Serializable;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class l extends com.bytedance.sdk.openadsdk.i.cw.cw.r implements Serializable, Function<SparseArray<Object>, Object> {
    com.bytedance.sdk.openadsdk.i.cw.cw.r j;

    public l(com.bytedance.sdk.openadsdk.i.cw.cw.r rVar) {
        super(null);
        this.j = rVar;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public boolean ae() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public Map<String, Object> az() {
        if (h.xt < 6408) {
            return null;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.az() : rVar.az();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public boolean cw() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.cw() : rVar.cw() && com.bytedance.sdk.openadsdk.core.x.up.j().j(v.getContext(), "android.permission.READ_PHONE_STATE");
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public com.bytedance.sdk.openadsdk.i.cw.cw.cw g() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.g() : rVar.g();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public boolean j() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        if (rVar == null) {
            if (super.j() && com.bytedance.sdk.openadsdk.core.x.up.j().j(v.getContext(), "android.permission.ACCESS_COARSE_LOCATION") && com.bytedance.sdk.openadsdk.core.x.up.j().j(v.getContext(), "android.permission.ACCESS_FINE_LOCATION")) {
                return true;
            }
        } else if (rVar.j() && com.bytedance.sdk.openadsdk.core.x.up.j().j(v.getContext(), "android.permission.ACCESS_COARSE_LOCATION") && com.bytedance.sdk.openadsdk.core.x.up.j().j(v.getContext(), "android.permission.ACCESS_FINE_LOCATION")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public boolean m() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.m() : rVar.m();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public String oq() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.oq() : rVar.oq();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public String qv() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.qv() : rVar.qv();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public boolean r() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.r() : rVar.r() && com.bytedance.sdk.openadsdk.core.x.up.j().j(v.getContext(), "android.permission.ACCESS_WIFI_STATE");
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public boolean tl() {
        if (h.xt < 7000) {
            return true;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.tl() : rVar.tl();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public boolean up() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.up() : rVar.up() && com.bytedance.sdk.openadsdk.core.x.up.j().j(v.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public String vl() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.vl() : rVar.vl();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public String ws() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.ws() : rVar.ws();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
    public boolean xt() {
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = this.j;
        return rVar == null ? super.xt() : rVar.xt();
    }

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
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            r1 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            java.lang.Object r6 = r6.get(r1)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            switch(r6) {
                case 262101: goto L9a;
                case 262102: goto L70;
                case 262103: goto L67;
                case 262104: goto L5e;
                case 262105: goto L59;
                case 262106: goto L50;
                case 262107: goto L4b;
                case 262108: goto L42;
                case 262109: goto L3d;
                case 262110: goto L34;
                case 262111: goto L2b;
                case 262112: goto L26;
                default: goto L14;
            }
        L14:
            switch(r6) {
                case 262119: goto L21;
                case 262120: goto L18;
                default: goto L17;
            }
        L17:
            return r0
        L18:
            boolean r6 = r5.tl()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L21:
            java.util.Map r6 = r5.az()
            return r6
        L26:
            java.lang.String r6 = r5.ws()
            return r6
        L2b:
            boolean r6 = r5.ae()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L34:
            boolean r6 = r5.m()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L3d:
            java.lang.String r6 = r5.vl()
            return r6
        L42:
            boolean r6 = r5.up()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L4b:
            java.lang.String r6 = r5.qv()
            return r6
        L50:
            boolean r6 = r5.r()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L59:
            java.lang.String r6 = r5.oq()
            return r6
        L5e:
            boolean r6 = r5.cw()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L67:
            boolean r6 = r5.xt()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L70:
            com.bytedance.sdk.openadsdk.i.cw.cw.cw r6 = r5.g()
            if (r6 == 0) goto L99
            double r0 = r6.j()
            double r2 = r6.xt()
            o95 r6 = defpackage.o95.a()
            r4 = 262001(0x3ff71, float:3.67142E-40)
            o95 r6 = r6.c(r4, r0)
            r0 = 262002(0x3ff72, float:3.67143E-40)
            o95 r6 = r6.c(r0, r2)
            com.bykv.vk.openvk.api.proto.PluginValueSet r6 = r6.k()
            android.util.SparseArray r6 = r6.sparseArray()
            return r6
        L99:
            return r0
        L9a:
            boolean r6 = r5.j()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.l.apply(android.util.SparseArray):java.lang.Object");
    }
}
