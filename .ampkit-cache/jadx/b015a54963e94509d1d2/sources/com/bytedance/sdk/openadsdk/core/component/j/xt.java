package com.bytedance.sdk.openadsdk.core.component.j;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.f;
import com.bytedance.sdk.openadsdk.core.f.r;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeDrawVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import com.bytedance.sdk.openadsdk.l.ae;
import com.bytedance.sdk.openadsdk.mediation.MediationNativeManagerDefault;
import com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.up;
import com.bytedance.sdk.openadsdk.res.layout.LazeLayout;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends com.bytedance.sdk.openadsdk.i.cw.j implements LazeLayout.j<NativeVideoTsView>, com.bytedance.sdk.openadsdk.res.layout.j<NativeVideoTsView> {
    private final n ae;
    private int cw;
    private LazeLayout g;
    private boolean j;
    private final Context m;
    private volatile WeakReference<NativeVideoTsView> oq;
    private com.bytedance.sdk.openadsdk.ch.j.xt.j.j qv;
    private com.bytedance.sdk.openadsdk.f.j.xt.j.j r;
    private com.bytedance.sdk.openadsdk.i.cw.cw.xt tl;
    private cw up;
    private Bitmap xt;

    public xt(Context context, n nVar, int i, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        super(new cw(context, nVar, i, xtVar));
        this.g = null;
        this.oq = null;
        this.qv = new com.bytedance.sdk.openadsdk.ch.j.xt.j.j(null) { // from class: com.bytedance.sdk.openadsdk.core.component.j.xt.3
            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void j(View view, jy jyVar) {
                NativeVideoTsView nativeVideoTsViewS = xt.this.up.s();
                if (nativeVideoTsViewS != null) {
                    nativeVideoTsViewS.oq();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void xt(View view, jy jyVar) {
                NativeVideoTsView nativeVideoTsViewS = xt.this.up.s();
                if (nativeVideoTsViewS != null) {
                    nativeVideoTsViewS.oq();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void j(jy jyVar) {
                NativeVideoTsView nativeVideoTsViewS = xt.this.up.s();
                if (nativeVideoTsViewS != null) {
                    nativeVideoTsViewS.mi();
                }
            }
        };
        this.tl = xtVar;
        cw cwVar = (cw) s();
        this.up = cwVar;
        this.ae = nVar;
        this.m = context;
        ((r) cwVar.gq()).j(this.qv);
    }

    private void l() {
        int i = this.cw;
        if (i >= 200) {
            this.cw = 200;
        } else if (i <= 20) {
            this.cw = 20;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public up ch() {
        return new MediationNativeManagerDefault();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.j, com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public View tj() {
        NativeVideoTsView nativeVideoTsViewXt = null;
        if (this.ae == null || this.m == null) {
            return null;
        }
        if (this.up.h()) {
            if (!ae.j()) {
                try {
                    nativeVideoTsViewXt = xt(this.m);
                } catch (Throwable unused) {
                }
                if (nativeVideoTsViewXt != null) {
                    j(nativeVideoTsViewXt);
                }
                return nativeVideoTsViewXt;
            }
            this.g = new LazeLayout(this.m, this, this);
        } else if (com.bytedance.sdk.openadsdk.up.j.tl(this.ae)) {
            return new UpieImageView(this.m, com.bytedance.sdk.openadsdk.up.j.g(this.ae), null);
        }
        com.bytedance.sdk.openadsdk.core.ae.r.j().j(this.ae).j(this.up.a()).xt(this.up.l());
        return this.g;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.j, com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void x() {
        NativeVideoTsView nativeVideoTsView;
        super.x();
        if (this.oq != null && (nativeVideoTsView = this.oq.get()) != null) {
            nativeVideoTsView.mi();
        }
        LazeLayout lazeLayout = this.g;
        if (lazeLayout != null) {
            lazeLayout.j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.res.layout.j
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public NativeVideoTsView xt(Context context) {
        NativeVideoTsView nativeVideoTsViewJ = this.up.j(true);
        nativeVideoTsViewJ.setControllerStatusCallBack(new NativeVideoTsView.r() { // from class: com.bytedance.sdk.openadsdk.core.component.j.xt.1
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.r
            public void j(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                xt.this.up.j.j = z;
                xt.this.up.j.up = j;
                xt.this.up.j.m = j2;
                xt.this.up.j.ae = j3;
                xt.this.up.j.r = z2;
                xt.this.up.j.tl = z3;
            }
        });
        nativeVideoTsViewJ.setAdCreativeClickListener(new NativeVideoTsView.j() { // from class: com.bytedance.sdk.openadsdk.core.component.j.xt.2
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.j
            public void j(View view, int i) {
                f fVarR = ((r) xt.this.up.gq()).r();
                if (fVarR != null) {
                    fVarR.j(view, i);
                }
            }
        });
        nativeVideoTsViewJ.setVideoAdLoadListener(this.up);
        nativeVideoTsViewJ.setVideoAdInteractionListener(this.up);
        int iG = uf.g(this.ae);
        nativeVideoTsViewJ.setIsAutoPlay(j(iG));
        nativeVideoTsViewJ.setIsQuiet(v.xt().r(iG));
        NativeDrawVideoTsView nativeDrawVideoTsView = (NativeDrawVideoTsView) nativeVideoTsViewJ;
        nativeDrawVideoTsView.setCanInterruptVideoPlay(this.j);
        Bitmap bitmap = this.xt;
        if (bitmap != null) {
            nativeDrawVideoTsView.j(bitmap, this.cw);
        }
        nativeVideoTsViewJ.setDrawVideoListener(this.r);
        this.oq = new WeakReference<>(nativeVideoTsViewJ);
        return nativeVideoTsViewJ;
    }

    @Override // com.bytedance.sdk.openadsdk.res.layout.LazeLayout.j
    public void j(NativeVideoTsView nativeVideoTsView) {
        if (nativeVideoTsView != null) {
            nativeVideoTsView.j(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar, com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.r rVar) {
        View viewTj;
        try {
            j(viewGroup, (List<View>) null, list, list2, list3, (View) null, jVar);
            if (rVar != null) {
                View viewFindViewById = viewGroup.findViewById(rVar.vl());
                if (viewFindViewById != null && m() != null) {
                    viewFindViewById.setVisibility(0);
                    if (viewFindViewById instanceof ViewGroup) {
                        ((ViewGroup) viewFindViewById).removeAllViews();
                        ImageView imageView = new ImageView(viewGroup.getContext());
                        imageView.setImageBitmap(m());
                        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                        layoutParams.width = ed.cw(viewGroup.getContext(), 38.0f);
                        layoutParams.height = ed.cw(viewGroup.getContext(), 38.0f);
                        viewFindViewById.setLayoutParams(layoutParams);
                        ((ViewGroup) viewFindViewById).addView(imageView, -1, -1);
                    } else if (viewFindViewById instanceof ImageView) {
                        ((ImageView) viewFindViewById).setImageBitmap(m());
                    }
                }
                FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(rVar.ae());
                if (frameLayout == null || (viewTj = tj()) == null) {
                    return;
                }
                ed.tl(viewTj);
                frameLayout.removeAllViews();
                frameLayout.addView(viewTj, -1, -1);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar) {
        cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.j(xtVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.g
    public void j(boolean z) {
        this.j = z;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.g
    public void j(Bitmap bitmap, int i) {
        this.xt = bitmap;
        this.cw = i;
        l();
    }

    private boolean j(int i) {
        int iAe = v.xt().ae(i);
        if (3 == iAe) {
            return false;
        }
        if (1 != iAe || !ws.r(this.m)) {
            if (2 == iAe) {
                if (!ws.up(this.m) && !ws.r(this.m)) {
                    ws.m(this.m);
                }
            } else if (5 == iAe && !ws.r(this.m)) {
                ws.m(this.m);
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.g
    public void j(com.bytedance.sdk.openadsdk.f.j.xt.j.j jVar) {
        this.r = jVar;
    }
}
