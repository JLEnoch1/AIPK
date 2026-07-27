package com.bytedance.sdk.openadsdk.up;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.adsdk.ugeno.cw.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.tj.a;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.w;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView;
import com.bytedance.sdk.openadsdk.l.ae;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import com.bytedance.sdk.openadsdk.upie.j;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static boolean ae(n nVar) {
        int[] iArrUp;
        if (nVar == null || (iArrUp = ln.up(nVar)) == null || iArrUp.length < 2) {
            return true;
        }
        int i = iArrUp[0];
        int i2 = iArrUp[1];
        int iR = ln.r(nVar);
        int iCw = ln.cw(nVar);
        return (i >= i2 && iR >= iCw) || (i <= i2 && iR <= iCw);
    }

    public static boolean cw(n nVar) {
        return nVar != null && nVar.to() == 16;
    }

    public static com.bytedance.sdk.openadsdk.upie.j g(n nVar) {
        if (!r(nVar) && !j(nVar)) {
            return new j.C0383j().cw(vl(nVar)).j();
        }
        j.C0383j c0383jQv = qv(nVar);
        JSONObject jSONObjectTv = nVar.tv();
        if (jSONObjectTv != null) {
            try {
                jSONObjectTv.put("os", "android");
            } catch (JSONException unused) {
            }
        }
        c0383jQv.j(jSONObjectTv);
        return c0383jQv.j();
    }

    public static boolean j(n nVar) {
        return xt(nVar) || cw(nVar);
    }

    public static boolean m(n nVar) {
        return nVar != null && nVar.to() == 18;
    }

    public static com.bytedance.sdk.openadsdk.upie.image.lottie.j oq(final n nVar) {
        if (nVar == null) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.upie.image.lottie.j() { // from class: com.bytedance.sdk.openadsdk.up.j.2
            @Override // com.bytedance.sdk.openadsdk.upie.image.lottie.j
            public void j(Map<String, Object> map) {
                ws.j().j(nVar, map.get("duration"));
            }

            @Override // com.bytedance.sdk.openadsdk.upie.image.lottie.j
            public void j(int i, String str) {
                ws.j().j(nVar, i, str);
            }
        };
    }

    private static j.C0383j qv(n nVar) {
        int[] iArrUp = ln.up(nVar);
        w wVarAv = nVar.av();
        String strCw = wVarAv != null ? wVarAv.cw() : null;
        j.C0383j c0383j = new j.C0383j();
        if (TextUtils.isEmpty(strCw)) {
            strCw = "";
        }
        j.C0383j c0383jXt = c0383j.j(strCw).j((iArrUp == null || iArrUp.length < 2) ? 1280 : iArrUp[0]).xt((iArrUp == null || iArrUp.length < 2) ? 720 : iArrUp[1]);
        if (xt(nVar)) {
            com.bykv.vk.openvk.component.video.api.cw.j jVarAv = ln.av(nVar);
            c0383jXt.cw(vl(nVar)).xt(jVarAv != null ? jVarAv.up() : "").j(((long) ln.m(nVar)) * 1000);
        }
        if (r(nVar)) {
            c0383jXt.cw(vl(nVar));
        }
        return c0383jXt;
    }

    public static boolean r(n nVar) {
        return up(nVar) || m(nVar);
    }

    public static boolean tl(n nVar) {
        if (nVar != null && !n.xt(nVar)) {
            if (r(nVar)) {
                return true;
            }
            if (!v.xt().xj() && (a.j(nVar) || a.xt(nVar) || UGenVideoOrImgPanelView.j(nVar))) {
                return true;
            }
        }
        return false;
    }

    public static boolean up(n nVar) {
        return nVar != null && nVar.to() == 17;
    }

    private static String vl(n nVar) {
        List<h> listFp;
        if (nVar == null || (listFp = nVar.fp()) == null || listFp.size() <= 0) {
            return null;
        }
        return listFp.get(0).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(ImageView imageView, UpieImageView upieImageView) {
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent = imageView.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int i = 0;
            while (true) {
                if (i >= viewGroup.getChildCount()) {
                    i = -1;
                    break;
                } else if (imageView == viewGroup.getChildAt(i)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(imageView.getWidth(), imageView.getHeight());
                    layoutParams2.gravity = 17;
                    layoutParams = layoutParams2;
                } else if (viewGroup instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(imageView.getWidth(), imageView.getHeight());
                    layoutParams3.addRule(13);
                    layoutParams = layoutParams3;
                } else if (viewGroup instanceof LinearLayout) {
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(imageView.getWidth(), imageView.getHeight());
                    layoutParams4.gravity = 17;
                    layoutParams = layoutParams4;
                } else {
                    layoutParams = new ViewGroup.LayoutParams(imageView.getWidth(), imageView.getHeight());
                }
                viewGroup.addView(upieImageView, i, layoutParams);
                viewGroup.removeView(imageView);
            }
        }
    }

    public static com.bytedance.sdk.openadsdk.upie.j j(n nVar, JSONObject jSONObject) {
        j.C0383j c0383jQv = qv(nVar);
        if (jSONObject != null) {
            try {
                jSONObject.put("os", "android");
            } catch (JSONException unused) {
            }
        }
        c0383jQv.j(jSONObject);
        return c0383jQv.j();
    }

    public static boolean xt(n nVar) {
        return nVar != null && nVar.to() == 15;
    }

    public static void j(JSONObject jSONObject, n nVar) {
        if (jSONObject != null) {
            if (j(nVar) || r(nVar)) {
                try {
                    jSONObject.put("dynamic_join_type", nVar.to());
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        }
    }

    public static void j(boolean z, g.j jVar) {
        JSONObject jSONObjectR;
        if (jVar == null || (jSONObjectR = jVar.r()) == null || !TextUtils.equals("${image[0].url}", jSONObjectR.optString(MapBundleKey.MapObjKey.OBJ_SRC))) {
            return;
        }
        try {
            if (z) {
                jSONObjectR.put("type", "UpieImage");
            } else {
                jSONObjectR.put("name", "UpieImage");
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        jVar.j("UpieImage");
    }

    public static void j(final ImageView imageView, final UpieImageView upieImageView) {
        ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.up.j.1
            @Override // java.lang.Runnable
            public void run() {
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.up.j.1.1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        int width = imageView.getWidth();
                        int height = imageView.getHeight();
                        if (width <= 90 || height <= 90) {
                            return;
                        }
                        imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        j.cw(imageView, upieImageView);
                    }
                };
                imageView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
                imageView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.up.j.1.2
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view) {
                        ImageView imageView2 = imageView;
                        if (imageView2 == view) {
                            imageView2.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
                        }
                    }
                });
            }
        });
    }
}
