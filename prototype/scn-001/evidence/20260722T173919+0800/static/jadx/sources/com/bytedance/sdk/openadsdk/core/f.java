package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.utils.f;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.xt.j.cw.cw;
import com.bytedance.sdk.openadsdk.core.xt.j.j.j;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.xt.j f8143a;
    private com.bytedance.sdk.openadsdk.ch.j.xt.j.j ae;
    private com.bytedance.sdk.openadsdk.ch.j.xt.j.j av;
    private View az;
    private volatile com.bytedance.sdk.openadsdk.core.xt.j ch;
    private final Context cw;
    private EmptyView f;
    private com.bytedance.sdk.openadsdk.core.video.nativevideo.j gq;
    private final n j;
    private ViewGroup jy;
    private Activity l;
    private com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae la;
    private String m;
    private com.bytedance.sdk.openadsdk.core.qv.xt.j mi;
    private WeakReference<NativeVideoTsView> p;
    private com.bytedance.sdk.openadsdk.i.cw.xt.jy r;
    private com.bytedance.sdk.openadsdk.core.xt.j s;
    private long tl;
    private View v;
    private com.bytedance.sdk.component.utils.f w;
    private WeakReference<ViewGroup> ws;
    private volatile com.bytedance.sdk.openadsdk.core.xt.xt x;
    private volatile com.bytedance.sdk.openadsdk.core.qv.xt.cw xt;
    private List<View> up = new ArrayList();
    private Double g = null;
    private AtomicBoolean oq = new AtomicBoolean(false);
    private AtomicBoolean qv = new AtomicBoolean(false);
    private AtomicBoolean vl = new AtomicBoolean(false);
    private int i = 5;
    private volatile long kt = 0;
    private volatile boolean tj = true;
    private volatile boolean h = false;

    public f(Context context, com.bytedance.sdk.openadsdk.i.cw.xt.jy jyVar, n nVar, String str) {
        this.m = "embeded_ad";
        this.r = jyVar;
        this.j = nVar;
        this.cw = context;
        this.m = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> ae() {
        NativeVideoTsView nativeVideoTsView;
        HashMap map = new HashMap();
        if (this.up != null) {
            JSONArray jSONArray = new JSONArray();
            for (View view : this.up) {
                if (view != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(MediaFormat.KEY_WIDTH, view.getWidth());
                        jSONObject.put(MediaFormat.KEY_HEIGHT, view.getHeight());
                        jSONObject.put("alpha", view.getAlpha());
                    } catch (Throwable unused) {
                    }
                    jSONArray.put(jSONObject);
                }
            }
            map.put("image_view", jSONArray.toString());
        }
        if (this.jy != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(MediaFormat.KEY_WIDTH, this.jy.getWidth());
                jSONObject2.put(MediaFormat.KEY_HEIGHT, this.jy.getHeight());
                jSONObject2.put("alpha", this.jy.getAlpha());
            } catch (Throwable unused2) {
            }
            map.put("root_view", jSONObject2.toString());
        }
        WeakReference<NativeVideoTsView> weakReference = this.p;
        if (weakReference != null && (nativeVideoTsView = weakReference.get()) != null) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put(MediaFormat.KEY_WIDTH, nativeVideoTsView.getWidth());
                jSONObject3.put(MediaFormat.KEY_HEIGHT, nativeVideoTsView.getHeight());
                jSONObject3.put("alpha", nativeVideoTsView.getAlpha());
            } catch (JSONException unused3) {
            }
            map.put("video_view", jSONObject3.toString());
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw() {
        n nVar = this.j;
        if (nVar == null || nVar.jl() != 4) {
            return;
        }
        if (this.h) {
            r();
        } else {
            this.h = true;
            com.bytedance.sdk.openadsdk.l.ae.j(new com.bytedance.sdk.component.oq.g("feed_register_download") { // from class: com.bytedance.sdk.openadsdk.core.f.1
                @Override // java.lang.Runnable
                public void run() {
                    if (f.this.xt == null) {
                        f fVar = f.this;
                        fVar.xt = com.bytedance.sdk.openadsdk.core.qv.tl.j(fVar.cw, f.this.j, f.this.m, false);
                    }
                    f.this.xt.j(f.this.l);
                    f.this.r();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        com.bytedance.sdk.openadsdk.core.tj.vl vlVarUp = up();
        if (vlVarUp == null) {
            return;
        }
        final float fXt = vlVarUp.xt();
        final float fCw = vlVarUp.cw();
        if (this.w == null) {
            this.w = new com.bytedance.sdk.component.utils.f(v.getContext(), 1, oq.i().up());
        }
        this.w.xt(this.j.km());
        this.w.j(this.j.mt());
        this.w.xt(this.j.lr());
        this.w.m(this.j.qo());
        this.w.cw(this.j.xn());
        this.w.j(this.j.si());
        this.w.up(this.j.wo());
        this.w.j(new f.j() { // from class: com.bytedance.sdk.openadsdk.core.f.6
            @Override // com.bytedance.sdk.component.utils.f.j
            public void j(int i) {
                if (i == 1 && f.this.tj && uf.j(f.this.jy)) {
                    com.bytedance.sdk.openadsdk.core.rn.gq.j(f.this.ws, fXt, fCw, f.this.kt);
                }
            }
        });
        com.bytedance.sdk.component.utils.f fVar = this.w;
        n nVar = this.j;
        fVar.j(nVar != null ? nVar.ae() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (this.xt != null) {
            if (this.x != null) {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.x.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.xt);
            }
            if (this.ch != null) {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.ch.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.xt);
            }
            com.bytedance.sdk.openadsdk.core.xt.j jVar = this.f8143a;
            if (jVar != null) {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.xt);
            }
            com.bytedance.sdk.openadsdk.core.xt.j jVar2 = this.s;
            if (jVar2 != null) {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.xt);
            }
            try {
                this.xt.j(false);
                this.xt.j(this.mi);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
    }

    private com.bytedance.sdk.openadsdk.core.tj.vl up() {
        n nVar;
        com.bytedance.sdk.openadsdk.core.tj.vl vlVarPa;
        if (this.i == 5 && (nVar = this.j) != null && (vlVarPa = nVar.pa()) != null && vlVarPa.j() == 1) {
            return vlVarPa;
        }
        return null;
    }

    private View xt(ViewGroup viewGroup) {
        Object obj;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            Object tag = childAt.getTag();
            String string = "";
            if ((tag instanceof Map) && (obj = ((Map) tag).get(RemoteMessageConst.Notification.TAG)) != null) {
                string = obj.toString();
            }
            if ("shake_compat".equals(string)) {
                return childAt;
            }
        }
        return null;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.xt.jy jyVar) {
        this.r = jyVar;
    }

    public void j(Activity activity) {
        this.l = activity;
        if (this.xt != null) {
            this.xt.j(activity);
        }
    }

    private EmptyView cw(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    public void j(View view, int i) {
        com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar = this.ae;
        if (jVar != null) {
            jVar.xt(view, this.r);
        }
    }

    public void j(NativeExpressView nativeExpressView) {
        if (nativeExpressView != null) {
            if (this.ch != null) {
                nativeExpressView.setClickCreativeListener(this.ch);
            }
            if (this.x != null) {
                nativeExpressView.setClickListener(this.x);
            }
        }
    }

    public void xt(View view, com.bytedance.sdk.openadsdk.core.tj.qv qvVar) {
        if (this.x != null) {
            this.x.j(view, qvVar);
        }
    }

    public void xt() {
        if (this.xt != null) {
            this.xt.xt();
        }
        WeakReference<ViewGroup> weakReference = this.ws;
        if (weakReference != null) {
            weakReference.clear();
        }
        final ViewGroup viewGroup = this.jy;
        final EmptyView emptyView = this.f;
        if (viewGroup != null && emptyView != null) {
            com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.f.8
                @Override // java.lang.Runnable
                public void run() {
                    viewGroup.removeView(emptyView);
                }
            });
        }
        final View view = this.v;
        if (viewGroup != null && view != null) {
            com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.f.9
                @Override // java.lang.Runnable
                public void run() {
                    viewGroup.removeView(view);
                }
            });
        }
        com.bytedance.sdk.component.utils.f fVar = this.w;
        if (fVar != null) {
            n nVar = this.j;
            fVar.xt(nVar != null ? nVar.ae() : 0);
        }
        n nVar2 = this.j;
        com.bytedance.sdk.openadsdk.core.rn.rn.xt(nVar2 != null ? nVar2.ae() : 0);
    }

    public com.bytedance.sdk.openadsdk.core.qv.xt.cw j() {
        return this.xt;
    }

    public void j(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view, final com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar, com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar2) {
        EmptyView emptyView;
        this.ae = jVar;
        this.jy = viewGroup;
        this.ws = new WeakReference<>(this.jy);
        this.az = view;
        this.av = jVar2;
        com.bytedance.sdk.openadsdk.core.jy.cw.j(this.j);
        Context context = this.cw;
        n nVar = this.j;
        String str = this.m;
        this.f8143a = new com.bytedance.sdk.openadsdk.core.xt.j(context, nVar, str, com.bytedance.sdk.openadsdk.core.rn.uf.xt(str));
        j(viewGroup);
        EmptyView emptyViewCw = cw(viewGroup);
        if (emptyViewCw == null) {
            n nVar2 = this.j;
            EmptyView emptyView2 = new EmptyView(this.cw, viewGroup, nVar2 != null ? nVar2.at() : 1000) { // from class: com.bytedance.sdk.openadsdk.core.f.2
                @Override // android.view.View
                protected void onVisibilityChanged(View view2, int i) {
                    super.onVisibilityChanged(view2, i);
                    com.bytedance.sdk.component.utils.f fVar = f.this.w;
                    if (fVar == null) {
                        return;
                    }
                    try {
                        f.this.tj = isShown();
                        if (isShown()) {
                            fVar.j(f.this.j != null ? f.this.j.ae() : 0);
                        } else {
                            fVar.xt(f.this.j != null ? f.this.j.ae() : 0);
                        }
                    } catch (Throwable unused) {
                    }
                }
            };
            emptyView2.j(this.j, this.m);
            viewGroup.addView(emptyView2);
            emptyView = emptyView2;
        } else {
            emptyView = emptyViewCw;
        }
        emptyView.j();
        emptyView.setRefClickViews(list2);
        emptyView.setRefCreativeViews(list3);
        emptyView.setRefDirectDownloadViews(list4);
        this.f = emptyView;
        j(this.f8143a, this.jy, this.az, jVar, this.av, 3);
        this.up = list;
        Context context2 = this.cw;
        n nVar3 = this.j;
        String str2 = this.m;
        this.x = new com.bytedance.sdk.openadsdk.core.xt.xt(context2, nVar3, str2, com.bytedance.sdk.openadsdk.core.rn.uf.xt(str2));
        j(this.x, viewGroup, view, jVar, jVar2, 0);
        Context context3 = this.cw;
        n nVar4 = this.j;
        String str3 = this.m;
        this.ch = new com.bytedance.sdk.openadsdk.core.xt.j(context3, nVar4, str3, com.bytedance.sdk.openadsdk.core.rn.uf.xt(str3));
        j(this.ch, viewGroup, view, jVar, jVar2, 1);
        if (!com.bytedance.sdk.component.utils.oq.j(list4)) {
            Context context4 = this.cw;
            n nVar5 = this.j;
            String str4 = this.m;
            com.bytedance.sdk.openadsdk.core.xt.j jVar3 = new com.bytedance.sdk.openadsdk.core.xt.j(context4, nVar5, str4, com.bytedance.sdk.openadsdk.core.rn.uf.xt(str4));
            this.s = jVar3;
            jVar3.j(2);
            j(this.s, viewGroup, view, jVar, jVar2, 2);
        }
        emptyView.j(list2, this.x);
        emptyView.j(list3, this.ch);
        emptyView.j(list4, this.s);
        emptyView.setCallback(new EmptyView.j() { // from class: com.bytedance.sdk.openadsdk.core.f.3
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(boolean z) {
                f fVar = f.this;
                fVar.tl = com.bytedance.sdk.openadsdk.core.jy.cw.j(fVar.tl, z, f.this.j, f.this.m, 3);
                if (f.this.w != null) {
                    if (z) {
                        f.this.w.j(f.this.j != null ? f.this.j.ae() : 0);
                        return;
                    }
                    try {
                        if (f.this.w != null) {
                            f.this.w.xt(f.this.j != null ? f.this.j.ae() : 0);
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.vl.r("ShakeUtils", "onPause error:" + th.getMessage());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void xt() {
                if (f.this.xt != null) {
                    f.this.xt.xt();
                }
                try {
                    if (f.this.w != null) {
                        f.this.w.xt(f.this.j != null ? f.this.j.ae() : 0);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.r("ShakeUtils", "onPause error:" + th.getMessage());
                }
                f.this.oq.set(false);
                f.this.qv.set(false);
                f fVar = f.this;
                fVar.tl = com.bytedance.sdk.openadsdk.core.jy.cw.j(fVar.tl, f.this.j, f.this.m, 23);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j() {
                f.this.cw();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(View view2, Map<String, Object> map) {
                f.this.cw();
                f.this.tl = System.currentTimeMillis();
                Map mapAe = f.this.ae();
                mapAe.put("is_repeat", Boolean.valueOf(f.this.vl.get()));
                if (map != null && map.containsKey("show_send_type")) {
                    mapAe.put("show_send_type", map.get("show_send_type"));
                }
                mapAe.put("is_repeat", Boolean.valueOf(f.this.vl.get()));
                f.this.oq.set(true);
                if (!f.this.qv.get()) {
                    f.this.qv.set(true);
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(f.this.j, f.this.m, (Map<String, Object>) mapAe, f.this.g);
                    com.bytedance.sdk.openadsdk.core.a.j.j().r();
                    com.bytedance.sdk.openadsdk.core.rn.rn.j(f.this.j != null ? f.this.j.ae() : 0);
                }
                if (jVar != null) {
                    boolean zRs = v.xt().rs();
                    if (!f.this.vl.getAndSet(true) || zRs) {
                        jVar.j(f.this.r);
                        if (f.this.j != null && f.this.j.up() && f.this.j.m125if() != null) {
                            com.bytedance.sdk.openadsdk.ae.j.j().j(f.this.cw, f.this.j.m125if().xt());
                        }
                    }
                    f.this.kt = System.currentTimeMillis();
                    f.this.m();
                }
                if (f.this.gq != null) {
                    f.this.gq.j();
                }
                if (f.this.la != null) {
                    f.this.la.r();
                }
            }
        });
        emptyView.setNeedCheckingShow(true);
        cw();
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae aeVar) {
        this.la = aeVar;
    }

    public void j(com.bytedance.sdk.openadsdk.core.video.nativevideo.j jVar) {
        this.gq = jVar;
    }

    public void j(WeakReference<NativeVideoTsView> weakReference) {
        this.p = weakReference;
    }

    private void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar, ViewGroup viewGroup, View view, final com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar, final com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar2, int i) {
        j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) xtVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
        if (i != 3) {
            HashMap map = new HashMap();
            map.put("click_type", 1);
            ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) xtVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(map);
        }
        xtVar.j(viewGroup);
        xtVar.xt(view);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) xtVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.r);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) xtVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(new j.InterfaceC0376j() { // from class: com.bytedance.sdk.openadsdk.core.f.4
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.j.j.InterfaceC0376j
            public void j(View view2, int i2) {
                com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar3 = jVar;
                if (jVar3 != null) {
                    jVar3.xt(view2, f.this.r);
                }
                com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar4 = jVar2;
                if (jVar4 != null) {
                    jVar4.xt(view2, f.this.r);
                }
                if (i2 != 2 || f.this.j == null) {
                    return;
                }
                f.this.j.cw(true);
            }
        });
    }

    public void j(int i) {
        this.i = i;
    }

    private void j(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        View viewXt = xt(viewGroup);
        if (viewXt != null) {
            HashMap map = new HashMap();
            map.put(RemoteMessageConst.Notification.TAG, "shake_compat");
            map.put("click_listener", this.f8143a);
            try {
                viewXt.setTag(com.bytedance.sdk.openadsdk.core.rn.gq.j, map);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.r("ShakeUtils", "onPause error:" + th.getMessage());
                com.bytedance.sdk.openadsdk.core.rn.gq.j(com.bytedance.sdk.openadsdk.core.rn.gq.j, th.getMessage());
            }
            this.v = viewXt;
            return;
        }
        View view = new View(this.cw);
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.f.5
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                try {
                    if (f.this.w != null) {
                        f.this.w.xt(f.this.j != null ? f.this.j.ae() : 0);
                    }
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.vl.r("ShakeUtils", "onPause error:" + th2.getMessage());
                }
            }
        });
        HashMap map2 = new HashMap();
        map2.put(RemoteMessageConst.Notification.TAG, "shake_compat");
        map2.put("click_listener", this.f8143a);
        try {
            view.setTag(com.bytedance.sdk.openadsdk.core.rn.gq.j, map2);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.vl.r("ShakeUtils", "onPause error:" + th2.getMessage());
            com.bytedance.sdk.openadsdk.core.rn.gq.j(com.bytedance.sdk.openadsdk.core.rn.gq.j, th2.getMessage());
        }
        view.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        viewGroup.addView(view);
        this.v = view;
    }

    public void j(final com.bytedance.sdk.openadsdk.core.xt.j.cw.cw cwVar) {
        cwVar.j(new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.f.7
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.j
            public boolean j() {
                cwVar.j(f.this.f);
                cwVar.j(f.this.ae());
                cwVar.j(f.this.m);
                cwVar.j(f.this.g);
                return f.this.oq.get();
            }
        });
    }

    public void j(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar) {
        this.mi = jVar;
    }

    public void j(View view, com.bytedance.sdk.openadsdk.core.tj.qv qvVar) {
        if (this.ch != null) {
            this.ch.j(view, qvVar);
        }
    }

    public void j(Double d) {
        this.g = d;
    }
}
