package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.adsdk.ugeno.cw.f;
import com.bytedance.sdk.component.adexpress.xt.ws;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.kt;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.express.xt;
import com.bytedance.sdk.openadsdk.core.ugeno.oq;
import com.bytedance.sdk.openadsdk.core.v;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class UGenVideoOrImgPanelView extends NativeExpressView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8177a;
    private final AtomicBoolean ch;
    private final NativeVideoTsView cw;
    private View f;
    private final n j;
    private final View r;
    private volatile boolean s;
    private final j tj;
    private final CopyOnWriteArrayList<Message> up;
    private ViewGroup v;
    private final Context x;
    private com.bytedance.sdk.openadsdk.core.ugeno.express.r xt;

    static class j extends Handler {
        UGenVideoOrImgPanelView j;

        /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void handleMessage(android.os.Message r3) {
            /*
                r2 = this;
                super.handleMessage(r3)
                com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView r0 = r2.j
                if (r0 != 0) goto L8
                return
            L8:
                boolean r0 = com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.up(r0)
                if (r0 == 0) goto Lf
                return
            Lf:
                if (r3 != 0) goto L12
                return
            L12:
                java.lang.Object r0 = r3.obj
                boolean r1 = r0 instanceof java.lang.ref.WeakReference
                if (r1 == 0) goto L25
                java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
                java.lang.Object r0 = r0.get()
                boolean r1 = r0 instanceof android.view.View
                if (r1 == 0) goto L25
                android.view.View r0 = (android.view.View) r0
                goto L26
            L25:
                r0 = 0
            L26:
                if (r0 != 0) goto L29
                return
            L29:
                int r3 = r3.what
                if (r3 == 0) goto L37
                r1 = 2
                if (r3 == r1) goto L31
                goto L36
            L31:
                com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView r3 = r2.j
                com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.cw(r3, r0)
            L36:
                return
            L37:
                com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView r3 = r2.j
                com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.xt(r3, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.j.handleMessage(android.os.Message):void");
        }

        public void j(UGenVideoOrImgPanelView uGenVideoOrImgPanelView) {
            this.j = uGenVideoOrImgPanelView;
        }

        private j(Looper looper) {
            super(looper);
        }
    }

    public UGenVideoOrImgPanelView(Context context, n nVar, NativeVideoTsView nativeVideoTsView, View view, ViewGroup viewGroup, String str, boolean z) {
        super(context, nVar, new com.bytedance.sdk.openadsdk.i.cw.cw.xt(new SparseArray()), str);
        this.up = new CopyOnWriteArrayList<>();
        j jVar = new j(Looper.getMainLooper());
        this.tj = jVar;
        this.ch = new AtomicBoolean(true);
        this.s = false;
        this.f8177a = false;
        this.x = context;
        this.j = nVar;
        this.cw = nativeVideoTsView;
        this.r = view;
        this.v = viewGroup;
        jVar.j(this);
        this.f8177a = z;
        ws();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public void jy() {
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.8
            @Override // java.lang.Runnable
            public void run() {
                UGenVideoOrImgPanelView.this.s = true;
                if (UGenVideoOrImgPanelView.this.f != null) {
                    ViewParent parent = UGenVideoOrImgPanelView.this.f.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(UGenVideoOrImgPanelView.this.f);
                    }
                }
                UGenVideoOrImgPanelView.super.jy();
                if (UGenVideoOrImgPanelView.this.xt != null) {
                    UGenVideoOrImgPanelView.this.xt.qv();
                }
            }
        });
    }

    public void setAdSlot(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        this.tl = xtVar;
    }

    public void ws() {
        n nVar;
        JSONObject jSONObjectLx;
        JSONArray jSONArrayOptJSONArray;
        if (this.ch.getAndSet(false) && (nVar = this.j) != null) {
            if ((this.cw == null && this.r == null) || nVar.ve() == 166 || (jSONObjectLx = this.j.lx()) == null || (jSONArrayOptJSONArray = jSONObjectLx.optJSONArray("components")) == null) {
                return;
            }
            this.mi = v.xt().r(uf.g(this.j));
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                final int iOptInt = jSONObjectOptJSONObject.optInt("render_sequence");
                final int iOptInt2 = jSONObjectOptJSONObject.optInt("displayAreaAndroid");
                String strOptString = jSONObjectOptJSONObject.optString("ugen_md5");
                String strOptString2 = jSONObjectOptJSONObject.optString("ugen_url");
                final String strOptString3 = jSONObjectOptJSONObject.optString("ugen_id");
                JSONObject jSONObjectXt = oq.xt(strOptString, strOptString2);
                if (jSONObjectXt == null || jSONObjectXt.length() <= 0) {
                    oq.j(strOptString, strOptString2, new com.bytedance.sdk.openadsdk.core.ugeno.cw() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.1
                        @Override // com.bytedance.sdk.openadsdk.core.ugeno.cw
                        public void j(String str) {
                            try {
                                UGenVideoOrImgPanelView.this.j(new JSONObject(str), iOptInt2, strOptString3, iOptInt);
                            } catch (Throwable th) {
                                vl.j(th);
                            }
                        }
                    });
                } else {
                    j(jSONObjectXt, iOptInt2, strOptString3, iOptInt);
                }
            }
        }
    }

    private void cw(final int i, final String str) {
        this.xt.j(new com.bytedance.sdk.component.adexpress.xt.ae() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.4
            @Override // com.bytedance.sdk.component.adexpress.xt.ae
            public void j(View view, ws wsVar) {
                View childAt;
                if ((UGenVideoOrImgPanelView.this.cw == null && UGenVideoOrImgPanelView.this.r == null) || view == null) {
                    return;
                }
                UGenVideoOrImgPanelView.this.f = view;
                boolean zJ = UGenVideoOrImgPanelView.this.j(view, i);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (viewGroup.getChildCount() > 0 && (childAt = viewGroup.getChildAt(0)) != null && childAt.getVisibility() == 8) {
                        HashMap map = new HashMap();
                        map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 105);
                        map.put("render_type", 1);
                        com.bytedance.sdk.openadsdk.core.ugeno.component.interact.oq.j(UGenVideoOrImgPanelView.this.j, false, str, 3, (Map<String, Object>) map);
                        return;
                    }
                }
                com.bytedance.sdk.openadsdk.core.ugeno.component.interact.oq.j(UGenVideoOrImgPanelView.this.j, zJ, str, 3, (Map<String, Object>) null);
            }

            @Override // com.bytedance.sdk.component.adexpress.xt.ae
            public void j(int i2, String str2) {
                HashMap map = new HashMap();
                map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(i2));
                map.put("error_msg", str2);
                map.put("render_type", 1);
                com.bytedance.sdk.openadsdk.core.ugeno.component.interact.oq.j(UGenVideoOrImgPanelView.this.j, false, str, 3, (Map<String, Object>) map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean xt(final View view) {
        ViewGroup viewGroup = this.v;
        if (viewGroup == null || view == null || this.cw == null) {
            return false;
        }
        viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.6
            @Override // java.lang.Runnable
            public void run() {
                view.setLayoutParams(new ViewGroup.LayoutParams(UGenVideoOrImgPanelView.this.v.getWidth(), UGenVideoOrImgPanelView.this.v.getHeight()));
                view.setVisibility(0);
                UGenVideoOrImgPanelView.this.cw.removeView(view);
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(view);
                }
                UGenVideoOrImgPanelView.this.cw.addView(view);
                UGenVideoOrImgPanelView.this.v.getGlobalVisibleRect(new Rect());
                UGenVideoOrImgPanelView.this.cw.getGlobalVisibleRect(new Rect());
                view.setTranslationY(r2.top - r3.top);
                for (ViewParent parent2 = UGenVideoOrImgPanelView.this.cw.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                    if (parent2 instanceof ViewGroup) {
                        ((ViewGroup) parent2).setClipChildren(false);
                        if (parent2.hashCode() == UGenVideoOrImgPanelView.this.v.hashCode()) {
                            return;
                        }
                    }
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cw(final View view) {
        if (view == null) {
            return false;
        }
        ViewGroup viewGroup = this.v;
        if (!(viewGroup instanceof FrameLayout) && !(viewGroup instanceof RelativeLayout)) {
            return false;
        }
        viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.7
            @Override // java.lang.Runnable
            public void run() {
                view.setLayoutParams(new ViewGroup.LayoutParams(UGenVideoOrImgPanelView.this.v.getWidth(), UGenVideoOrImgPanelView.this.v.getHeight()));
                view.setVisibility(0);
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(view);
                }
                UGenVideoOrImgPanelView.this.v.removeView(view);
                UGenVideoOrImgPanelView.this.v.addView(view);
            }
        });
        return true;
    }

    public static boolean j(n nVar) {
        JSONObject jSONObjectLx;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        return (nVar == null || (jSONObjectLx = nVar.lx()) == null || (jSONArrayOptJSONArray = jSONObjectLx.optJSONArray("components")) == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || TextUtils.isEmpty(jSONObjectOptJSONObject.optString("ugen_url"))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final JSONObject jSONObject, final int i, final String str, final int i2) {
        if (jSONObject == null) {
            return;
        }
        NativeVideoTsView nativeVideoTsView = this.cw;
        if (nativeVideoTsView != null) {
            nativeVideoTsView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.2
                @Override // java.lang.Runnable
                public void run() {
                    UGenVideoOrImgPanelView uGenVideoOrImgPanelView = UGenVideoOrImgPanelView.this;
                    uGenVideoOrImgPanelView.j(uGenVideoOrImgPanelView.cw, jSONObject, i, str, i2);
                }
            });
            return;
        }
        View view = this.r;
        if (view != null) {
            view.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.3
                @Override // java.lang.Runnable
                public void run() {
                    if (i == 0) {
                        UGenVideoOrImgPanelView uGenVideoOrImgPanelView = UGenVideoOrImgPanelView.this;
                        uGenVideoOrImgPanelView.j(uGenVideoOrImgPanelView.v, jSONObject, i, str, i2);
                    } else {
                        UGenVideoOrImgPanelView uGenVideoOrImgPanelView2 = UGenVideoOrImgPanelView.this;
                        uGenVideoOrImgPanelView2.j(uGenVideoOrImgPanelView2.r, jSONObject, i, str, i2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(View view, JSONObject jSONObject, int i, String str, int i2) {
        if (i2 == 3) {
            jSONObject = com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(this.j, com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(view), jSONObject, this.f8177a);
        }
        JSONObject jSONObjectJ = oq.j(this.j, view, this.f8177a);
        if (jSONObjectJ != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObjectJ.put("ugen_id", str);
            } catch (JSONException unused) {
            }
        }
        xt.j jVar = new xt.j();
        jVar.up(jSONObjectJ);
        jVar.j(jSONObject);
        jVar.j((f) new kt());
        jVar.xt(view.getHeight());
        jVar.j(view.getWidth());
        jVar.j(com.bytedance.sdk.openadsdk.core.oq.i().up());
        jVar.oq(this.j.ae());
        com.bytedance.sdk.openadsdk.core.ugeno.express.xt xtVarJ = jVar.j();
        if (i2 == 3) {
            this.xt = new com.bytedance.sdk.openadsdk.core.ugeno.express.m(this.x, this.j, xtVarJ, this.v);
        } else {
            this.xt = new com.bytedance.sdk.openadsdk.core.ugeno.express.r(this.x, this.j, xtVarJ, this.v);
        }
        this.xt.j(this);
        cw(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(View view, int i) {
        boolean zCw = false;
        if (this.s) {
            return false;
        }
        if (i != 0) {
            if (i != 2) {
                if (this.cw != null) {
                    if (view.getParent() != null) {
                        ((ViewGroup) view.getParent()).removeView(view);
                    }
                    view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    view.setVisibility(0);
                    this.cw.addView(view);
                    zCw = true;
                } else if (this.r != null) {
                    zCw = j(view);
                }
            } else if (this.v != null) {
                zCw = xt(view);
            } else {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.obj = new WeakReference(view);
                this.up.add(messageObtain);
                zCw = true;
            }
        } else if (this.v != null) {
            zCw = cw(view);
        } else {
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 0;
            messageObtain2.obj = new WeakReference(view);
            this.up.add(messageObtain2);
            zCw = true;
        }
        if (this.r == null) {
            view.bringToFront();
            j(this.mi);
        }
        return zCw;
    }

    private boolean j(final View view) {
        if (view == null) {
            return false;
        }
        ViewGroup viewGroup = this.v;
        if (!(viewGroup instanceof FrameLayout) && !(viewGroup instanceof RelativeLayout)) {
            return false;
        }
        this.r.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView.5
            @Override // java.lang.Runnable
            public void run() {
                int[] iArr = new int[2];
                UGenVideoOrImgPanelView.this.r.getLocationInWindow(iArr);
                int[] iArr2 = new int[2];
                UGenVideoOrImgPanelView.this.v.getLocationInWindow(iArr2);
                if (view.getParent() != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
                if (UGenVideoOrImgPanelView.this.v instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(UGenVideoOrImgPanelView.this.r.getWidth(), UGenVideoOrImgPanelView.this.r.getHeight());
                    layoutParams.setMargins(iArr[0] - iArr2[0], iArr[1] - iArr2[1], 0, 0);
                    view.setVisibility(0);
                    UGenVideoOrImgPanelView.this.v.addView(view, layoutParams);
                }
                if (UGenVideoOrImgPanelView.this.v instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(UGenVideoOrImgPanelView.this.r.getWidth(), UGenVideoOrImgPanelView.this.r.getHeight());
                    layoutParams2.setMargins(iArr[0] - iArr2[0], iArr[1] - iArr2[1], 0, 0);
                    view.setVisibility(0);
                    UGenVideoOrImgPanelView.this.v.addView(view, layoutParams2);
                }
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.xt.tl
    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
        super.j(view, i, cwVar);
        View view2 = this.cw;
        if (view2 == null) {
            view2 = this.r;
        }
        com.bytedance.sdk.openadsdk.core.ugeno.component.interact.oq.j(this.j, com.bytedance.sdk.openadsdk.core.ugeno.component.interact.oq.j(view2, cwVar), com.bytedance.sdk.openadsdk.core.ugeno.component.interact.oq.j(cwVar), 3, (JSONObject) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.xt.tl
    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar, int i2) {
        super.j(view, i, cwVar, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(boolean z) {
        NativeVideoTsView nativeVideoTsView = this.cw;
        if (nativeVideoTsView == null) {
            return;
        }
        this.mi = z;
        nativeVideoTsView.xt(z, true);
        com.bykv.vk.openvk.component.video.api.r.cw nativeVideoController = this.cw.getNativeVideoController();
        if (nativeVideoController != null) {
            nativeVideoController.xt(z);
        }
        com.bytedance.sdk.openadsdk.core.ugeno.express.r rVar = this.xt;
        if (rVar == null) {
            return;
        }
        rVar.setSoundMute(z);
    }
}
