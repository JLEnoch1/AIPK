package com.bytedance.sdk.openadsdk.core.component.reward.business.xt;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.oq;
import com.bytedance.sdk.openadsdk.core.component.reward.j.up;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.rh;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.i.cw.xt.az;
import com.bytedance.sdk.openadsdk.widget.TTProgressBar;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements j {
    private final j.InterfaceC0316j j;
    private int m;
    private boolean tl;
    private com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.j xt;
    private final AtomicBoolean cw = new AtomicBoolean(false);
    private final AtomicBoolean r = new AtomicBoolean(false);
    private final AtomicBoolean up = new AtomicBoolean(false);
    private int ae = 0;
    private boolean g = true;
    private String oq = "";
    private String qv = "";
    private String vl = "";
    private String jy = "";
    private String ws = "";

    public xt(j.InterfaceC0316j interfaceC0316j) {
        this.j = interfaceC0316j;
    }

    private void qv() {
        ae.xt(new g("executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.xt.xt.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    av.j.j(com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(v.getContext()).j(5)).xt(rh.xt(xt.this.j.xt()), "recycleRes", null);
                } catch (Throwable unused) {
                }
            }
        }, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            this.cw.set(true);
            String strR = rh.r(this.j.j());
            if (TextUtils.isEmpty(strR)) {
                strR = String.valueOf(this.m);
            }
            if (TextUtils.isEmpty(strR)) {
                strR = String.valueOf(uf.g(this.j.j()));
            }
            up.j().j(com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.j().j(strR), rh.cw(this.j.j()), this.ae, new com.bytedance.sdk.openadsdk.core.component.reward.j.cw(new com.bytedance.sdk.openadsdk.tj.j.xt.j.ae(null) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.xt.xt.3
                @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.ae
                public void j() {
                }

                @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.ae
                public void j(int i, String str) {
                    com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.xt.xt.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            xt.this.r("当前无新视频，请点击重试");
                            xt.this.cw.set(false);
                            if (xt.this.xt != null) {
                                xt.this.xt.up();
                            }
                            xt.this.j.j(8, null);
                        }
                    });
                }

                @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.ae
                public void xt(az azVar) {
                }

                @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.ae
                public void j(final az azVar) {
                    com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.xt.xt.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            az azVar2 = azVar;
                            if (azVar2 instanceof com.bytedance.sdk.openadsdk.core.component.reward.cw) {
                                com.bytedance.sdk.openadsdk.core.component.reward.cw cwVar = (com.bytedance.sdk.openadsdk.core.component.reward.cw) azVar2;
                                cwVar.xt(true);
                                cwVar.j(xt.this.m);
                                cwVar.xt(xt.this.ae + 1);
                                cwVar.cw(xt.this.j.xt());
                                if (!TextUtils.isEmpty(xt.this.oq) && !TextUtils.isEmpty(xt.this.qv)) {
                                    cwVar.xt(xt.this.qv);
                                    cwVar.j(xt.this.oq);
                                }
                                cwVar.cw(xt.this.tl);
                                cwVar.j(xt.this.j.getActivity());
                                xt.this.j.up();
                                xt.this.r.set(true);
                            } else {
                                xt.this.r("当前无新视频，请点击重试");
                                xt.this.cw.set(false);
                            }
                            xt.this.j.j(8, null);
                        }
                    });
                }
            }));
        } catch (Throwable unused) {
            this.cw.set(false);
            r("当前无新视频，请退出后重试");
        }
    }

    private boolean oq() {
        if (!rh.xt(this.j.j())) {
            return false;
        }
        if (this.cw.get()) {
            return true;
        }
        oq oqVar = new oq() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.xt.xt.4
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void j() {
                if (xt.this.cw.get()) {
                    return;
                }
                if (xt.this.xt != null) {
                    xt.this.xt.r();
                }
                xt.this.g();
                com.bytedance.sdk.openadsdk.core.jy.cw.j(xt.this.j.j(), "reward_endcard", "reward_again", "popup");
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void xt() {
                if (xt.this.cw.get()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.jy.cw.j(xt.this.j.j(), "reward_endcard", "popup_cancel", (String) null);
                xt.this.j.cw();
            }
        };
        com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.xt xtVar = new com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.xt(this.j.getActivity(), this.j.j());
        this.xt = xtVar;
        xtVar.r(this.oq);
        this.xt.cw(this.qv);
        this.xt.j(this.ws);
        this.j.r();
        return this.xt.j(oqVar).cw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public String ae() {
        return this.jy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public boolean cw(int i) {
        j.InterfaceC0316j interfaceC0316j = this.j;
        if (interfaceC0316j == null || interfaceC0316j.getActivity() == null || this.j.j() == null || this.cw.get() || !this.g) {
            return false;
        }
        if (i == 1) {
            j.InterfaceC0316j interfaceC0316j2 = this.j;
            interfaceC0316j2.j(0, j(interfaceC0316j2.getActivity()));
            g();
            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.j.j(), "reward_endcard", "reward_again", "endcard");
        } else {
            if (i == 2) {
                return oq();
            }
            if (i == 3) {
                j.InterfaceC0316j interfaceC0316j3 = this.j;
                interfaceC0316j3.j(0, j(interfaceC0316j3.getActivity()));
                g();
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.j.j(), "reward_endcard", "reward_again", "videoplaying");
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public String m() {
        return this.vl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public void r() {
        j.InterfaceC0316j interfaceC0316j = this.j;
        if (interfaceC0316j == null || interfaceC0316j.getActivity() == null || this.j.j() == null || !rh.j(this.j.j())) {
            return;
        }
        if (!this.tl) {
            boolean z = this.ae == 0;
            this.j.j(z, null, null);
            this.g = z;
        } else {
            this.g = false;
            this.j.j(false, this.oq, this.qv);
            final int i = this.ae + 1;
            ae.xt(new g("executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.xt.xt.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        av avVarJ = av.j.j(com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(v.getContext()).j(5));
                        Bundle bundle = new Bundle();
                        bundle.putInt("callback_extra_key_next_play_again_count", i);
                        xt.this.j(avVarJ.xt(rh.xt(xt.this.j.xt()), "getPlayAgainCondition", bundle));
                    } catch (Throwable unused) {
                    }
                }
            }, 5);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public String tl() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isPlayAgain", this.up.get());
            jSONObject.put("mSourceRitId", this.m);
            jSONObject.put("mNowPlayAgainCount", this.ae);
            jSONObject.put("isCustomPlayAgain", this.tl);
            jSONObject.put("isCanPlayAgain", this.g);
            jSONObject.put("mPlayAgainRewardName", this.oq);
            jSONObject.put("mPlayAgainRewardAmount", this.qv);
            jSONObject.put("mLastRewardName", this.vl);
            jSONObject.put("mLastRewardAmount", this.jy);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public boolean up() {
        com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.j jVar = this.xt;
        if (jVar == null) {
            return false;
        }
        return jVar.xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public void xt(boolean z) {
        this.tl = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public void xt(int i) {
        this.m = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public void j(boolean z) {
        this.up.set(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public boolean xt() {
        return this.r.get();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public void j(int i) {
        this.ae = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public void xt(String str) {
        this.jy = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public boolean j() {
        return this.up.get();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public void j(String str) {
        this.vl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Bundle bundle) {
        boolean z = bundle.getBoolean(TTRewardVideoAd.RewardAdPlayAgainController.KEY_PLAY_AGAIN_ALLOW);
        this.oq = bundle.getString(TTRewardVideoAd.RewardAdPlayAgainController.KEY_PLAY_AGAIN_REWARD_NAME);
        this.qv = bundle.getString(TTRewardVideoAd.RewardAdPlayAgainController.KEY_PLAY_AGAIN_REWARD_AMOUNT);
        this.ws = bundle.getString("extra_info");
        this.g = z;
        if (z) {
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.xt.xt.2
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.j.j(true, xt.this.oq, xt.this.qv);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(final String str) {
        j.InterfaceC0316j interfaceC0316j = this.j;
        if (interfaceC0316j == null || interfaceC0316j.getActivity() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.xt.xt.5
            @Override // java.lang.Runnable
            public void run() {
                a.j(xt.this.j.getActivity(), str, 0);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public void cw() {
        com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.j jVar = this.xt;
        if (jVar != null) {
            jVar.cw();
        }
        qv();
    }

    private TTProgressBar j(Context context) {
        TTProgressBar tTProgressBar = new TTProgressBar(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA, MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
        layoutParams.gravity = 17;
        tTProgressBar.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#77000000"));
        gradientDrawable.setCornerRadius(ed.cw(context, 2.0f));
        tTProgressBar.setBackground(gradientDrawable);
        int iCw = ed.cw(context, 10.0f);
        tTProgressBar.setPadding(iCw, iCw, iCw, iCw);
        tTProgressBar.setIndeterminateDrawable(kt.cw(context, "tt_video_loading_progress_bar"));
        return tTProgressBar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j
    public void cw(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.up.set(jSONObject.getBoolean("isPlayAgain"));
            this.m = jSONObject.optInt("mSourceRitId");
            this.ae = jSONObject.optInt("mNowPlayAgainCount");
            this.tl = jSONObject.optBoolean("isCustomPlayAgain");
            this.g = jSONObject.optBoolean("isCanPlayAgain");
            this.oq = jSONObject.optString("mPlayAgainRewardName");
            this.qv = jSONObject.optString("mPlayAgainRewardAmount");
            this.vl = jSONObject.optString("mLastRewardName");
            this.qv = jSONObject.optString("mPlayAgainRewardAmount");
        } catch (Exception unused) {
        }
    }
}
