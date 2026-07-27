package com.bytedance.msdk.api.r;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private Map<String, String> tl;
    public final String j = MediationConstant.TAG;
    private String xt = "";
    private String cw = "";
    private String r = "";
    private int up = 0;
    private String m = "";
    private String ae = "";

    @Nullable
    public String ae() {
        return this.ae;
    }

    @Nullable
    public String cw() {
        return this.cw;
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            m mVar = (m) obj;
            boolean z2 = up() == mVar.up() && TextUtils.equals(ae(), mVar.ae()) && TextUtils.equals(xt(), mVar.xt()) && TextUtils.equals(cw(), mVar.cw()) && TextUtils.equals(r(), mVar.r()) && TextUtils.equals(m(), mVar.m());
            Map<String, String> mapJ = mVar.j();
            Map<String, String> map = this.tl;
            if (map != null && mapJ != null) {
                if (map.size() == mapJ.size()) {
                    for (String str : this.tl.keySet()) {
                        if (TextUtils.isEmpty(str) || TextUtils.equals(this.tl.get(str), mapJ.get(str))) {
                        }
                    }
                    z = true;
                }
                z = false;
                break;
            }
            if (map != null || mapJ != null) {
                z = false;
                break;
            }
            z = true;
            if (z2 && z) {
                return true;
            }
        }
        return false;
    }

    public void j(Map<String, String> map) {
        this.tl = new HashMap();
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                if (!m(entry.getKey())) {
                    com.bytedance.sdk.component.utils.vl.r(MediationConstant.TAG, "流量分组" + entry.getKey() + "字段存在不合法输入");
                } else if (m(entry.getValue())) {
                    this.tl.put(entry.getKey(), entry.getValue());
                } else {
                    com.bytedance.sdk.component.utils.vl.r(MediationConstant.TAG, "流量分组" + entry.getKey() + "字段的值" + entry.getValue() + "存在不合法输入");
                }
            }
        }
    }

    @Nullable
    public String m() {
        return this.m;
    }

    @Nullable
    public String r() {
        return this.r;
    }

    public int up() {
        return this.up;
    }

    @Nullable
    public String xt() {
        return this.xt;
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("[A-Za-z0-9-_]{1,100}");
    }

    public void cw(String str) {
        if (m(str)) {
            this.r = str;
        } else {
            com.bytedance.sdk.component.utils.vl.r(MediationConstant.TAG, "流量分组sub_channer字段存在不合法输入");
        }
    }

    public void r(String str) {
        if (m(str)) {
            this.m = str;
        } else {
            com.bytedance.sdk.component.utils.vl.r(MediationConstant.TAG, "流量分组gender字段存在不合法输入");
        }
    }

    public void up(String str) {
        if (m(str)) {
            this.ae = str;
        } else {
            com.bytedance.sdk.component.utils.vl.r(MediationConstant.TAG, "流量分组user_value_group字段存在不合法输入");
        }
    }

    public void xt(String str) {
        if (m(str)) {
            this.cw = str;
        } else {
            com.bytedance.sdk.component.utils.vl.r(MediationConstant.TAG, "流量分组channer字段存在不合法输入");
        }
    }

    @Nullable
    public Map<String, String> j() {
        return this.tl;
    }

    public void j(String str) {
        if (m(str)) {
            this.xt = str;
        } else {
            com.bytedance.sdk.component.utils.vl.r(MediationConstant.TAG, "流量分组user_id字段存在不合法输入");
        }
    }

    public void j(int i) {
        this.up = i;
    }
}
