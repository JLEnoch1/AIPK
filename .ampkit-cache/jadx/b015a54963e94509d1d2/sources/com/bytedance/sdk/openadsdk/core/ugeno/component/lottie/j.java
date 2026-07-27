package com.bytedance.sdk.openadsdk.core.ugeno.component.lottie;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.kt;
import com.bytedance.adsdk.lottie.r;
import com.bytedance.adsdk.lottie.tj;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.j;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.xt.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.ugeno.oq;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends xt {
    private View px;
    private boolean qe;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.j$5, reason: invalid class name */
    class AnonymousClass5 implements r {
        AnonymousClass5() {
        }

        @Override // com.bytedance.adsdk.lottie.r
        public Bitmap j(final g gVar) {
            final String strJ;
            if (gVar == null) {
                return null;
            }
            String strJy = gVar.jy();
            String strVl = gVar.vl();
            String strR = gVar.r();
            if (!TextUtils.isEmpty(strR) && strR.startsWith("${") && "image:".equals(strJy)) {
                strJ = com.bytedance.adsdk.ugeno.r.xt.j(strR, ((cw) j.this).r);
            } else if (!TextUtils.isEmpty(strJy) && TextUtils.isEmpty(strVl)) {
                strJ = com.bytedance.adsdk.ugeno.r.xt.j(strJy, ((cw) j.this).r);
            } else if (!TextUtils.isEmpty(strVl) && TextUtils.isEmpty(strJy)) {
                strJ = com.bytedance.adsdk.ugeno.r.xt.j(strVl, ((cw) j.this).r);
            } else if (TextUtils.isEmpty(strVl) || TextUtils.isEmpty(strJy)) {
                strJ = null;
            } else {
                strJ = com.bytedance.adsdk.ugeno.r.xt.j(strJy, ((cw) j.this).r) + com.bytedance.adsdk.ugeno.r.xt.j(strVl, ((cw) j.this).r);
            }
            if (TextUtils.isEmpty(strJ)) {
                return null;
            }
            Bitmap bitmap = ((xt) j.this).ll.get(strJ);
            if (bitmap != null) {
                return bitmap;
            }
            com.bytedance.adsdk.ugeno.r.j().xt().j(((cw) j.this).g, strJ, new j.InterfaceC0198j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.j.5.1
                @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
                public void j(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, gVar.j(), gVar.xt(), false);
                        ((xt) j.this).ll.put(strJ, bitmapCreateScaledBitmap);
                        tl.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.j.5.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((UgenLottieView) ((cw) j.this).up).j(gVar.qv(), bitmapCreateScaledBitmap);
                            }
                        });
                    }
                }
            });
            return ((xt) j.this).ll.get(strJ);
        }
    }

    public j(Context context) {
        super(context);
        this.qe = false;
    }

    private void qb() {
        av avVar = new av();
        avVar.j(21);
        avVar.j(this);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lottieEvent", true);
            jSONObject.put("uttieUrl", ((xt) this).j);
            avVar.j(jSONObject);
            this.t.j(avVar, this, this);
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.xt, com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae */
    public UgenLottieView j() {
        UgenLottieView ugenLottieViewJ = super.j();
        ugenLottieViewJ.setTextDelegate(new kt(ugenLottieViewJ) { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.j.1
            @Override // com.bytedance.adsdk.lottie.kt
            public String j(String str) {
                return com.bytedance.adsdk.ugeno.r.xt.j(str, ((cw) j.this).r);
            }
        });
        ugenLottieViewJ.setViewDelegate(new tj() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.j.2
            @Override // com.bytedance.adsdk.lottie.tj
            public View j(String str, Map<String, Object> map) {
                if (!"view:".equals(str) || map == null || map.isEmpty()) {
                    return null;
                }
                if (!j.this.qe) {
                    j.this.qe = true;
                    j.this.j(map);
                }
                return j.this.px;
            }
        });
        ugenLottieViewJ.setLottieClicklistener(new LottieAnimationView.xt() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.j.3
            @Override // com.bytedance.adsdk.lottie.LottieAnimationView.xt
            public void j(String str, JSONArray jSONArray) {
                av avVar = new av();
                avVar.j(1);
                avVar.j(j.this);
                if (jSONArray != null && jSONArray.length() > 0) {
                    j.this.j(avVar, jSONArray);
                }
                if (((cw) j.this).t != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("lottieEvent", true);
                        jSONObject.put("uttieUrl", ((xt) j.this).j);
                        if (TextUtils.equals("CSJCLOSE", str)) {
                            jSONObject.put("type", "close");
                        } else if (TextUtils.equals("clickEvent", str)) {
                            jSONObject.put("type", "clickEvent");
                        }
                        avVar.j(jSONObject);
                        w wVar = ((cw) j.this).t;
                        j jVar = j.this;
                        wVar.j(avVar, jVar, jVar);
                    } catch (JSONException e) {
                        vl.j(e);
                    }
                }
            }
        });
        ugenLottieViewJ.setLottieAnimListener(new LottieAnimationView.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.j.4
            @Override // com.bytedance.adsdk.lottie.LottieAnimationView.j
            public void j(Map<String, Object> map) {
                j.this.j(map, 19);
            }

            @Override // com.bytedance.adsdk.lottie.LottieAnimationView.j
            public void xt(Map<String, Object> map) {
                j.this.j(map, 20);
            }
        });
        return ugenLottieViewJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.xt
    protected void tl() {
        T t = this.up;
        if (t == 0 || ((UgenLottieView) t).getVisibility() != 0) {
            return;
        }
        ((UgenLottieView) this.up).setImageAssetDelegate(new AnonymousClass5());
        ((UgenLottieView) this.up).j();
        qb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Map<String, Object> map, int i) {
        av avVar = new av();
        avVar.j(i);
        avVar.j(this);
        if (map != null) {
            Object obj = map.get("lel");
            if (obj instanceof JSONArray) {
                j(avVar, (JSONArray) obj);
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lottieEvent", true);
            if (map != null) {
                Object obj2 = map.get("duration");
                if (obj2 instanceof Long) {
                    jSONObject.put("duration", obj2);
                    jSONObject.put("uttieUrl", ((xt) this).j);
                }
            }
            avVar.j(jSONObject);
            this.t.j(avVar, this, this);
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(av avVar, JSONArray jSONArray) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("vid");
                    if (!TextUtils.isEmpty(strOptString)) {
                        int iOptInt = jSONObjectOptJSONObject.optInt(LiveConfigKey.HIGH, 0);
                        cw cwVarJ = j(avVar.j(), strOptString);
                        if (cwVarJ != null) {
                            cwVarJ.xt(iOptInt == 0 ? 0 : 8);
                            View viewG = cwVarJ.g();
                            if (viewG instanceof UgenLottieView) {
                                UgenLottieView ugenLottieView = (UgenLottieView) viewG;
                                if (iOptInt == 0) {
                                    ugenLottieView.j();
                                    qb();
                                } else {
                                    ugenLottieView.m();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private cw j(cw cwVar, String str) {
        if (cwVar == null) {
            return null;
        }
        while (cwVar.h() != null) {
            cwVar = cwVar.h();
        }
        return cwVar.r(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Map<String, Object> map) {
        Object obj = map.get("ugen_url");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("ugen_md5");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("ugen_v");
        final String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("ugen_w");
        final int iIntValue = obj4 instanceof Integer ? ((Integer) obj4).intValue() : 0;
        Object obj5 = map.get("ugen_h");
        final int iIntValue2 = obj5 instanceof Integer ? ((Integer) obj5).intValue() : 0;
        if (iIntValue <= 0 || iIntValue2 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return;
        }
        JSONObject jSONObjectXt = oq.xt(str2, str);
        if (jSONObjectXt != null && jSONObjectXt.length() > 0) {
            j(jSONObjectXt, iIntValue, iIntValue2, str3);
        } else {
            oq.j(str2, str, new com.bytedance.sdk.openadsdk.core.ugeno.cw() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.j.6
                @Override // com.bytedance.sdk.openadsdk.core.ugeno.cw
                public void j(String str4) {
                    try {
                        j.this.j(new JSONObject(str4), iIntValue, iIntValue2, str3);
                    } catch (Throwable th) {
                        vl.j(th);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(JSONObject jSONObject, int i, int i2, String str) {
        cw<View> cwVarJ;
        az azVar = new az(this.xt);
        if (str.startsWith("2")) {
            cwVarJ = azVar.j(jSONObject);
            azVar.xt(this.r);
        } else {
            cwVarJ = str.startsWith("3") ? azVar.j(jSONObject, this.r, (JSONObject) null) : null;
        }
        if (cwVarJ != null) {
            this.px = cwVarJ.g();
        }
    }
}
