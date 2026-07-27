package com.bytedance.adsdk.ugeno.cw;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private List<C0197j> cw;
    private String j;
    private String m;
    private long r;
    private long up;
    private float xt;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.cw.j$j, reason: collision with other inner class name */
    public static class C0197j {
        private float ae;
        private String cw;
        private String g;
        private long j;
        private float m;
        private String oq;
        private long r;
        private float[] tl;
        private String up;
        private float xt;

        public float[] ae() {
            return this.tl;
        }

        public String cw() {
            return this.cw;
        }

        public String g() {
            return this.oq;
        }

        public String getType() {
            return this.up;
        }

        public long j() {
            return this.j;
        }

        public float m() {
            return this.ae;
        }

        public long r() {
            return this.r;
        }

        public String tl() {
            return this.g;
        }

        public float up() {
            return this.m;
        }

        public float xt() {
            return this.xt;
        }

        public void cw(float f) {
            this.ae = f;
        }

        public void j(long j) {
            this.j = j;
        }

        public void r(String str) {
            this.g = str;
        }

        public void xt(long j) {
            this.r = j;
        }

        public void cw(String str) {
            this.oq = str;
        }

        public void j(float f) {
            this.xt = f;
        }

        public void xt(String str) {
            this.up = str;
        }

        public void j(String str) {
            this.cw = str;
        }

        public void xt(float f) {
            this.m = f;
        }

        public void j(float[] fArr) {
            this.tl = fArr;
        }

        public static C0197j j(JSONObject jSONObject, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
            if (jSONObject == null) {
                return null;
            }
            C0197j c0197j = new C0197j();
            c0197j.j(jSONObject.optLong("duration"));
            String strOptString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", strOptString)) {
                c0197j.j(-1.0f);
            } else {
                try {
                    c0197j.j(Float.parseFloat(strOptString));
                } catch (NumberFormatException unused) {
                    c0197j.j(0.0f);
                }
            }
            c0197j.j(jSONObject.optString("loopMode"));
            c0197j.xt(jSONObject.optString("type"));
            if (TextUtils.equals(c0197j.getType(), "ripple")) {
                c0197j.cw(jSONObject.optString("rippleColor"));
            }
            View viewG = cwVar.g();
            Context context = viewG != null ? viewG.getContext() : null;
            if (TextUtils.equals(c0197j.getType(), "backgroundColor")) {
                String strJ = com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("valueTo"), cwVar.oq());
                int iJ = com.bytedance.adsdk.ugeno.m.j.j(jSONObject.optString("valueFrom"));
                int iJ2 = com.bytedance.adsdk.ugeno.m.j.j(strJ);
                c0197j.xt(iJ);
                c0197j.cw(iJ2);
            } else if ((TextUtils.equals(c0197j.getType(), "translateX") || TextUtils.equals(c0197j.getType(), "translateY")) && context != null) {
                try {
                    float fJ = com.bytedance.adsdk.ugeno.m.tl.j(context, (float) jSONObject.optDouble("valueFrom"));
                    float fJ2 = com.bytedance.adsdk.ugeno.m.tl.j(context, (float) jSONObject.optDouble("valueTo"));
                    c0197j.xt(fJ);
                    c0197j.cw(fJ2);
                } catch (Exception unused2) {
                    com.bytedance.sdk.component.utils.vl.r("animation", "animation ");
                }
            } else {
                c0197j.xt((float) jSONObject.optDouble("valueFrom"));
                c0197j.cw((float) jSONObject.optDouble("valueTo"));
            }
            c0197j.r(jSONObject.optString("interpolator"));
            c0197j.xt(com.bytedance.adsdk.ugeno.m.cw.j(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("startDelay"), cwVar.oq()), 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int i = 0;
                if ((TextUtils.equals(c0197j.getType(), "translateX") || TextUtils.equals(c0197j.getType(), "translateY")) && context != null) {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = com.bytedance.adsdk.ugeno.m.tl.j(context, (float) j.j(jSONArrayOptJSONArray.optString(i), cwVar.oq()));
                        i++;
                    }
                } else {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = (float) j.j(jSONArrayOptJSONArray.optString(i), cwVar.oq());
                        i++;
                    }
                }
                c0197j.j(fArr);
            }
            return c0197j;
        }
    }

    public List<C0197j> cw() {
        return this.cw;
    }

    public String j() {
        return this.j;
    }

    public String m() {
        return this.m;
    }

    public long r() {
        return this.r;
    }

    public long up() {
        return this.up;
    }

    public float xt() {
        return this.xt;
    }

    public void j(String str) {
        this.j = str;
    }

    public void xt(long j) {
        this.up = j;
    }

    public void j(float f) {
        this.xt = f;
    }

    public void xt(String str) {
        this.m = str;
    }

    public void j(List<C0197j> list) {
        this.cw = list;
    }

    public void j(long j) {
        this.r = j;
    }

    public static j j(String str, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return j(new JSONObject(str), cwVar);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    public static j j(JSONObject jSONObject, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        return j(jSONObject, null, cwVar);
    }

    public static j j(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        if (jSONObject == null) {
            return null;
        }
        j jVar = new j();
        jVar.j(jSONObject.optString("ordering"));
        String strOptString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", strOptString)) {
            jVar.j(-1.0f);
        } else {
            try {
                jVar.j(Float.parseFloat(strOptString));
            } catch (NumberFormatException unused) {
                jVar.j(0.0f);
            }
        }
        jVar.j(jSONObject.optLong("duration", 0L));
        jVar.xt(com.bytedance.adsdk.ugeno.m.cw.j(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("startDelay"), cwVar.oq()), 0L));
        jVar.xt(jSONObject.optString("loopMode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animators");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.m.xt.j(jSONObject2, jSONObjectOptJSONObject);
                }
                arrayList.add(C0197j.j(jSONObjectOptJSONObject, cwVar));
            }
            jVar.j(arrayList);
        }
        return jVar;
    }

    public static double j(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.m.cw.j(com.bytedance.adsdk.ugeno.r.xt.j((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
