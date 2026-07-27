package com.bytedance.sdk.openadsdk.core.ugeno.xt;

import android.content.Context;
import com.bytedance.adsdk.ugeno.up.qv;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends com.bytedance.adsdk.ugeno.up.cw.xt {
    private boolean qv;

    public cw(Context context) {
        super(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    @Override // com.bytedance.adsdk.ugeno.up.cw.xt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean j(Object... objArr) {
        int iIntValue;
        int iIntValue2;
        Map<String, String> map = this.up;
        if (map == null || map.isEmpty()) {
            return false;
        }
        if (objArr.length > 0) {
            Object obj = objArr[0];
            iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : -1;
        }
        if (objArr.length > 1) {
            Object obj2 = objArr[1];
            iIntValue2 = obj2 instanceof Integer ? ((Integer) obj2).intValue() : -1;
        }
        if (iIntValue <= 0) {
            this.qv = false;
        }
        if (this.up.containsKey("percent")) {
            float fJ = com.bytedance.adsdk.ugeno.m.cw.j(this.up.get("percent"), -1.0f);
            if (fJ >= 0.0f) {
                if (iIntValue >= (fJ / 100.0f) * iIntValue2 && !this.qv) {
                    this.qv = true;
                    qv qvVar = this.j;
                    if (qvVar != null) {
                        qvVar.j(this.xt, this.m, this.cw.xt());
                    }
                }
            }
        } else if (iIntValue >= com.bytedance.adsdk.ugeno.m.cw.j(this.up.get("interval"), -1) && !this.qv) {
            this.qv = true;
            qv qvVar2 = this.j;
            if (qvVar2 != null) {
                qvVar2.j(this.xt, this.m, this.cw.xt());
            }
        }
        return true;
    }
}
