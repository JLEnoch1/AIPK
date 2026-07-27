package com.bytedance.sdk.openadsdk.core.activity.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.dislike.ui.j;
import com.bytedance.sdk.openadsdk.core.jy.up;
import com.bytedance.sdk.openadsdk.core.qv.cw.cw;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.g.r;
import com.bytedance.sdk.openadsdk.core.ugeno.g.xt;
import com.bytedance.sdk.openadsdk.core.ugeno.oq;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.res.layout.TTViewStub;
import com.umeng.analytics.pro.cj;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class TTNativePageActivity extends BaseLandingPageActivity implements l.j {
    private static WeakReference<cw> ae;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8113a;
    private TTViewStub av;
    private TTViewStub az;
    private boolean ch;
    private r f;
    private ImageView g;
    private long gq;
    private int h;
    private ImageView i;
    private TTViewStub jy;
    private Activity kt;
    private boolean l;
    j m;
    private TextView oq;
    private int p;
    private TextView qv;
    private FrameLayout s;
    private FrameLayout tj;
    private ImageView tl;
    private xt v;
    private Context vl;
    private up w;
    private TTViewStub ws;
    private com.bytedance.sdk.openadsdk.core.ugeno.cw.j x;
    private AtomicBoolean mi = new AtomicBoolean(true);
    private boolean la = true;
    private final l rn = new l(Looper.getMainLooper(), this);
    private String wq = "立即下载";

    private void ae() {
        if (!oq.tl(this.up)) {
            g();
            return;
        }
        com.bytedance.sdk.openadsdk.core.ugeno.cw.j jVar = new com.bytedance.sdk.openadsdk.core.ugeno.cw.j(this, this.tj, this.w, this.up, this.cw, this.r, tl());
        this.x = jVar;
        jVar.j(new com.bytedance.sdk.openadsdk.core.ugeno.r.j() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.r.j
            public void j(int i) {
                TTNativePageActivity.this.j(i);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.r.j
            public void j(View view) {
            }
        });
        this.x.j();
    }

    private void g() {
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVarP = this.up.p();
        if (jVarP == null) {
            return;
        }
        int iR = jVarP.r();
        if (iR == 2) {
            r rVar = new r(this.vl, this.tj, this.w, this.up, this.cw, this.r);
            this.f = rVar;
            rVar.jy();
            return;
        }
        if (iR == 3) {
            xt xtVar = new xt(this.vl, this.tj, this.w, this.up, this.cw, this.r);
            this.v = xtVar;
            xtVar.xt(false);
            this.v.jy();
            if (TextUtils.equals(jVarP.j(), "3")) {
                return;
            }
            final ImageView imageView = new ImageView(this.vl);
            float fCw = ed.cw(this.vl, 18.0f);
            float fCw2 = ed.cw(this.vl, 18.0f);
            int i = (int) fCw;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
            layoutParams.gravity = 53;
            int i2 = (int) fCw2;
            layoutParams.setMargins(i2, i2, i2, i2);
            this.s.addView(imageView, layoutParams);
            kt.j(this.vl, "tt_unmute", imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.ch = !r3.ch;
                    kt.j(TTNativePageActivity.this.vl, TTNativePageActivity.this.ch ? "tt_mute" : "tt_unmute", imageView);
                    TTNativePageActivity.this.v.cw(TTNativePageActivity.this.ch);
                }
            });
        }
    }

    private void jy() {
        this.p = 0;
        if (this.f8113a) {
            this.p = com.bytedance.sdk.openadsdk.core.tl.r.j;
        } else if (this.l && !com.bytedance.sdk.openadsdk.core.tl.r.r) {
            this.p = e.ws(this.up);
        }
        cw(this.p);
        if (this.p > 0 && !this.rn.hasMessages(10)) {
            if (this.f8113a) {
                this.rn.sendEmptyMessageDelayed(10, 1000L);
            } else if (this.l) {
                this.rn.sendEmptyMessageDelayed(10, 1000L);
            }
        }
    }

    private void m() {
        this.l = e.mi(this.up);
        boolean zW = e.w(this.up);
        this.f8113a = zW;
        if (this.l) {
            if (!com.bytedance.sdk.openadsdk.core.tl.r.r) {
                this.f8113a = false;
            } else if (zW) {
                this.l = false;
            }
        }
    }

    private void oq() {
        TTViewStub tTViewStub;
        this.s = (FrameLayout) findViewById(2114387640);
        this.tj = (FrameLayout) findViewById(2114387726);
        this.av = (TTViewStub) findViewById(2114387956);
        this.jy = (TTViewStub) findViewById(2114387776);
        this.ws = (TTViewStub) findViewById(2114387798);
        TTViewStub tTViewStub2 = (TTViewStub) findViewById(2114387939);
        this.az = tTViewStub2;
        if (this.f8113a || this.l) {
            if (tTViewStub2 != null) {
                tTViewStub2.setVisibility(0);
            }
            this.i = (ImageView) findViewById(2114387849);
        } else {
            int iP = com.bytedance.sdk.openadsdk.core.oq.i().p();
            if (iP == 0) {
                TTViewStub tTViewStub3 = this.jy;
                if (tTViewStub3 != null) {
                    tTViewStub3.setVisibility(0);
                }
            } else if (iP == 1 && (tTViewStub = this.ws) != null) {
                tTViewStub.setVisibility(0);
            }
        }
        ImageView imageView = (ImageView) findViewById(2114387711);
        this.tl = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.finish();
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(2114387710);
        this.g = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.finish();
                }
            });
        }
        this.oq = (TextView) findViewById(2114387952);
        TextView textView = (TextView) findViewById(2114387633);
        this.qv = textView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTNativePageActivity.this.j();
                }
            });
        }
    }

    private boolean qv() {
        return this.f8113a || this.l;
    }

    private com.bytedance.sdk.openadsdk.core.multipro.xt.j tl() {
        String stringExtra = getIntent().getStringExtra("multi_process_data");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        try {
            return com.bytedance.sdk.openadsdk.core.multipro.xt.j.j(new JSONObject(stringExtra));
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    private void up() {
        n nVar = this.up;
        if (nVar == null || nVar.p() == null || this.up.p().r() != 3) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.playable.xt.j().j(this.up);
    }

    private boolean vl() {
        return n.cw(this.up);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.BaseLandingPageActivity, com.bytedance.sdk.openadsdk.core.activity.base.BaseThemeActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.up == null) {
            return;
        }
        setRequestedOrientation(1);
        this.kt = this;
        this.vl = this;
        getWindow().addFlags(1024);
        try {
            v.j(this.kt);
        } catch (Throwable th) {
            vl.j(th);
        }
        setContentView(com.bytedance.sdk.openadsdk.res.up.uf(this.vl));
        this.gq = System.currentTimeMillis();
        String stringExtra = getIntent().getStringExtra("title");
        up();
        m();
        oq();
        n nVar = this.up;
        if (nVar != null && nVar.gs() != null) {
            this.up.gs().j("landing_page");
        }
        up upVar = new up(this.up);
        this.w = upVar;
        upVar.j(true);
        this.w.j();
        if (this.up != null) {
            ae();
        }
        TextView textView = this.oq;
        if (textView != null && !this.f8113a && !this.l) {
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = kt.j(this.kt, "tt_web_title_default");
            }
            textView.setText(stringExtra);
        }
        xt(4);
        com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, getClass().getName());
        if (this.f8113a || this.l) {
            jy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.BaseLandingPageActivity, android.app.Activity
    protected void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        try {
            if (getWindow() != null && (viewGroup = (ViewGroup) getWindow().getDecorView()) != null) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        com.bytedance.sdk.openadsdk.core.ugeno.cw.j jVar = this.x;
        if (jVar != null) {
            jVar.r();
        }
        xt xtVar = this.v;
        if (xtVar != null) {
            xtVar.av();
        }
        up upVar = this.w;
        if (upVar != null) {
            upVar.r();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        com.bytedance.sdk.openadsdk.core.ugeno.cw.j jVar = this.x;
        if (jVar != null) {
            jVar.xt();
        }
        cw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.BaseLandingPageActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        up upVar = this.w;
        if (upVar != null) {
            upVar.cw();
        }
        r();
        com.bytedance.sdk.openadsdk.core.ugeno.cw.j jVar = this.x;
        if (jVar != null) {
            jVar.cw();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        up upVar = this.w;
        if (upVar != null) {
            upVar.j(0);
        }
        if (this.la) {
            this.la = false;
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(cj.r, this.gq);
                jSONObject.put(cj.s, System.currentTimeMillis());
                com.bytedance.sdk.openadsdk.up.j.j(jSONObject, this.up);
            } catch (JSONException e) {
                vl.j(e);
            }
            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, "landingpage", "agg_stay_page", new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.6
                @Override // com.bytedance.sdk.openadsdk.m.j.j
                public void j(JSONObject jSONObject2) throws JSONException {
                    jSONObject2.put("ad_extra_data", jSONObject);
                }
            });
        }
    }

    public void r() {
        if (!qv() || this.rn.hasMessages(10)) {
            return;
        }
        this.rn.sendEmptyMessageDelayed(10, 1000L);
    }

    private void cw(int i) {
        if (i <= 0) {
            if (this.f8113a) {
                ed.j(this.oq, "领取成功");
                return;
            } else {
                if (this.l) {
                    ed.j((View) this.i, 8);
                    ed.j(this.oq, "恭喜你！福利已领取");
                    return;
                }
                return;
            }
        }
        if (this.f8113a) {
            ed.j(this.oq, i + "s后可领取奖励");
            return;
        }
        if (this.l) {
            SpannableString spannableString = new SpannableString("浏览 " + i + "秒 获得更多福利");
            spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), spannableString.length() + (-4), spannableString.length(), 17);
            ed.j(this.oq, spannableString);
        }
    }

    private void xt(int i) {
        if (vl()) {
            ed.j((View) this.g, 4);
        } else {
            if (this.g == null || !vl()) {
                return;
            }
            ed.j((View) this.g, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i) {
        Intent intent;
        WeakReference<cw> weakReference;
        Intent intent2 = getIntent();
        if (intent2 == null) {
            return;
        }
        if (intent2.getBooleanExtra("is_replace_dialog", false) && (weakReference = ae) != null && weakReference.get() != null) {
            ae.get().xt(false);
            ae.get().j(uf.mi(this.up), false);
            ae = null;
        } else {
            if (n.xt(this.up) && uf.up(this.up)) {
                intent = new Intent(this, (Class<?>) TTVideoWebPageActivity.class);
            } else {
                intent = new Intent(this, (Class<?>) TTWebPageActivity.class);
            }
            intent.putExtras(intent2);
            try {
                com.bytedance.sdk.component.utils.xt.j(this.kt, intent, null);
            } catch (Throwable th) {
                vl.xt("TTNativePageActivity", th);
            }
        }
        finish();
    }

    void xt() {
        j jVar = new j(this.kt, this.up.gs(), this.cw, true);
        this.m = jVar;
        com.bytedance.sdk.openadsdk.core.dislike.cw.j(this.kt, this.up, jVar);
        this.m.j(new j.InterfaceC0332j() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
            public void j() {
                TTNativePageActivity.this.cw();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
            public void xt() {
                TTNativePageActivity.this.r();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
            public void j(int i, String str, boolean z) {
                TTNativePageActivity.this.r();
            }
        });
    }

    public void cw() {
        if (qv()) {
            this.rn.removeMessages(10);
        }
    }

    protected void j() {
        if (this.up == null || isFinishing()) {
            return;
        }
        if (this.m == null) {
            xt();
        }
        this.m.j();
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what == 10 && qv()) {
            int i = this.h + 1;
            this.h = i;
            if (this.f8113a) {
                com.bytedance.sdk.openadsdk.core.tl.r.xt = i;
            }
            int iMax = Math.max(0, this.p - i);
            cw(iMax);
            if (iMax <= 0 && this.l) {
                com.bytedance.sdk.openadsdk.core.tl.r.r = true;
            }
            this.rn.sendEmptyMessageDelayed(10, 1000L);
        }
    }

    public static void j(cw cwVar) {
        ae = new WeakReference<>(cwVar);
    }
}
