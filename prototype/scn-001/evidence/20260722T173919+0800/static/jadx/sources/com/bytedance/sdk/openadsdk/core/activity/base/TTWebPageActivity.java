package com.bytedance.sdk.openadsdk.core.activity.base;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.av.j;
import com.bytedance.sdk.openadsdk.core.av.r;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.dislike.ui.j;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.playable.xt.xt;
import com.bytedance.sdk.openadsdk.core.qv.cw.oq;
import com.bytedance.sdk.openadsdk.core.qv.cw.up;
import com.bytedance.sdk.openadsdk.core.qv.tl;
import com.bytedance.sdk.openadsdk.core.qv.xt.cw;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.a;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.kt;
import com.bytedance.sdk.openadsdk.core.rn.m;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.m;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.res.layout.TTViewStub;
import com.bytedance.sdk.openadsdk.widget.TTProgressBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class TTWebPageActivity extends BaseLandingPageActivity implements l.j, r {
    private static final String tl = "TTWebPageActivity";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f8117a;
    com.bytedance.sdk.openadsdk.core.jy.r ae;
    private TextView av;
    private TextView az;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.widget.j.r f8119c;
    private Button ch;
    private TTViewStub f;
    private SSWebView g;
    private boolean gx;
    private String h;
    private xt hh;
    private TextView i;
    private TextView jy;
    private Context kt;
    private rn l;
    com.bytedance.sdk.openadsdk.core.dislike.ui.j m;
    private ImageView mi;
    private boolean n;
    private int nd;
    private ImageView oq;
    private boolean p;
    private ImageView qv;
    private int rh;
    private Activity rn;
    private TTProgressBar s;
    private TTViewStub tj;
    private cw uf;
    private TTViewStub v;
    private TextView vl;
    private LinearLayout w;
    private com.bytedance.sdk.openadsdk.jy.r wq;
    private TextView ws;
    private TTViewStub x;
    private boolean z;
    private AtomicBoolean la = new AtomicBoolean(true);
    private JSONArray gq = null;
    private final Map<String, cw> ed = Collections.synchronizedMap(new HashMap());
    private final l ol = new l(Looper.getMainLooper(), this);
    private String hl = "立即下载";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.qv.xt.j f8118b = new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.12
        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void cw(long j2, long j3, String str, String str2) {
            TTWebPageActivity.this.j("下载失败");
            if (j2 > 0) {
                j.C0308j.j(TTWebPageActivity.this.j, 4, (int) ((j3 * 100) / j2));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j() {
            TTWebPageActivity tTWebPageActivity = TTWebPageActivity.this;
            tTWebPageActivity.j(tTWebPageActivity.ae());
            j.C0308j.j(TTWebPageActivity.this.j, 1, 0);
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void xt(long j2, long j3, String str, String str2) {
            TTWebPageActivity.this.j("暂停");
            if (j2 > 0) {
                j.C0308j.j(TTWebPageActivity.this.j, 2, (int) ((j3 * 100) / j2));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j(long j2, long j3, String str, String str2) {
            TTWebPageActivity.this.j("下载中...");
            String unused = TTWebPageActivity.tl;
            if (j2 > 0) {
                j.C0308j.j(TTWebPageActivity.this.j, 3, (int) ((j3 * 100) / j2));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j(long j2, String str, String str2) {
            TTWebPageActivity.this.j("点击安装");
            j.C0308j.j(TTWebPageActivity.this.j, 5, 100);
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j(String str, String str2) {
            TTWebPageActivity.this.j("点击打开");
            j.C0308j.j(TTWebPageActivity.this.j, 6, 100);
        }
    };

    public static class j implements DownloadListener {
        private Context cw;
        private Map<String, cw> j;
        private String r;
        private n xt;

        j(Map<String, cw> map, n nVar, Context context, String str) {
            this.j = map;
            this.xt = nVar;
            this.cw = context;
            this.r = str;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            Map<String, cw> map = this.j;
            if (map == null || !map.containsKey(str)) {
                cw cwVarJ = tl.j(this.cw, str, this.xt, this.r);
                cwVarJ.j(oq.j(this.xt));
                this.j.put(str, cwVarJ);
                cwVarJ.j(uf.mi(this.xt), false);
                return;
            }
            cw cwVar = this.j.get(str);
            if (cwVar != null) {
                cwVar.j(uf.mi(this.xt), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av() {
        if (!ws() || this.ol.hasMessages(10)) {
            return;
        }
        this.ol.sendEmptyMessageDelayed(10, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void az() {
        if (ws()) {
            this.ol.removeMessages(10);
        }
    }

    private void jy() {
        this.nd = 0;
        if (this.gx) {
            this.nd = com.bytedance.sdk.openadsdk.core.tl.r.j;
        } else if (this.n && !com.bytedance.sdk.openadsdk.core.tl.r.r) {
            this.nd = e.ws(this.up);
        }
        xt(this.nd);
        if (this.nd > 0 && !this.ol.hasMessages(10)) {
            if (this.gx) {
                this.ol.sendEmptyMessageDelayed(10, 1000L);
            } else if (this.n) {
                this.ol.sendEmptyMessageDelayed(10, 1000L);
            }
        }
    }

    private void qv() {
        if (this.up == null) {
            return;
        }
        JSONArray jSONArrayXt = xt(this.h);
        int iG = uf.g(this.up);
        int iTl = uf.tl(this.up);
        s<com.bytedance.sdk.openadsdk.core.jy.j> sVarJ = v.j();
        if (jSONArrayXt == null || sVarJ == null || iG <= 0 || iTl <= 0) {
            return;
        }
        nd ndVar = new nd();
        ndVar.up = jSONArrayXt;
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr = this.up.rr();
        if (xtVarRr == null) {
            return;
        }
        sVarJ.j(a.xt(xtVarRr).cw(6).j(), ndVar, iTl, new s.xt() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.s.xt
            public void j(int i, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar) {
                TTWebPageActivity.this.j(0);
                xtVar.j(i);
                com.bytedance.sdk.openadsdk.core.tj.xt.j(xtVar);
            }

            @Override // com.bytedance.sdk.openadsdk.core.s.xt
            public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar) {
                if (jVar != null) {
                    try {
                        TTWebPageActivity.this.la.set(false);
                        TTWebPageActivity.this.l.j(jVar.cw());
                    } catch (Exception unused) {
                        TTWebPageActivity.this.j(0);
                    }
                }
            }
        });
    }

    private void vl() {
        this.n = e.mi(this.up);
        boolean z = e.w(this.up) && !com.bytedance.sdk.openadsdk.core.tl.r.cw;
        this.gx = z;
        if (this.n) {
            if (!com.bytedance.sdk.openadsdk.core.tl.r.r) {
                this.gx = false;
            } else if (z) {
                this.n = false;
            }
        }
    }

    private boolean ws() {
        return this.gx || this.n;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        xt xtVar = this.hh;
        if (xtVar != null) {
            xtVar.j(this.rn, this.up);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        try {
            if ((n.cw(this.up) || com.bytedance.sdk.openadsdk.core.tj.rn.j(this.up)) && ed.j(this.g)) {
                return;
            }
            xt xtVar = this.hh;
            if (xtVar == null || !xtVar.xt(this.rn, this.up)) {
                super.onBackPressed();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m();
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.BaseLandingPageActivity, com.bytedance.sdk.openadsdk.core.activity.base.BaseThemeActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.up == null) {
            return;
        }
        this.rn = this;
        this.kt = this;
        try {
            v.j(this);
        } catch (Throwable unused) {
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        setContentView(tl());
        Intent intent = getIntent();
        com.bytedance.sdk.openadsdk.core.playable.xt.j().j(this.up);
        vl();
        g();
        if (this.g != null) {
            com.bytedance.sdk.openadsdk.core.widget.j.xt.j(this.kt).j(false).xt(false).j(this.g);
        }
        this.p = intent.getBooleanExtra("is_outer_click", false);
        String stringExtra = intent.getStringExtra("url");
        this.h = stringExtra;
        this.h = uf.xt(this.up, stringExtra);
        String stringExtra2 = intent.getStringExtra("title");
        n nVar = this.up;
        if (nVar != null && nVar.gs() != null) {
            this.up.gs().j("landing_page");
        }
        this.z = intent.getBooleanExtra("has_phone_num_status", false);
        cw(this.up);
        SSWebView sSWebView = this.g;
        if (sSWebView != null) {
            Context applicationContext = getApplicationContext();
            n nVar2 = this.up;
            sSWebView.addJavascriptInterface(new com.bytedance.sdk.openadsdk.core.la.xt.j(sSWebView, applicationContext, (nVar2 != null && nVar2.cw()) || this.z, this.up), "CCWifiJSBridge");
            this.ae = new com.bytedance.sdk.openadsdk.core.jy.r(this.up, this.g).xt(true).xt(jCurrentTimeMillis).r(this.g.getCreateDuration());
            r();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adid", this.j);
            jSONObject.put("url", stringExtra);
            jSONObject.put("web_title", stringExtra2);
            jSONObject.put("is_multi_process", com.bytedance.sdk.openadsdk.core.multipro.xt.cw());
            jSONObject.put("event_tag", this.cw);
        } catch (JSONException unused2) {
        }
        this.ae.j(jSONObject);
        oq();
        com.bytedance.sdk.openadsdk.core.widget.j.r rVar = new com.bytedance.sdk.openadsdk.core.widget.j.r(this.kt, this.l, this.j, this.ae, this.wq) { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTWebPageActivity.this.s == null || TTWebPageActivity.this.isFinishing()) {
                        return;
                    }
                    TTWebPageActivity.this.s.setVisibility(8);
                } catch (Throwable unused3) {
                }
            }
        };
        this.f8119c = rVar;
        this.g.setWebViewClient(rVar);
        SSWebView sSWebView2 = this.g;
        if (sSWebView2 != null) {
            kt.j(sSWebView2, h.xt, n.r(this.up));
        }
        this.g.setMixedContentMode(0);
        this.g.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.j.cw(this.l, this.ae) { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.j.cw, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTWebPageActivity.this.s == null || TTWebPageActivity.this.isFinishing()) {
                    return;
                }
                if (i == 100 && TTWebPageActivity.this.s.isShown()) {
                    TTWebPageActivity.this.s.setVisibility(8);
                } else {
                    TTWebPageActivity.this.s.setProgress(i);
                }
            }
        });
        this.g.setDownloadListener(new j(this.ed, this.up, this.kt, this.cw));
        TextView textView = this.vl;
        if (textView != null && !this.gx && !this.n) {
            if (TextUtils.isEmpty(stringExtra2)) {
                stringExtra2 = com.bytedance.sdk.component.utils.kt.j(this.rn, "tt_web_title_default");
            }
            textView.setText(stringExtra2);
        }
        TextView textView2 = this.av;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebPageActivity tTWebPageActivity = TTWebPageActivity.this;
                    tTWebPageActivity.j(tTWebPageActivity.up);
                }
            });
        }
        TextView textView3 = this.i;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebPageActivity tTWebPageActivity = TTWebPageActivity.this;
                    tTWebPageActivity.xt(tTWebPageActivity.up);
                }
            });
        }
        m();
        j(4);
        com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, getClass().getName());
        this.g.setVisibility(0);
        this.ae.cw(System.currentTimeMillis());
        this.g.loadUrl(this.h);
        com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.up);
        if (this.gx || this.n) {
            jy();
        }
        this.hh = new xt(this.ae.j());
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.BaseLandingPageActivity, android.app.Activity
    protected void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.ae;
        if (rVar != null) {
            rVar.ae();
        }
        try {
            if (getWindow() != null && (viewGroup = (ViewGroup) getWindow().getDecorView()) != null) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable unused) {
        }
        SSWebView sSWebView = this.g;
        if (sSWebView != null) {
            c.j(this.kt, sSWebView);
            c.j(this.g);
        }
        this.g = null;
        com.bytedance.sdk.openadsdk.jy.r rVar2 = this.wq;
        if (rVar2 != null) {
            rVar2.r();
        }
        rn rnVar = this.l;
        if (rnVar != null) {
            rnVar.l();
        }
        cw cwVar = this.uf;
        if (cwVar != null) {
            cwVar.xt();
        }
        Map<String, cw> map = this.ed;
        if (map != null) {
            for (Map.Entry<String, cw> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().xt();
                }
            }
            this.ed.clear();
        }
        com.bytedance.sdk.openadsdk.core.jy.r rVar3 = this.ae;
        if (rVar3 != null) {
            rVar3.m();
        }
        com.bytedance.sdk.openadsdk.core.playable.xt.j().xt(this.up);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        xt xtVar = this.hh;
        if (xtVar != null) {
            xtVar.j(i);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        rn rnVar = this.l;
        if (rnVar != null) {
            rnVar.a();
        }
        Map<String, cw> map = this.ed;
        if (map != null) {
            for (Map.Entry<String, cw> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue();
                }
            }
        }
        com.bytedance.sdk.openadsdk.core.widget.j.r rVar = this.f8119c;
        if (rVar != null) {
            rVar.cw();
        }
        az();
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.BaseLandingPageActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rn rnVar = this.l;
        if (rnVar != null) {
            rnVar.s();
            this.l.j(new SSWebView.xt() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.4
                @Override // com.bytedance.sdk.component.widget.SSWebView.xt
                public void j(int i) {
                    TTWebPageActivity.this.l.j(i);
                }
            });
        }
        cw cwVar = this.uf;
        if (cwVar != null) {
            cwVar.j();
        }
        Map<String, cw> map = this.ed;
        if (map != null) {
            for (Map.Entry<String, cw> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().j();
                }
            }
        }
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.ae;
        if (rVar != null) {
            rVar.r();
        }
        com.bytedance.sdk.openadsdk.core.widget.j.r rVar2 = this.f8119c;
        if (rVar2 != null) {
            rVar2.xt(true);
        }
        qv();
        av();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.ae;
        if (rVar != null) {
            rVar.up();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ae() {
        n nVar = this.up;
        if (nVar != null && !TextUtils.isEmpty(nVar.sf())) {
            this.hl = this.up.sf();
        }
        return this.hl;
    }

    private void g() {
        TTViewStub tTViewStub;
        if (this.gx || this.n) {
            TTViewStub tTViewStub2 = this.v;
            if (tTViewStub2 != null) {
                tTViewStub2.setVisibility(0);
            }
            this.mi = (ImageView) findViewById(2114387849);
        } else {
            n nVar = this.up;
            if (nVar == null || !nVar.jy()) {
                int iP = com.bytedance.sdk.openadsdk.core.oq.i().p();
                if (iP == 0) {
                    TTViewStub tTViewStub3 = this.tj;
                    if (tTViewStub3 != null) {
                        tTViewStub3.setVisibility(0);
                    }
                } else if (iP == 1 && (tTViewStub = this.f) != null) {
                    tTViewStub.setVisibility(0);
                }
            } else {
                TTViewStub tTViewStub4 = this.tj;
                if (tTViewStub4 != null) {
                    tTViewStub4.setVisibility(8);
                }
                TTViewStub tTViewStub5 = this.f;
                if (tTViewStub5 != null) {
                    tTViewStub5.setVisibility(8);
                }
            }
        }
        ImageView imageView = (ImageView) findViewById(2114387711);
        this.oq = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.14
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ed.j(TTWebPageActivity.this.g)) {
                        return;
                    }
                    if (TTWebPageActivity.this.hh != null) {
                        TTWebPageActivity.this.hh.j(0);
                    }
                    TTWebPageActivity.this.onBackPressed();
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(2114387710);
        this.qv = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebPageActivity.this.finish();
                }
            });
        }
        this.vl = (TextView) findViewById(2114387952);
        this.jy = (TextView) findViewById(2114387633);
        this.ws = (TextView) findViewById(2114387616);
        this.az = (TextView) findViewById(2114387707);
        this.av = (TextView) findViewById(2114387604);
        this.i = (TextView) findViewById(2114387706);
        this.w = (LinearLayout) findViewById(2114387682);
        TextView textView = this.jy;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebPageActivity.this.j();
                }
            });
        }
    }

    private void m() {
        n nVar = this.up;
        if (nVar == null || nVar.jl() != 4) {
            return;
        }
        TTViewStub tTViewStub = this.x;
        if (tTViewStub != null) {
            tTViewStub.setVisibility(0);
        }
        Button button = (Button) findViewById(2114387735);
        this.ch = button;
        if (button != null) {
            j(ae());
            if (this.uf == null) {
                cw cwVarJ = tl.j((Context) this.rn, this.up, TextUtils.isEmpty(this.cw) ? uf.j(this.r) : this.cw, false);
                this.uf = cwVarJ;
                cwVarJ.j(oq.j(this.up));
                this.uf.j(this.f8118b, false);
            }
            this.uf.j(this.rn);
            cw cwVar = this.uf;
            if (cwVar instanceof up) {
                ((up) cwVar).m(true);
            }
            com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(this.rn, this.up, "embeded_ad_landingpage", this.r);
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(true);
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(true);
            this.ch.setOnClickListener(jVar);
            this.ch.setOnTouchListener(jVar);
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.uf);
        }
    }

    private void oq() {
        if (this.g == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.up);
        rn rnVar = new rn(this.rn);
        this.l = rnVar;
        rnVar.r(this.p);
        this.l.xt(this.g).j(this.up).cw(arrayList).xt(this.j).cw(this.xt).cw(this.r).j(this.cw).r(uf.av(this.up)).j(this.g).j(true).xt(oq.j(this.up)).j(this);
    }

    private void r() {
        n nVar = this.up;
        if (nVar == null) {
            return;
        }
        this.wq = com.bytedance.sdk.openadsdk.jy.r.j(this.kt, nVar, this.h);
    }

    private View tl() {
        Activity activity = this.rn;
        if (activity == null) {
            return null;
        }
        Resources resources = activity.getResources();
        this.f8117a = new LinearLayout(this.rn);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        this.f8117a.setOrientation(1);
        this.f8117a.setLayoutParams(layoutParams);
        TTViewStub tTViewStub = new TTViewStub(this.kt, new com.bytedance.sdk.openadsdk.res.layout.j.xt());
        this.tj = tTViewStub;
        tTViewStub.setId(2114387776);
        this.f8117a.addView(this.tj, new LinearLayout.LayoutParams(-1, -2));
        TTViewStub tTViewStub2 = new TTViewStub(this.kt, new com.bytedance.sdk.openadsdk.res.layout.j.cw());
        this.f = tTViewStub2;
        tTViewStub2.setId(2114387798);
        this.f8117a.addView(this.f, new LinearLayout.LayoutParams(-1, -2));
        TTViewStub tTViewStub3 = new TTViewStub(this.kt, new com.bytedance.sdk.openadsdk.res.layout.j.r());
        this.v = tTViewStub3;
        tTViewStub3.setId(2114387939);
        this.f8117a.addView(this.v, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(this.rn);
        this.f8117a.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        SSWebView sSWebView = new SSWebView(this.rn);
        this.g = sSWebView;
        sSWebView.setMaterialMeta(com.bytedance.sdk.openadsdk.core.rn.rn.j(this.up));
        this.g.setId(2114387739);
        this.g.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.g);
        TTViewStub tTViewStub4 = new TTViewStub(this.kt, new com.bytedance.sdk.openadsdk.res.layout.j.j());
        this.x = tTViewStub4;
        tTViewStub4.setId(2114387956);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        layoutParams2.gravity = 81;
        frameLayout.addView(this.x, layoutParams2);
        TTProgressBar tTProgressBar = new TTProgressBar(this.rn, null, R.style.Widget.ProgressBar.Horizontal);
        this.s = tTProgressBar;
        tTProgressBar.setId(2114387928);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics()));
        layoutParams3.gravity = 49;
        this.s.setLayoutParams(layoutParams3);
        this.s.setProgress(1);
        this.s.setProgressDrawable(com.bytedance.sdk.component.utils.kt.cw(this.rn, "tt_browser_progress_style"));
        frameLayout.addView(this.s);
        return this.f8117a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void up() {
        int iW = tj.w(this.up);
        n nVar = this.up;
        if (nVar != null) {
            if (nVar.jl() == 4 || iW != 0) {
                if (this.uf == null) {
                    cw cwVarJ = tl.j((Context) this.rn, this.up, TextUtils.isEmpty(this.cw) ? uf.j(this.r) : this.cw, false);
                    this.uf = cwVarJ;
                    cwVarJ.j(oq.j(this.up));
                    this.uf.j(this.f8118b, false);
                }
                this.uf.j(this.rn);
                cw cwVar = this.uf;
                if (cwVar instanceof up) {
                    ((up) cwVar).m(true);
                    ((up) this.uf).tl().j(false);
                }
                com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(this.rn, this.up, "embeded_ad_landingpage", this.r);
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(true);
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(true);
                this.uf.j(this.up, false);
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.uf);
            }
        }
    }

    private void cw(n nVar) {
        LinearLayout linearLayout = this.w;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
            return;
        }
        if (this.up == null) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        String strOv = nVar.ov();
        if (TextUtils.isEmpty(strOv)) {
            LinearLayout linearLayout2 = this.w;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(strOv)) {
                return;
            }
            m mVarUp = com.bytedance.sdk.openadsdk.core.j.up(new JSONObject(strOv));
            if (mVarUp == null) {
                LinearLayout linearLayout3 = this.w;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(mVarUp.jy())) {
                LinearLayout linearLayout4 = this.w;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                    return;
                }
                return;
            }
            LinearLayout linearLayout5 = this.w;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(0);
            }
            String strUp = mVarUp.up();
            String strAe = mVarUp.ae();
            String strWs = mVarUp.ws();
            if (TextUtils.isEmpty(strWs)) {
                strWs = oq.xt(nVar);
            }
            if (this.ws != null) {
                this.ws.setText(String.format(com.bytedance.sdk.component.utils.kt.j(this.kt, "tt_open_app_detail_developer"), strAe));
            }
            if (this.az != null) {
                this.az.setText(String.format(com.bytedance.sdk.component.utils.kt.j(this.kt, "tt_open_landing_page_app_name"), strWs, strUp));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(n nVar) {
        if (nVar == null) {
            return;
        }
        String strOv = nVar.ov();
        az();
        com.bytedance.sdk.openadsdk.core.rn.m.j(this.kt, nVar.fs(), new m.j() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.11
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
                TTWebPageActivity.this.av();
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                TTWebPageActivity.this.av();
                TTWebPageActivity.this.up();
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
                TTWebPageActivity.this.av();
            }
        }, strOv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(n nVar) {
        if (nVar == null) {
            return;
        }
        String strOv = nVar.ov();
        az();
        com.bytedance.sdk.openadsdk.core.rn.m.j(this.kt, nVar.fs(), strOv, new m.j() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.10
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
                TTWebPageActivity.this.av();
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                TTWebPageActivity.this.av();
                TTWebPageActivity.this.up();
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
                TTWebPageActivity.this.av();
            }
        });
    }

    private JSONArray xt(String str) {
        int i;
        JSONArray jSONArray = this.gq;
        if (jSONArray != null && jSONArray.length() > 0) {
            return this.gq;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?id=");
        int iIndexOf2 = str.indexOf("&");
        if (iIndexOf == -1 || iIndexOf2 == -1 || (i = iIndexOf + 4) >= iIndexOf2) {
            return null;
        }
        String strSubstring = str.substring(i, iIndexOf2);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(strSubstring);
        return jSONArray2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.ch) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.13
            @Override // java.lang.Runnable
            public void run() {
                if (TTWebPageActivity.this.ch == null || TTWebPageActivity.this.isFinishing()) {
                    return;
                }
                TTWebPageActivity.this.ch.setText(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i) {
        if (n.cw(this.up)) {
            ed.j((View) this.qv, 4);
        } else if (n.cw(this.up)) {
            ed.j((View) this.qv, i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.r
    public void j(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.gq = jSONArray;
        qv();
    }

    void xt() {
        try {
            com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar = new com.bytedance.sdk.openadsdk.core.dislike.ui.j(this.rn, this.up.gs(), this.cw, true);
            this.m = jVar;
            com.bytedance.sdk.openadsdk.core.dislike.cw.j(this.rn, this.up, jVar);
            this.m.j(new j.InterfaceC0332j() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.6
                @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
                public void j() {
                    TTWebPageActivity.this.az();
                }

                @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
                public void xt() {
                    TTWebPageActivity.this.av();
                }

                @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
                public void j(int i, String str, boolean z) {
                    TTWebPageActivity.this.av();
                }
            });
        } catch (Exception e) {
            vl.cw(e.getMessage());
        }
    }

    protected void j() {
        if (this.up == null || isFinishing()) {
            return;
        }
        if (this.m == null) {
            xt();
        }
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar = this.m;
        if (jVar != null) {
            jVar.j();
        }
    }

    private void xt(int i) {
        if (i > 0) {
            if (this.gx) {
                ed.j(this.vl, i + "s后可领取奖励");
                return;
            }
            if (this.n) {
                SpannableString spannableString = new SpannableString("浏览 " + i + "秒 获得更多福利");
                spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), spannableString.length() + (-4), spannableString.length(), 17);
                ed.j(this.vl, spannableString);
                return;
            }
            return;
        }
        if (this.gx) {
            ed.j(this.vl, "领取成功");
        } else if (this.n) {
            ed.j((View) this.mi, 8);
            ed.j(this.vl, "恭喜你！福利已领取");
        }
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what == 10 && ws()) {
            int i = this.rh + 1;
            this.rh = i;
            if (this.gx) {
                com.bytedance.sdk.openadsdk.core.tl.r.xt = i;
            }
            int iMax = Math.max(0, this.nd - i);
            xt(iMax);
            if (iMax <= 0 && this.n) {
                com.bytedance.sdk.openadsdk.core.tl.r.r = true;
            }
            this.ol.sendEmptyMessageDelayed(10, 1000L);
        }
    }
}
