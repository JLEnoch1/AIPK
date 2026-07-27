package com.bytedance.sdk.openadsdk.core.activity.base;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.component.reward.view.ugen.UgenBanner;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.up;
import com.bytedance.sdk.openadsdk.core.ugeno.m.j;
import com.bytedance.sdk.openadsdk.core.xt.xt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: loaded from: classes3.dex */
public class BaseLandingPageActivity extends BaseThemeActivity {
    private boolean ae;
    protected String cw;
    protected String j;
    private UgenBanner m;
    protected int r;
    protected String xt;

    private j j() {
        i iVarM125if = this.up.m125if();
        if (iVarM125if == null) {
            return null;
        }
        String strM = iVarM125if.m();
        if (TextUtils.isEmpty(strM)) {
            return null;
        }
        j jVar = new j();
        jVar.cw(strM);
        jVar.xt(iVarM125if.ae());
        jVar.j(strM);
        return jVar;
    }

    private boolean xt() {
        i iVarM125if = this.up.m125if();
        if (iVarM125if == null) {
            return false;
        }
        iVarM125if.j(true);
        int iCw = iVarM125if.cw();
        return (iCw == 1 || iCw == 2) && !this.ae;
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.BaseThemeActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.cw = intent.getStringExtra("event_tag");
        this.j = intent.getStringExtra(MediationConstant.EXTRA_ADID);
        this.xt = intent.getStringExtra(MediationConstant.EXTRA_LOG_EXTRA);
        this.r = intent.getIntExtra("source", -1);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        i iVarM125if;
        super.onDestroy();
        UgenBanner ugenBanner = this.m;
        if (ugenBanner != null) {
            ugenBanner.j();
        }
        n nVar = this.up;
        if (nVar == null || (iVarM125if = nVar.m125if()) == null) {
            return;
        }
        iVarM125if.j(false);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.up == null || !xt()) {
            return;
        }
        if (this.m == null) {
            this.m = new UgenBanner(this);
        }
        addContentView(this.m, new ViewGroup.LayoutParams(-1, -2));
        this.ae = true;
        up upVarBy = this.up.by();
        String strCw = upVarBy != null ? upVarBy.cw() : this.up.rs();
        this.m.setTopMargin(ed.cw(this, 50.0f));
        this.m.j(j(), this.up, new xt(this, this.up, this.cw, this.r), strCw, this.up.hw(), "立即打开", true);
    }
}
