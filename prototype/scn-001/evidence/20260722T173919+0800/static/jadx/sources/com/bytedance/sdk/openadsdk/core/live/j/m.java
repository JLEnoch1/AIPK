package com.bytedance.sdk.openadsdk.core.live.j;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.android.metrics.EnterFromMerge;
import com.bytedance.android.metrics.EnterMethod;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.jy.ae;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qb;
import com.bytedance.sdk.openadsdk.core.x;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.f;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends com.bytedance.sdk.openadsdk.core.live.j.j {
    protected volatile SoftReference<n> m;
    protected String r;
    protected String up;

    protected interface j {
        void j(boolean z);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0207 A[Catch: Exception -> 0x02b3, TryCatch #6 {Exception -> 0x02b3, blocks: (B:119:0x01e0, B:121:0x0207, B:122:0x025a, B:124:0x0289, B:125:0x028c, B:127:0x0298, B:128:0x029e), top: B:168:0x01e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0289 A[Catch: Exception -> 0x02b3, TryCatch #6 {Exception -> 0x02b3, blocks: (B:119:0x01e0, B:121:0x0207, B:122:0x025a, B:124:0x0289, B:125:0x028c, B:127:0x0298, B:128:0x029e), top: B:168:0x01e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0298 A[Catch: Exception -> 0x02b3, TryCatch #6 {Exception -> 0x02b3, blocks: (B:119:0x01e0, B:121:0x0207, B:122:0x025a, B:124:0x0289, B:125:0x028c, B:127:0x0298, B:128:0x029e), top: B:168:0x01e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0325 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0115 A[Catch: Exception -> 0x0123, TryCatch #7 {Exception -> 0x0123, blocks: (B:67:0x00f7, B:74:0x0115, B:76:0x011f), top: B:170:0x00f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.os.Bundle cw(android.content.Context r25, com.bytedance.sdk.openadsdk.core.tj.n r26, java.util.Map<java.lang.String, java.lang.Object> r27) {
        /*
            Method dump skipped, instruction units count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.live.j.m.cw(android.content.Context, com.bytedance.sdk.openadsdk.core.tj.n, java.util.Map):android.os.Bundle");
    }

    private int up(n nVar) {
        String strSz = nVar.sz();
        Integer num = (Integer) x.j(nVar.uv(), Integer.class);
        if ((num != null && num.intValue() > 0) || TextUtils.isEmpty(strSz)) {
            return 0;
        }
        try {
            return new JSONObject(strSz).optInt("auth_reward_gold");
        } catch (Throwable th) {
            vl.cw("TTLiveSDkBridge", th);
            return 0;
        }
    }

    public static String xt(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
                return EnterMethod.LIVE_CELL.lowerName();
            case 5:
                return EnterMethod.LIVE_CARD.lowerName();
            default:
                return EnterMethod.NO_VALUE.lowerName();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j
    public void a_(String str) {
        this.up = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public String ae() {
        return this.up;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    @Deprecated
    public int b_(n nVar) {
        return 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(n nVar, cw cwVar, String str) {
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j
    protected boolean x_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j, com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(Function<SparseArray<Object>, Object> function) {
        super.j(function);
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(final Context context, final n nVar, final Map<String, Object> map) {
        r(nVar);
        if (!a_(nVar)) {
            return 6;
        }
        vl.j("TTLiveSDkBridge", "openLive key:" + nVar.uv());
        final String str = map != null ? (String) map.get("event_tag") : "";
        final int iWw = nVar.ww();
        if (!m()) {
            j(nVar, str, iWw, 1, iWw == 7 ? 1 : 2);
            return 1;
        }
        nVar.hm();
        if (this.j == null) {
            return 4;
        }
        this.xt = str;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (up() != 2 ? j(nVar, new j() { // from class: com.bytedance.sdk.openadsdk.core.live.j.m.1
            @Override // com.bytedance.sdk.openadsdk.core.live.j.m.j
            public void j(boolean z) {
                boolean z2;
                if (atomicBoolean.compareAndSet(false, true)) {
                    m mVar = m.this;
                    mVar.j(context, nVar, iWw, mVar.xt, (Map<String, Object>) map);
                    z2 = false;
                } else {
                    z2 = true;
                }
                ws.j().j(nVar, System.currentTimeMillis() - jCurrentTimeMillis, z, z2);
            }
        }, true) : false) {
            qb qbVarUw = nVar.uw();
            if (qbVarUw != null) {
                long jUp = qbVarUw.up();
                if (jUp > 0) {
                    tl.cw().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.live.j.m.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                m.this.j(context, nVar, iWw, str, (Map<String, Object>) map);
                            }
                        }
                    }, jUp);
                }
                if (qbVarUw.m() == 1 && oq.i().r() != null) {
                    new com.bytedance.sdk.openadsdk.core.jy.ae().j(new ae.j() { // from class: com.bytedance.sdk.openadsdk.core.live.j.m.3
                        @Override // com.bytedance.sdk.openadsdk.core.jy.ae.j
                        public void j() {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                m.this.j(context, nVar, iWw, str, (Map<String, Object>) map);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.jy.ae.j
                        public void j(boolean z) {
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.jy.ae.j
                        public void j(String str2) {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                m.this.j(context, nVar, iWw, str, (Map<String, Object>) map);
                            }
                        }
                    });
                }
            }
            return 0;
        }
        return j(context, nVar, iWw, str, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int xt(android.content.Context r7, com.bytedance.sdk.openadsdk.core.tj.n r8, java.util.Map<java.lang.String, java.lang.Object> r9) {
        /*
            r6 = this;
            r0 = 0
            if (r9 == 0) goto L1f
            java.lang.String r2 = "reward_countdown"
            java.lang.Object r2 = r9.get(r2)     // Catch: java.lang.Exception -> L15
            boolean r3 = r2 instanceof java.lang.Long     // Catch: java.lang.Exception -> L15
            if (r3 == 0) goto L1f
            java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.Exception -> L15
            long r2 = r2.longValue()     // Catch: java.lang.Exception -> L15
            goto L20
        L15:
            r2 = move-exception
            java.lang.String r3 = "TTLiveSDkBridge"
            java.lang.String r2 = r2.toString()
            com.bytedance.sdk.component.utils.vl.xt(r3, r2)
        L1f:
            r2 = r0
        L20:
            r4 = 5
            if (r7 == 0) goto L49
            if (r8 != 0) goto L26
            goto L49
        L26:
            boolean r5 = r7 instanceof android.app.Activity
            if (r5 != 0) goto L2c
            r7 = 7
            return r7
        L2c:
            boolean r5 = com.bytedance.sdk.openadsdk.core.tj.hl.j(r8)
            if (r5 != 0) goto L33
            return r4
        L33:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto L3a
            r7 = 8
            return r7
        L3a:
            int r0 = com.bytedance.sdk.openadsdk.core.tj.hl.xt(r8)
            r1 = 1
            if (r0 != r1) goto L44
            r7 = 9
            return r7
        L44:
            int r7 = r6.j(r7, r8, r9)
            return r7
        L49:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.live.j.m.xt(android.content.Context, com.bytedance.sdk.openadsdk.core.tj.n, java.util.Map):int");
    }

    protected boolean j(n nVar, final j jVar, boolean z) {
        qb qbVarUw;
        if (this.up == null || (qbVarUw = nVar.uw()) == null || qbVarUw.cw() == 0) {
            return false;
        }
        try {
            if (Integer.parseInt(this.up.replaceAll("\\.", "")) < 211413) {
                return false;
            }
        } catch (Exception unused) {
        }
        int iXt = qbVarUw.xt();
        boolean z2 = iXt > 0;
        if (z) {
            z2 = iXt == 3;
        }
        if (z2) {
            this.m = new SoftReference<>(nVar);
            if (j(new com.bytedance.sdk.openadsdk.core.live.xt.xt() { // from class: com.bytedance.sdk.openadsdk.core.live.j.m.4
                @Override // com.bytedance.sdk.openadsdk.core.live.xt.xt
                protected void j(Object obj) {
                    if (obj instanceof Map) {
                        Map map = (Map) obj;
                        if (map.containsKey("code")) {
                            Object obj2 = map.get("code");
                            if (obj2 instanceof String) {
                                try {
                                    int i = Integer.parseInt((String) obj2);
                                    z = i == 1;
                                    vl.j("TTLiveSDkBridge", "requestDyAuth result:".concat(String.valueOf(i)));
                                } catch (NumberFormatException unused2) {
                                }
                            }
                        }
                    }
                    jVar.j(z);
                }
            }, iXt == 3) == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j(Context context, n nVar, int i, String str, Map<String, Object> map) {
        int iIntValue;
        int i2;
        int i3;
        int i4;
        int i5;
        vl.j("TTLiveSDkBridge", "openLive key:" + nVar.hm());
        if (this.j != null) {
            int iCw = 0;
            Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(0).j(Integer.class).j(0, new la().j(f.X, context).j("bundle", cw(context, nVar, map))).xt());
            iIntValue = objApply != null ? ((Integer) objApply).intValue() : 0;
            this.xt = str;
            this.r = nVar.uv();
            if (iIntValue == 0) {
                this.m = new SoftReference<>(nVar);
                int iJ = com.bytedance.sdk.openadsdk.core.live.up.cw.j(map);
                if (iJ == 101 || iJ == 102) {
                    iIntValue |= iJ << 8;
                } else {
                    if (j(nVar, iJ)) {
                        iCw = cw(nVar);
                        i = 7;
                        if (iCw == 0) {
                            try {
                                new com.bytedance.sdk.openadsdk.core.live.cw.j().j(str).j(context, nVar);
                                iIntValue |= iJ << 8;
                            } catch (Exception e) {
                                vl.j(e);
                            }
                            i5 = 7;
                        } else {
                            i5 = 2;
                        }
                    }
                    i3 = i5;
                    i2 = i;
                    i4 = iCw;
                }
            } else {
                iCw = 3;
            }
            i5 = i;
            i3 = i5;
            i2 = i;
            i4 = iCw;
        } else {
            iIntValue = 4;
            i2 = i;
            i3 = i2;
            i4 = 1;
        }
        j(nVar, str, i2, i3, i4);
        return iIntValue;
    }

    private void j(JSONArray jSONArray, n nVar) {
        com.bytedance.sdk.openadsdk.core.live.r.j jVar;
        if (nVar == null || jSONArray == null || (jVar = (com.bytedance.sdk.openadsdk.core.live.r.j) x.j(nVar.uv(), com.bytedance.sdk.openadsdk.core.live.r.j.class)) == null || jVar.xt.isEmpty()) {
            return;
        }
        String strFs = nVar.fs();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("type");
                if (jVar.xt.contains(strFs + HXBridgeUtil.UNDERLINE_STR + strOptString)) {
                    jSONObject.put("status", 1);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static String j(int i) {
        if (i == 7) {
            return EnterFromMerge.AD_UNION_EXCITATION.lowerName();
        }
        if (i == 8) {
            return EnterFromMerge.AD_UNION_INSERT.lowerName();
        }
        if (i == 5) {
            return EnterFromMerge.AD_UNION_FEED.lowerName();
        }
        if (i == 9) {
            return EnterFromMerge.AD_UNION_DRAW.lowerName();
        }
        return i == 1 ? "ad_union_banner" : (i == 3 || i == 4) ? "ad_union_topview" : i == 2 ? "ad_union_former_insert" : i == 6 ? "ad_union_patch" : EnterFromMerge.NO_VALUE.lowerName();
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public boolean j(n nVar) {
        return a_(nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(String str) {
        if (TextUtils.isEmpty(str)) {
            return 10;
        }
        if (this.j == null) {
            return 12;
        }
        if (!m()) {
            return 11;
        }
        Object objRy = oq.i().ry();
        if (objRy == null) {
            return 13;
        }
        try {
            Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8).j(Boolean.class).j(0, new la().j(f.X, objRy).j("scheme_uri", str)).xt());
            return objApply != null ? ((Boolean) objApply).booleanValue() : false ? 1 : 10;
        } catch (Exception unused) {
            return 14;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(com.bytedance.sdk.openadsdk.core.live.xt.xt xtVar, boolean z) {
        if (this.j == null) {
            return 12;
        }
        if (!m()) {
            return 11;
        }
        HashMap map = new HashMap();
        map.put("expand_method_name", "requestDyAuth");
        map.put("expand_method_param", new Object[]{oq.i().ry(), xtVar, Boolean.valueOf(z)});
        vl.j("TTLiveSDkBridge", "requestDyAuth:" + this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(7).j(Void.class).j(0, map).xt()) + ", syncAuth = " + z);
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j, com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(String str, n nVar, long j2) {
        com.bytedance.sdk.openadsdk.core.video.cw.j.j(str, nVar, j2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(String str, boolean z) {
        if (this.j != null && m()) {
            HashMap map = new HashMap();
            map.put("expand_method_name", str);
            map.put("expand_method_param", new Object[]{Boolean.valueOf(z)});
            this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(7).j(Void.class).j(0, map).xt());
        }
    }
}
