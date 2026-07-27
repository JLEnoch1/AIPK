package com.bytedance.sdk.openadsdk.core.ugeno.component.interact;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.av;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xt {
    protected cw cw;
    protected final n j;
    protected boolean r = false;
    private EasyPlayableContainer up;
    protected j xt;

    public xt(n nVar, j jVar, cw cwVar) {
        this.j = nVar;
        this.xt = jVar;
        this.cw = cwVar;
    }

    protected abstract int j();

    public abstract boolean j(int i, int i2);

    public abstract ae xt();

    protected void j(final ViewGroup viewGroup, final View view, final View view2, final boolean z, final boolean z2, final float[] fArr, final com.bytedance.sdk.openadsdk.core.f.xt xtVar) {
        final HashMap map = new HashMap();
        map.put("render_type", Integer.valueOf(j()));
        if (viewGroup != null && view != null && view2 != null) {
            view.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.xt.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!xt.this.j(view.getWidth(), view.getHeight())) {
                        map.put("view_width", Integer.valueOf(view.getWidth()));
                        map.put("view_height", Integer.valueOf(view.getHeight()));
                        map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 103);
                        xt.this.cw.j(false, (Map<String, Object>) map);
                        return;
                    }
                    boolean[] zArr = {true};
                    av avVarJ = xt.this.j(zArr, fArr, xtVar, view.getWidth(), view.getHeight());
                    if (!zArr[0]) {
                        xt.this.j(xtVar);
                        return;
                    }
                    xt xtVar2 = xt.this;
                    xtVar2.cw.xt(xtVar2.j());
                    if (view2.getParent() != null) {
                        ((ViewGroup) view2.getParent()).removeView(view2);
                    }
                    xt.this.up = new EasyPlayableContainer(v.getContext(), xt.this.xt(), avVarJ, xt.this.j);
                    xt.this.up.setTag("easy_pfwv");
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
                    layoutParams.gravity = 17;
                    xt.this.up.addView(view2, layoutParams);
                    map.put("container_name", viewGroup.getClass().getName());
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationInWindow(iArr2);
                    ViewGroup viewGroup2 = viewGroup;
                    if (viewGroup2 instanceof RelativeLayout) {
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(view.getWidth(), view.getHeight());
                        layoutParams2.setMargins(iArr[0] - iArr2[0], iArr[1] - iArr2[1], 0, 0);
                        xt.this.up.setLayoutParams(layoutParams2);
                        viewGroup.addView(xt.this.up);
                        if (!z) {
                            viewGroup.setClipChildren(false);
                        }
                        if (!z2) {
                            xt.this.cw.j(true, (Map<String, Object>) map);
                            xt.this.j(xtVar, avVarJ);
                            return;
                        }
                        map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 105);
                    } else if (viewGroup2 instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
                        layoutParams3.setMargins(iArr[0] - iArr2[0], iArr[1] - iArr2[1], 0, 0);
                        xt.this.up.setLayoutParams(layoutParams3);
                        viewGroup.addView(xt.this.up);
                        if (!z) {
                            viewGroup.setClipChildren(false);
                        }
                        if (!z2) {
                            xt.this.cw.j(true, (Map<String, Object>) map);
                            xt.this.j(xtVar, avVarJ);
                            return;
                        }
                        map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 105);
                    }
                    xt.this.cw.j(false, (Map<String, Object>) map);
                }
            });
        } else {
            map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 102);
            this.cw.j(false, (Map<String, Object>) map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public av j(boolean[] zArr, float[] fArr, com.bytedance.sdk.openadsdk.core.f.xt xtVar, float f, float f2) {
        av avVarJ = xtVar != null ? av.j(xtVar.xt()) : null;
        if (fArr == null) {
            if (avVarJ == null) {
                return new av(0.0d, 0.0d, ed.r(v.getContext(), f), ed.r(v.getContext(), f2));
            }
            return avVarJ;
        }
        final av avVarJ2 = j(fArr, f, f2);
        if (avVarJ == null) {
            return avVarJ2;
        }
        double dJ = av.j(avVarJ, avVarJ2);
        final double d = avVarJ2.cw * avVarJ2.r;
        final double d2 = avVarJ.cw * avVarJ.r;
        final av avVarXt = av.xt(avVarJ, avVarJ2);
        final double d3 = avVarXt != null ? avVarXt.cw * avVarXt.r : 0.0d;
        if (xtVar != null) {
            xtVar.j(new com.bytedance.sdk.openadsdk.core.f.cw() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.xt.2
                @Override // com.bytedance.sdk.openadsdk.core.f.cw
                public JSONObject getActualRectJson() {
                    return av.j(avVarJ2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.f.cw
                public double getExceedAreaRate() {
                    double d4 = d2;
                    if (d4 <= 0.0d) {
                        return 1.0d;
                    }
                    if (d <= 0.0d) {
                        return -1.0d;
                    }
                    return (d3 - d4) / d4;
                }

                @Override // com.bytedance.sdk.openadsdk.core.f.cw
                public JSONObject getMaxRectJson() {
                    return av.j(avVarXt);
                }
            });
        }
        if (d2 <= 0.0d) {
            zArr[0] = false;
            return null;
        }
        if (d <= 0.0d) {
            zArr[0] = false;
            return null;
        }
        double d4 = dJ / d;
        boolean z = d4 >= 0.8d;
        com.bytedance.sdk.component.utils.vl.j("xeasy", "A:" + d2 + " B:" + d + " o:" + dJ + " R:" + d4);
        if (z) {
            return avVarXt;
        }
        zArr[0] = false;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.f.xt xtVar, av avVar) {
        if (xtVar != null) {
            xtVar.j(true, av.j(avVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.f.xt xtVar) {
        if (xtVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 1);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.vl.xt("xeasy", e.getMessage());
            }
            xtVar.j(false, jSONObject);
        }
    }

    private av j(float[] fArr, float f, float f2) {
        int iR = ed.r(v.getContext(), f);
        int iR2 = ed.r(v.getContext(), f2);
        float f3 = fArr[1];
        float f4 = fArr[0];
        float f5 = (iR - f3) - fArr[3];
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        return new av(f3, f4, f5, (iR2 - f4) - fArr[2] >= 0.0f ? r15 : 0.0f);
    }
}
