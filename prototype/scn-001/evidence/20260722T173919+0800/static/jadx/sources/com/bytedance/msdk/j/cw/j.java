package com.bytedance.msdk.j.cw;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.msdk.api.r.ws;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.msdk.j.j.r {
    private cw j;

    private void g() {
        xt.xt(xt.j(xt.j(), "personal_ads_type", this.j.ae() ? "0" : "1"));
    }

    private void tl() {
        g();
    }

    @Override // com.bytedance.msdk.j.j.r
    public void ae() {
    }

    @Override // com.bytedance.msdk.j.j.r
    public String cw() {
        return com.bytedance.sdk.gromore.init.j.r();
    }

    @Override // com.bytedance.msdk.j.j.r
    public int j(com.bytedance.msdk.api.r.cw cwVar) {
        return 0;
    }

    @Override // com.bytedance.msdk.j.j.r
    public String j() {
        return xt() + ".0";
    }

    @Override // com.bytedance.msdk.j.j.r
    public int m() {
        return 0;
    }

    @Override // com.bytedance.msdk.j.j.r
    public void r() {
    }

    @Override // com.bytedance.msdk.j.j.r
    public long up() {
        return 0L;
    }

    @Override // com.bytedance.msdk.j.j.r
    public String xt() {
        return com.bytedance.sdk.gromore.init.j.cw();
    }

    @Override // com.bytedance.msdk.j.j.r
    public Map<String, Object> xt(Context context, Map<String, Object> map) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
    @Override // com.bytedance.msdk.j.j.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String j(android.content.Context r19, java.util.Map<java.lang.String, java.lang.Object> r20) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.j.cw.j.j(android.content.Context, java.util.Map):java.lang.String");
    }

    @Override // com.bytedance.msdk.j.j.r
    public void j(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        Object obj = map.get(com.bytedance.msdk.j.j.j.up);
        int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        if (iIntValue == 0 || iIntValue == 1) {
            com.bytedance.sdk.gromore.init.j.j(iIntValue);
        }
    }

    @Override // com.bytedance.msdk.j.j.r
    public void j(ws wsVar, SparseArray<Object> sparseArray) {
        this.j.xt(sparseArray);
        tl();
    }

    @Override // com.bytedance.msdk.j.j.xt
    public void j(@NonNull Context context, @NonNull Map<String, Object> map, @NonNull com.bytedance.msdk.j.j.cw cwVar) {
        this.j = com.bytedance.msdk.core.j.qv().xt();
        g();
        cwVar.j();
    }
}
