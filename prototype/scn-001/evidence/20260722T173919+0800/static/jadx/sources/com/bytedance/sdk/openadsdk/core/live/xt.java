package com.bytedance.sdk.openadsdk.core.live;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.live.j.ae;
import com.bytedance.sdk.openadsdk.core.live.j.r;
import com.bytedance.sdk.openadsdk.core.live.j.up;
import com.bytedance.sdk.openadsdk.core.p.g;
import com.bytedance.sdk.openadsdk.core.tj.c;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private final r j;

    private static final class j {
        private static final xt j = new xt();
    }

    public static final xt j() {
        return j.j;
    }

    public String ae() {
        return this.j.ae();
    }

    public int cw() {
        return this.j.xt();
    }

    public long g() {
        return this.j.cw();
    }

    public int m() {
        return com.bytedance.sdk.openadsdk.core.cw.r.j().cw();
    }

    public void r() {
        this.j.r();
    }

    public JSONObject tl() {
        return this.j.tl();
    }

    public int up() {
        return this.j.up();
    }

    public int xt(Context context, n nVar, Map<String, Object> map) {
        return this.j.xt(context, nVar, map);
    }

    private xt() {
        if (!g.j()) {
            this.j = new com.bytedance.sdk.openadsdk.core.live.j.xt();
            return;
        }
        if (h.up) {
            this.j = new ae();
        } else if (h.m()) {
            this.j = new up();
        } else {
            this.j = new com.bytedance.sdk.openadsdk.core.live.j.xt();
        }
    }

    public int cw(n nVar) {
        if (v.xt().fz()) {
            return this.j.b_(nVar);
        }
        return 0;
    }

    public void j(Function<SparseArray<Object>, Object> function) {
        this.j.j(function);
    }

    public void r(final n nVar) {
        if (nVar == null) {
            return;
        }
        up(nVar);
        if (TextUtils.isEmpty(nVar.re())) {
            return;
        }
        int iCw = com.bytedance.sdk.openadsdk.core.cw.r.j().cw() + 1;
        if (iCw > 100) {
            iCw = 100;
        }
        com.bytedance.sdk.openadsdk.core.cw.r.j().j(iCw);
        final int iCw2 = cw();
        final int iUp = up();
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime();
        if (nVar.ww() == 1 && nVar.li() == 1) {
            com.bytedance.sdk.openadsdk.core.kt.xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.live.xt.1
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ext", nVar.os());
                        jSONObject.put("live_sdk_status", iCw2);
                        jSONObject.put("live_auth_status", iUp);
                        jSONObject.put("app_start_time", jElapsedRealtime);
                        jSONObject.put("is_web", nVar.j());
                    } catch (Throwable unused) {
                    }
                    return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("saas_miss").xt(jSONObject.toString());
                }
            }, "saas_miss", true);
        }
    }

    public void up(n nVar) {
        this.j.r(nVar);
    }

    public boolean xt(n nVar) {
        if (nVar == null || TextUtils.isEmpty(nVar.re())) {
            return false;
        }
        return j(nVar.re(), nVar.ww());
    }

    public int j(Context context, n nVar, Map<String, Object> map) {
        if (context == null || nVar == null) {
            return 5;
        }
        return this.j.j(context, nVar, map);
    }

    public void j(String str, boolean z) {
        this.j.j(str, z);
    }

    public void xt() {
        this.j.j();
    }

    public int j(n nVar, com.bytedance.sdk.openadsdk.core.live.j.cw cwVar, String str) {
        return this.j.j(nVar, cwVar, str);
    }

    public boolean j(n nVar) {
        return this.j.j(nVar);
    }

    public void j(String str, n nVar, long j2) {
        this.j.j(str, nVar, j2);
    }

    public boolean j(String str, int i) {
        return this.j.j(str, i);
    }

    public void j(View view, c cVar, Map<String, Object> map, Map<String, Object> map2) {
        Object tag;
        if (view == null || cVar == null || (tag = view.getTag(TTAdConstant.KEY_CLICK_AREA)) == null || !(tag instanceof Integer)) {
            return;
        }
        int iIntValue = ((Integer) tag).intValue();
        int i = iIntValue & 255;
        int i2 = (iIntValue & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >>> 8;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (i == 101 && !cVar.cw()) {
            i = 102;
        }
        map.put("live_saas_param_interaction_type", Integer.valueOf(i));
        map2.put("click_saas_area", Integer.valueOf(i2));
    }

    public int j(String str) {
        return this.j.j(str);
    }

    public int j(com.bytedance.sdk.openadsdk.core.live.xt.xt xtVar, boolean z) {
        return this.j.j(xtVar, z);
    }

    public void j(com.bytedance.sdk.openadsdk.av.r rVar) {
        this.j.j(rVar);
    }
}
