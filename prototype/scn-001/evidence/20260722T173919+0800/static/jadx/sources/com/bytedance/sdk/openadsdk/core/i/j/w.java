package com.bytedance.sdk.openadsdk.core.i.j;

import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class w extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private final WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;
    private final String xt;

    public w(com.bytedance.sdk.openadsdk.core.rn rnVar, String str) {
        this.j = new WeakReference<>(rnVar);
        this.xt = str;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("interactiveStart", (com.bytedance.sdk.component.j.up<?, ?>) new w(rnVar, "interactiveStart"));
        iVar.j("interactiveFinish", (com.bytedance.sdk.component.j.up<?, ?>) new w(rnVar, "interactiveFinish"));
        iVar.j("interactiveEnd", (com.bytedance.sdk.component.j.up<?, ?>) new w(rnVar, "interactiveEnd"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // com.bytedance.sdk.component.j.up
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject j(org.json.JSONObject r9, com.bytedance.sdk.component.j.m r10) throws java.lang.Exception {
        /*
            r8 = this;
            java.lang.String r10 = "reduce_duration"
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.ref.WeakReference<com.bytedance.sdk.openadsdk.core.rn> r1 = r8.j
            java.lang.Object r1 = r1.get()
            if (r1 != 0) goto L10
            return r0
        L10:
            java.lang.ref.WeakReference<com.bytedance.sdk.openadsdk.core.rn> r1 = r8.j
            java.lang.Object r1 = r1.get()
            com.bytedance.sdk.openadsdk.core.rn r1 = (com.bytedance.sdk.openadsdk.core.rn) r1
            com.bytedance.sdk.openadsdk.core.tj.n r2 = r1.tl()
            java.lang.String r3 = r8.xt
            r3.hashCode()
            int r4 = r3.hashCode()
            r5 = 0
            r6 = -1
            r7 = 1
            switch(r4) {
                case -1055587680: goto L43;
                case 803356313: goto L38;
                case 1254561301: goto L2d;
                default: goto L2b;
            }
        L2b:
            r3 = -1
            goto L4d
        L2d:
            java.lang.String r4 = "interactiveFinish"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L36
            goto L2b
        L36:
            r3 = 2
            goto L4d
        L38:
            java.lang.String r4 = "interactiveEnd"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L41
            goto L2b
        L41:
            r3 = 1
            goto L4d
        L43:
            java.lang.String r4 = "interactiveStart"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L4c
            goto L2b
        L4c:
            r3 = 0
        L4d:
            switch(r3) {
                case 0: goto L7c;
                case 1: goto L78;
                case 2: goto L51;
                default: goto L50;
            }
        L50:
            goto L7f
        L51:
            java.lang.String r3 = "finish"
            int r3 = r9.optInt(r3, r7)     // Catch: org.json.JSONException -> L73
            if (r3 != r7) goto L5a
            goto L5b
        L5a:
            r7 = 0
        L5b:
            int r9 = r9.optInt(r10, r6)     // Catch: org.json.JSONException -> L73
            int r9 = j(r2, r9)     // Catch: org.json.JSONException -> L73
            if (r7 == 0) goto L69
            r1.r(r9)     // Catch: org.json.JSONException -> L73
            goto L6a
        L69:
            r5 = -1
        L6a:
            java.lang.String r1 = "code"
            r0.put(r1, r5)     // Catch: org.json.JSONException -> L73
            r0.put(r10, r9)     // Catch: org.json.JSONException -> L73
            goto L7f
        L73:
            r9 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r9)
            goto L7f
        L78:
            r1.av()
            goto L7f
        L7c:
            r1.az()
        L7f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.i.j.w.j(org.json.JSONObject, com.bytedance.sdk.component.j.m):org.json.JSONObject");
    }

    public static int j(n nVar, int i) {
        int iJu = nVar != null ? nVar.ju() : 0;
        if (i >= 0 && iJu >= 0) {
            i = Math.min(i, iJu);
        } else if (i < 0) {
            i = iJu >= 0 ? iJu : 0;
        }
        if (e.up(nVar)) {
            return 0;
        }
        return i;
    }
}
