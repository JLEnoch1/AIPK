package com.bytedance.sdk.openadsdk.core.component.reward.swiper;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.component.reward.xt.m;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.nativeexpress.qv;
import com.bytedance.sdk.openadsdk.core.rn.a;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.z;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.xt.j;
import com.bytedance.sdk.openadsdk.res.up;
import com.bytedance.sdk.openadsdk.widget.TTProgressBar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class FullSwiperItemView extends FrameLayout implements l.j, qv {
    public TTProgressBar ae;
    private boolean av;
    private boolean az;
    public FrameLayout cw;
    private float g;
    private final l i;
    public ViewGroup j;
    private com.bytedance.sdk.openadsdk.core.component.reward.m.j jy;
    private int kt;
    public FrameLayout m;
    private boolean mi;
    private com.bytedance.sdk.openadsdk.core.component.reward.swiper.j oq;
    private FullRewardExpressView qv;
    public FrameLayout r;
    private xt tj;
    private float tl;
    public FrameLayout up;
    private Context vl;
    private j w;
    private int ws;
    public FrameLayout xt;

    public interface j {
        void j();
    }

    public interface xt {
        void j(View view, float f, float f2);
    }

    public FullSwiperItemView(Context context, com.bytedance.sdk.openadsdk.core.component.reward.swiper.j jVar, float f, float f2) {
        super(context);
        this.i = new l(Looper.getMainLooper(), this);
        this.oq = jVar;
        this.tl = f;
        this.g = f2;
        this.vl = context;
        setBackgroundColor(0);
        vl();
        this.kt = uf.g(jVar.j());
        this.mi = v.xt().j(jVar.j(), this.kt);
        jy();
        this.qv = new FullRewardExpressView(this.j.getContext(), this.oq.j(), a.j(8, String.valueOf(this.kt), this.tl, this.g), this.oq.xt(), this.mi);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void ae() {
        ws.j().cw(this.oq.j(), "stats_reward_full_click_express_close");
        Context context = this.vl;
        if (context instanceof TTBaseVideoActivity) {
            ((TTBaseVideoActivity) context).e().j().j();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            n nVarJ = this.oq.j();
            if (nVarJ != null && nVarJ.ng() != null) {
                jSONObject.put("refresh_num", this.oq.j().ng().cw());
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        ws.j().j(this.oq.j(), "stats_reward_full_click_native_close", jSONObject);
        j jVar = this.w;
        if (jVar != null) {
            jVar.j();
        }
    }

    public void av() {
        com.bytedance.sdk.openadsdk.core.component.reward.m.j jVar = this.jy;
        if (jVar == null) {
            return;
        }
        jVar.m();
    }

    public void az() {
        if (this.jy != null && this.az) {
            this.oq.oq();
            this.qv.av();
            this.av = true;
            if (n.xt(this.oq.j())) {
                this.i.sendEmptyMessageDelayed(102, PushUIConfig.dismissTime);
            }
            this.oq.j(this.qv);
            if (this.qv.tj()) {
                return;
            }
            this.jy.j(this.oq.qv());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void g() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public long getActualPlayDuration() {
        return 0L;
    }

    public void i() {
        com.bytedance.sdk.openadsdk.core.component.reward.m.j jVar = this.jy;
        if (jVar != null) {
            jVar.tl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f, float f2, float f3, float f4, int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(int i, String str) {
    }

    public void jy() {
        n nVarJ = this.oq.j();
        if (nVarJ == null) {
            return;
        }
        float fUo = nVarJ.uo();
        int iZw = nVarJ.zw();
        float fBh = nVarJ.bh();
        float[] fArrJ = com.bytedance.sdk.openadsdk.core.component.reward.up.xt.j(this.vl.getApplicationContext(), nVarJ.uo(), nVarJ.zw());
        float f = fArrJ[0];
        float f2 = fArrJ[1];
        if (fUo == 100.0f) {
            this.tl = f;
            this.g = f2;
            return;
        }
        int[] iArrJ = com.bytedance.sdk.openadsdk.core.component.reward.up.xt.j(this.vl.getApplicationContext(), fUo, fBh, iZw);
        int i = iArrJ[0];
        int i2 = iArrJ[1];
        int i3 = iArrJ[2];
        int i4 = iArrJ[3];
        this.tl = (int) ((f - i) - i3);
        this.g = (int) ((f2 - i2) - i4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void m() {
    }

    public void mi() {
        FullRewardExpressView fullRewardExpressView = this.qv;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.jy();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.m.j jVar = this.jy;
        if (jVar != null) {
            jVar.g();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void oq() {
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVarE;
        j jVar = this.w;
        if (jVar != null) {
            jVar.j();
        }
        Context context = this.vl;
        if (!(context instanceof TTBaseVideoActivity) || (jVarE = ((TTBaseVideoActivity) context).e()) == null || jVarE.j() == null) {
            return;
        }
        jVarE.j().cw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void qv() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void r() {
    }

    public void setOnSwiperItemInteractListener(j jVar) {
        this.w = jVar;
    }

    public void setOnSwiperItemRenderResultListener(xt xtVar) {
        this.tj = xtVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void tl() {
        j jVar = this.w;
        if (jVar != null) {
            jVar.j();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            n nVarJ = this.oq.j();
            if (nVarJ != null && nVarJ.ng() != null) {
                jSONObject.put("refresh_num", this.oq.j().ng().cw());
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        ws.j().j(this.oq.j(), "stats_reward_full_click_express_close", jSONObject);
        Context context = this.vl;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void up() {
    }

    public void vl() {
        View viewQv = up.qv(this.vl);
        addView(viewQv);
        this.j = (ViewGroup) viewQv.findViewById(2114387898);
        this.xt = (FrameLayout) viewQv.findViewById(2114387784);
        this.cw = (FrameLayout) viewQv.findViewById(2114387818);
        this.r = (FrameLayout) viewQv.findViewById(2114387676);
        this.up = (FrameLayout) viewQv.findViewById(2114387827);
        this.m = (FrameLayout) viewQv.findViewById(2114387685);
        this.ae = (TTProgressBar) viewQv.findViewById(2114387773);
    }

    public void w() {
        l lVar = this.i;
        if (lVar != null) {
            lVar.removeMessages(102);
        }
    }

    public void ws() {
        if (this.oq == null) {
            return;
        }
        this.ae.setVisibility(0);
        this.qv.setExpressInteractionListener(new com.bytedance.sdk.openadsdk.core.nativeexpress.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperItemView.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, float f, float f2) {
                if (FullSwiperItemView.this.tj != null) {
                    FullSwiperItemView.this.tj.j(view, f, f2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, int i) {
                super.j(view, i);
            }
        });
        this.qv.setExpressVideoListenerProxy(this);
        this.qv.setInteractListener(this.w);
        this.qv.setOnVideoSizeChangeListener(new FullRewardExpressView.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperItemView.2
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView.j
            public void j(int i) {
                FullSwiperItemView.this.ws = i;
            }
        });
        if (this.qv.getParent() != null) {
            ((ViewGroup) this.qv.getParent()).removeView(this.qv);
        }
        this.up.addView(this.qv);
        this.jy = new com.bytedance.sdk.openadsdk.core.component.reward.m.j(this.j.getContext(), this.cw, this.oq.j(), null);
        this.jy.j(new cw(this.oq.up(), z.cw(this.oq.j()), new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperItemView.3
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperItemView.cw.j
            public void j() {
                if (FullSwiperItemView.this.vl instanceof TTBaseVideoActivity) {
                    ((TTBaseVideoActivity) FullSwiperItemView.this.vl).k();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperItemView.cw.j
            public void j(long j2, long j3) {
                m mVarHl;
                if (FullSwiperItemView.this.qv == null || !(FullSwiperItemView.this.vl instanceof TTBaseVideoActivity) || (mVarHl = ((TTBaseVideoActivity) FullSwiperItemView.this.vl).hl()) == null) {
                    return;
                }
                mVarHl.xt(j2);
                FullSwiperItemView.this.qv.j(String.valueOf(mVarHl.p()), (int) (mVarHl.h() / 1000), 0, j2 == j3 || mVarHl.rn());
            }
        }, this.i));
        this.jy.xt(this.mi);
        this.qv.setVideoController(this.jy);
        this.oq.j(this.cw, this.r, this.qv);
        this.qv.i();
        this.qv.w();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void xt(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public int cw() {
        com.bytedance.sdk.openadsdk.core.component.reward.m.j jVar = this.jy;
        if (jVar == null) {
            return 0;
        }
        return (int) (jVar.qv() / 1000);
    }

    public void xt(boolean z) {
        FullRewardExpressView fullRewardExpressView = this.qv;
        if (fullRewardExpressView == null) {
            return;
        }
        if (fullRewardExpressView.tj()) {
            Context context = this.vl;
            if (context instanceof TTBaseVideoActivity) {
                ((TTBaseVideoActivity) context).w();
            }
        } else {
            this.qv.j((ViewGroup) this.xt, false);
        }
        this.az = true;
        this.oq.cw(z);
        az();
        this.ae.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(boolean z) {
        if (this.mi != z) {
            this.mi = z;
            com.bytedance.sdk.openadsdk.core.component.reward.m.j jVar = this.jy;
            if (jVar != null) {
                jVar.xt(z);
            }
            Context context = this.vl;
            if (context instanceof TTBaseVideoActivity) {
                ((TTBaseVideoActivity) context).e().j().xt();
            }
            j jVar2 = this.w;
            if (jVar2 != null) {
                jVar2.j();
            }
        }
    }

    private static class cw implements j.InterfaceC0371j {
        private boolean cw = false;
        private final j.InterfaceC0371j j;
        private final int r;
        private final l up;
        private final j xt;

        interface j {
            void j();

            void j(long j, long j2);
        }

        cw(j.InterfaceC0371j interfaceC0371j, int i, j jVar, l lVar) {
            this.j = interfaceC0371j;
            this.xt = jVar;
            this.r = i;
            this.up = lVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void cw() {
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.cw();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void j() {
            this.cw = false;
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.j();
            }
            j jVar = this.xt;
            if (jVar != null) {
                jVar.j();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void xt() {
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.xt();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void j(int i, String str) {
            this.cw = false;
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.j(i, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void j(long j2, long j3) {
            this.up.removeMessages(102);
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.j(j2, j3);
            }
            j jVar = this.xt;
            if (jVar != null) {
                jVar.j(j2, j3);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public long j() {
        return this.jy.qv();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public int xt() {
        com.bytedance.sdk.openadsdk.core.component.reward.m.j jVar = this.jy;
        if (jVar == null || !this.av) {
            return 2;
        }
        if (jVar.ya()) {
            return 5;
        }
        if (this.jy.f()) {
            return 1;
        }
        if (this.jy.sm()) {
            return 2;
        }
        this.jy.x();
        return 3;
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what != 102) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.swiper.j jVar = this.oq;
        if (jVar != null) {
            jVar.tl();
        }
        Context context = this.vl;
        if (context instanceof TTBaseVideoActivity) {
            ((TTBaseVideoActivity) context).oq();
        }
        j jVar2 = this.w;
        if (jVar2 != null) {
            jVar2.j();
        }
    }
}
