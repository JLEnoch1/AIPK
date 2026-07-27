package com.bytedance.sdk.openadsdk.ats.j;

import android.text.TextUtils;
import androidx.core.location.LocationRequestCompat;
import com.bytedance.sdk.component.r.up;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements up {
    private xt xt = new xt();
    private j cw = new j();
    private boolean j = !this.xt.j();

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(3)
    public long cw(String str) {
        long jCw = this.xt.j() ? this.xt.cw(str) : LocationRequestCompat.PASSIVE_INTERVAL;
        return (this.j && jCw == 2147483647L) ? this.cw.cw(str) : jCw;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(1)
    public String j(String str) {
        String strJ = this.xt.j() ? this.xt.j(str) : "";
        return (this.j && TextUtils.isEmpty(strJ)) ? this.cw.j(str) : strJ;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(4)
    public boolean r(String str) {
        boolean zR = this.xt.j() ? this.xt.r(str) : false;
        return (!this.j || zR) ? zR : this.cw.r(str);
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(2)
    public int xt(String str) {
        int iXt = this.xt.j() ? this.xt.xt(str) : Integer.MAX_VALUE;
        return (this.j && iXt == Integer.MAX_VALUE) ? this.cw.xt(str) : iXt;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(5)
    public void j(String str, String str2) {
        if (this.xt.j()) {
            this.xt.j(str, str2);
        }
    }
}
