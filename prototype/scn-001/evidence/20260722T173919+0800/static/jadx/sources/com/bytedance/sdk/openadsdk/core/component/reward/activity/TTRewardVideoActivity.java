package com.bytedance.sdk.openadsdk.core.component.reward.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import com.bytedance.sdk.component.tl.j.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.a;
import com.bytedance.sdk.openadsdk.core.activity.base.BaseThemeActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.layout.up;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt.j.xt;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.la;
import com.bytedance.sdk.openadsdk.core.tj.rh;
import com.bytedance.sdk.openadsdk.core.tj.z;
import com.bytedance.sdk.openadsdk.core.tl.r;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.bytedance.sdk.openadsdk.vl.j.j;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private cw im;
    private int ln;
    private String pz;
    private String qa;
    private String wf;
    private final int ry = 10111;
    private final int zz = 10112;
    private final int kc = 10113;
    private final int aq = 10114;
    private final int rr = 10115;
    private final int st = 10116;
    private final AtomicBoolean xp = new AtomicBoolean();

    private boolean aq() {
        if (TextUtils.isEmpty(this.up.ej())) {
            return false;
        }
        return this.xp.get();
    }

    private void kc() {
        up upVar;
        if (e.ae(this.up) && this.ed.tj() >= e.oq(this.up)) {
            if (!this.n.ae() || (upVar = this.la) == null || upVar.g() != 0) {
                ed.j(this.nd, e.g(this.up), 0);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("toast_text", e.g(this.up));
                this.la.j("showToast", jSONObject);
            } catch (JSONException e) {
                vl.j(e);
            }
        }
    }

    @DungeonFlag
    private int rr() {
        final int i = 0;
        if (e.r(this.up)) {
            if (this.av.get()) {
                i = 10116;
            } else if (!aq()) {
                i = 10111;
            }
        }
        if (v.xt().lo() == 0) {
            return i;
        }
        boolean zM = com.bytedance.sdk.openadsdk.core.rn.v.m();
        int iJ = com.bytedance.sdk.openadsdk.core.rn.v.j(this.up.lw() + HXBridgeUtil.UNDERLINE_STR + this.up.nv());
        if (zM) {
            i = 10115;
        } else if (iJ == com.bytedance.sdk.openadsdk.core.rn.v.xt) {
            i = 10114;
        } else if (iJ == com.bytedance.sdk.openadsdk.core.rn.v.cw) {
            i = 10113;
        }
        ws.j().xt(new j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                xt<xt> xtVarXt = xt.xt();
                xtVarXt.j("armor_reward");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errorCode", i);
                xtVarXt.xt(jSONObject.toString());
                return xtVarXt;
            }
        }, "armor_reward");
        return i;
    }

    private void st() {
        this.la.j("cancelClickLandingRewardTip", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public boolean a() {
        return this.ff.j() || this.k.r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public boolean ch() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public String h() {
        if (this.ff.j() && !TextUtils.isEmpty(this.ff.ae()) && !TextUtils.isEmpty(this.ff.m())) {
            return this.ff.ae();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(l());
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public int l() {
        if (this.ln != 0 && !TextUtils.isEmpty(this.wf)) {
            return this.ln;
        }
        if (e.xt(this.up) == 0 || TextUtils.isEmpty(e.j(this.up))) {
            return 0;
        }
        return e.xt(this.up);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public String la() {
        if (this.ff.j() && !TextUtils.isEmpty(this.ff.ae()) && !TextUtils.isEmpty(this.ff.m())) {
            return this.ff.m();
        }
        return p();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public void mi() {
        super.mi();
        ry();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public void ol() {
        super.ol();
        if (e.i(this.up) || this.wq.p() || kt.r(this.up)) {
            return;
        }
        if (this.ed.rn()) {
            this.rn.j(false, null, null, true, true);
            return;
        }
        int iM = this.n.m(true);
        int iM2 = this.n.m(la.xt(ch(), this.up, true));
        String str = "已领取奖励";
        if (zz() || this.n.i()) {
            com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar = this.rn;
            if (iM2 > 0) {
                str = iM2 + "s";
            }
            upVar.j(false, str, "跳过", false, true);
        } else {
            com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar2 = this.rn;
            if (iM2 > 0) {
                str = iM2 + "s";
            }
            upVar2.j(false, str, null, false, false);
        }
        this.n.xt(iM);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.wq.rn()) {
            return;
        }
        this.n.j(i, i2, intent);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        cw cwVar;
        super.onDestroy();
        this.ff.cw();
        List<cw> listJ = com.bytedance.sdk.component.tl.xt.j.j();
        if (listJ == null || listJ.size() == 0 || (cwVar = this.im) == null) {
            return;
        }
        listJ.remove(cwVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (e.i(this.up)) {
            this.n.r(r.xt);
            r.cw = false;
            r.xt = 0;
            r.j = this.n.c();
            cw(0);
        }
        if (e.mi(this.up) && r.r) {
            st();
            r(4);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public String p() {
        return (this.ln == 0 || TextUtils.isEmpty(this.wf)) ? (e.xt(this.up) == 0 || TextUtils.isEmpty(e.j(this.up))) ? "" : e.j(this.up) : this.wf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    @HungeonFlag
    @DungeonFlag
    public void r(final int i) {
        if (!this.w.getAndSet(true)) {
            this.ff.r();
        }
        if (this.m.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.m.put(Integer.valueOf(i), Boolean.TRUE);
        this.gx.cw();
        boolean z = !e.ch(this.up);
        final int iL = l();
        final String strP = p();
        int iRr = rr();
        boolean z2 = iRr == 0;
        if (!z2 || z) {
            cw(j(i, z2, iRr, "reward failed", iL, strP, false));
            cw(i, z2);
        } else {
            cw(i, true);
            v.j().j(xt(i, true), new s.up() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.2
                @Override // com.bytedance.sdk.openadsdk.core.s.up
                public void j(int i2, String str) {
                    TTRewardVideoActivity.this.cw(TTRewardVideoActivity.this.j(i, false, i2, str, iL, strP, false));
                }

                @Override // com.bytedance.sdk.openadsdk.core.s.up
                public void j(a.r rVar) {
                    int iJ = rVar.cw.j();
                    String strXt = rVar.cw.xt();
                    TTRewardVideoActivity.this.cw(rVar.xt ? TTRewardVideoActivity.this.j(i, true, 10111, "reward failed", iJ, strXt, true) : TTRewardVideoActivity.this.j(i, false, 10112, "server refuse", iJ, strXt, true));
                }
            });
        }
    }

    public void ry() {
        if (la.xt(ch(), this.up, true)) {
            if (this.k.j() > this.n.uf()) {
                this.k.j(false);
            }
            int iMax = Math.max(this.n.m(true) - this.k.j(), 0);
            int iM = this.n.m(false) - this.k.j();
            if (this.m.containsKey(0)) {
                iMax = 999;
                iM = 999;
            }
            oq(iM);
            qv(iMax);
            if (this.m.containsKey(0)) {
                cw(0, true);
            }
            this.k.j(this.p);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    protected void s() {
        if (this.cw.getAndSet(true) || this.ff.j() || la.xt(ch(), this.up, true)) {
            return;
        }
        r("onAdClose");
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public void tl(int i) {
        if (!this.m.containsKey(0)) {
            this.xt.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.a.j(TTRewardVideoActivity.this.nd, "当前不满足条件，下次记得看完视频哦～", 1);
                }
            });
        } else if (z.j(this.up)) {
            this.xt.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.a.j(TTRewardVideoActivity.this.nd, "非常抱歉，当前不支持再看一个", 1);
                }
            });
        } else {
            this.ff.cw(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    protected boolean v() {
        return super.v() || this.ff.up();
    }

    public boolean zz() {
        return Math.round(((float) (this.ed.h() + (((long) this.n.z()) * 1000))) / 1000.0f) >= this.n.hl();
    }

    @DungeonFlag
    private JSONObject xt(int i, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 0);
            jSONObject.put(MediationConstant.REWARD_NAME, p());
            jSONObject.put(MediationConstant.REWARD_AMOUNT, l());
            jSONObject.put("network", com.bytedance.sdk.component.utils.ws.cw(v.getContext()));
            jSONObject.put("sdk_version", h.cw);
            jSONObject.put("user_agent", uf.ae());
            jSONObject.put("extra", this.up.ot());
            jSONObject.put("media_extra", this.pz);
            jSONObject.put("video_duration", this.ed.l());
            jSONObject.put("play_start_ts", this.hl);
            jSONObject.put("play_end_ts", System.currentTimeMillis() / 1000);
            jSONObject.put("duration", this.ed.tj());
            jSONObject.put("user_id", this.qa);
            jSONObject.put("trans_id", UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
            jSONObject.put("reward_type", i);
            if (e.r(this.up)) {
                jSONObject.put("show_result", z ? 1 : 0);
            }
            com.bytedance.sdk.openadsdk.av.xt.j(jSONObject);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    protected void cw() {
        cw cwVar = new cw() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.1
            @Override // com.bytedance.sdk.component.tl.j.cw
            public void j(String str, String str2) {
                if (((BaseThemeActivity) TTRewardVideoActivity.this).up != null) {
                    String strEj = ((BaseThemeActivity) TTRewardVideoActivity.this).up.ej();
                    if (TextUtils.equals(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW, str) && TextUtils.equals(str2, strEj)) {
                        TTRewardVideoActivity.this.xp.set(true);
                    }
                }
            }
        };
        this.im = cwVar;
        com.bytedance.sdk.component.tl.xt.j.j(cwVar);
        super.cw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    protected void j(Intent intent) {
        super.j(intent);
        if (intent == null) {
            return;
        }
        this.pz = intent.getStringExtra("media_extra");
        this.qa = intent.getStringExtra("user_id");
        this.wf = intent.getStringExtra(MediationConstant.REWARD_NAME);
        this.ln = intent.getIntExtra(MediationConstant.REWARD_AMOUNT, 0);
        this.ff.j(intent.getBooleanExtra("is_play_again", false));
        this.ff.j(intent.getIntExtra("play_again_count", 0));
        this.ff.xt(intent.getBooleanExtra("custom_play_again", false));
        this.ff.xt(intent.getIntExtra("source_rit_id", 0));
        this.ff.j(intent.getStringExtra("reward_again_name"));
        this.ff.xt(intent.getStringExtra("reward_again_amount"));
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    @HungeonFlag
    @DungeonFlag
    public void cw(int i) {
        if (i != 0) {
            r(i);
            return;
        }
        if (this.n.uf() > 0) {
            return;
        }
        if ((!e.s(this.up) || this.tl.get()) && this.n.la()) {
            r(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void cw(boolean r4) {
        /*
            r3 = this;
            boolean r0 = r3.ch
            r1 = 1
            r2 = -1
            if (r0 != 0) goto La
            if (r4 == 0) goto L17
            r4 = 0
            goto L18
        La:
            com.bytedance.sdk.openadsdk.core.p.oq r4 = com.bytedance.sdk.openadsdk.core.v.xt()
            int r4 = r4.mp()
            if (r4 != r1) goto L17
            r4 = 2000(0x7d0, float:2.803E-42)
            goto L18
        L17:
            r4 = -1
        L18:
            com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j r0 = r3.ff
            boolean r0 = r0.j()
            if (r0 == 0) goto L21
            goto L22
        L21:
            r2 = r4
        L22:
            if (r2 < 0) goto L4f
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.f
            boolean r4 = r4.get()
            if (r4 != 0) goto L4f
            if (r2 != 0) goto L44
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.f
            boolean r4 = r4.getAndSet(r1)
            if (r4 != 0) goto L4f
            com.bytedance.sdk.openadsdk.core.component.reward.j.up r4 = com.bytedance.sdk.openadsdk.core.component.reward.j.up.j()
            int r0 = r3.rh
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r4.j(r0)
            return
        L44:
            com.bytedance.sdk.component.utils.l r4 = r3.xt
            com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity$5 r0 = new com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity$5
            r0.<init>()
            long r1 = (long) r2
            r4.postDelayed(r0, r1)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.cw(boolean):void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    protected boolean j(Bundle bundle) {
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        xtVarJ.j("is_reward_deep_link_to_live", false);
        xtVarJ.j("click_to_live_duration", System.currentTimeMillis());
        return super.j(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    protected void r(String str) {
        j(str, (Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(Bundle bundle) {
        int i = bundle.getInt("callback_extra_key_reward_type");
        if (i == 0) {
            j("onRewardVerify", bundle);
        }
        j("onRewardArrived", bundle);
        this.gx.j(bundle);
        this.n.j(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public Bundle j(int i, boolean z, int i2, String str, int i3, String str2, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("callback_extra_key_reward_valid", z);
        bundle.putInt("callback_extra_key_reward_type", i);
        bundle.putInt("callback_extra_key_reward_amount", i3);
        bundle.putString("callback_extra_key_reward_name", str2);
        bundle.putFloat("callback_extra_key_reward_propose", e.j(this.up, i));
        bundle.putBoolean("callback_extra_key_is_server_verify", z2);
        if (!z) {
            bundle.putInt("callback_extra_key_error_code", i2);
            bundle.putString("callback_extra_key_error_msg", str);
        }
        if (i == 0 && e.ae(this.up) && this.ed.tj() >= e.oq(this.up)) {
            bundle.putBoolean("callback_extra_key_video_complete_reward", true);
        }
        return bundle;
    }

    private void cw(int i, boolean z) {
        if (i == 0) {
            this.la.jy();
            this.f8123c.xt(z);
            kc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public void j() {
        if (!this.k.up() && this.m.containsKey(0) && this.ff.cw(2)) {
            return;
        }
        super.j();
    }

    private void j(String str, Bundle bundle) {
        com.bytedance.sdk.openadsdk.core.component.reward.j.j(0, this.ff.j() ? rh.j(this.ol) : this.ol, str, bundle);
    }
}
