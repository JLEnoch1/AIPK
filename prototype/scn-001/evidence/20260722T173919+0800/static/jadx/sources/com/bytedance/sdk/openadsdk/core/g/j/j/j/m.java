package com.bytedance.sdk.openadsdk.core.g.j.j.j;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class m implements com.bytedance.sdk.openadsdk.core.g.j.j.j {
    private View ae;
    private Context cw;
    private com.bytedance.sdk.openadsdk.core.g.j.j.j j;
    private int m;
    private String r;
    private Map<String, Object> tl;
    private String up;
    private n xt;

    public m(n nVar, Context context, String str, String str2) {
        this.xt = nVar;
        this.cw = context;
        this.r = str;
        this.up = str2;
        xt();
    }

    public static boolean j(int i) {
        switch (i) {
            case 101:
            case 102:
            case 103:
            case 104:
                return true;
            default:
                return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j
    public boolean j(Map<String, Object> map) {
        boolean zJ = j();
        xt();
        if (zJ) {
            return true;
        }
        HashMap map2 = new HashMap(2);
        map2.put("event_tag", this.r);
        if (!TextUtils.isEmpty(this.up)) {
            map2.put("dpa_tag", this.up);
        }
        if ((com.bytedance.sdk.openadsdk.core.live.xt.j().j(this.cw, this.xt, map2) & 255) == 0) {
            return true;
        }
        com.bytedance.sdk.openadsdk.core.g.j.j.j jVar = this.j;
        return jVar != null && jVar.j(map);
    }

    public void xt(Map<String, Object> map) {
        this.tl = map;
    }

    private void xt() {
        n nVar = this.xt;
        if (nVar != null) {
            this.m = nVar.ww();
        } else {
            this.m = -1;
        }
    }

    public void xt(int i) {
        this.m = i;
    }

    private boolean j() {
        if (this.m < 2) {
            return false;
        }
        HashMap map = new HashMap(2);
        if (j(this.m)) {
            map.put("live_saas_param_interaction_type", Integer.valueOf(this.m));
        }
        map.put("event_tag", this.r);
        String str = this.up;
        if (str != null) {
            map.put("dpa_tag", str);
        }
        if (this.tl == null) {
            this.tl = new HashMap();
        }
        com.bytedance.sdk.openadsdk.core.live.xt.j().j(this.ae, this.xt.yx(), map, this.tl);
        int iJ = com.bytedance.sdk.openadsdk.core.live.xt.j().j(this.cw, this.xt, map);
        int i = iJ & 255;
        int i2 = (iJ & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        if (i2 > 0) {
            this.tl.put("click_saas_action", Integer.valueOf(i2));
        }
        return i == 0;
    }

    public void j(View view) {
        this.ae = view;
    }
}
