package com.bytedance.sdk.openadsdk.core.ugeno.component.interact;

import android.view.View;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.x;
import com.taobao.agoo.a.a.b;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oq {
    private static boolean j(int i, int i2, int i3, int i4, float f, float f2) {
        return f >= ((float) i) && f <= ((float) (i3 + i)) && f2 >= ((float) i2) && f2 <= ((float) (i4 + i2));
    }

    public static boolean j(View view, com.bytedance.sdk.component.adexpress.cw cwVar) {
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int width = view.getWidth();
            int height = view.getHeight();
            if (cwVar instanceof x) {
                x xVar = (x) cwVar;
                return j(i, i2, width, height, xVar.j, xVar.xt);
            }
        }
        return false;
    }

    public static String j(com.bytedance.sdk.component.adexpress.cw cwVar) {
        JSONObject jSONObjectJ;
        if (!(cwVar instanceof x) || (jSONObjectJ = ((x) cwVar).j()) == null) {
            return null;
        }
        return jSONObjectJ.optString("ugen_id");
    }

    public static void j(n nVar, boolean z, String str, int i, Map<String, Object> map) {
        JSONObject jSONObjectJ = uf.j(map);
        if (jSONObjectJ == null) {
            jSONObjectJ = new JSONObject();
        }
        try {
            jSONObjectJ.put(b.JSON_SUCCESS, z ? 1 : 0);
            jSONObjectJ.put("style_type", i);
            jSONObjectJ.put(MapBundleKey.MapObjKey.OBJ_STYLE_ID, str);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, "easy_play_show", jSONObjectJ);
    }

    public static void j(n nVar, boolean z, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("area_type", z ? 1 : 2);
            jSONObject.put("style_type", i);
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_STYLE_ID, str);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, "easy_play_click", jSONObject);
    }
}
