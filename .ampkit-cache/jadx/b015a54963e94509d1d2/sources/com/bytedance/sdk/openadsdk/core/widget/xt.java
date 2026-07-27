package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public class xt extends AlertDialog {
    protected static volatile AtomicInteger xt = new AtomicInteger(0);
    private SSWebView ae;
    private Button cw;
    private j g;
    protected Context j;
    private boolean jy;
    private ListView m;
    private String oq;
    private HashMap<String, String> qv;
    private Button r;
    private String tl;
    private ImageView up;
    private List<cw> vl;

    class cw {
        private String cw;
        private String xt;

        cw(String str, String str2) {
            this.xt = str;
            this.cw = str2;
        }

        public String j() {
            return this.xt;
        }

        public String xt() {
            return this.cw;
        }
    }

    public interface j {
        void cw(Dialog dialog);

        void j(Dialog dialog);

        void xt(Dialog dialog);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.xt$xt, reason: collision with other inner class name */
    class C0374xt extends ArrayAdapter<cw> {

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.xt$xt$j */
        class j {
            private TextView cw;
            private ImageView r;
            private TextView xt;

            j() {
            }
        }

        C0374xt(Context context, int i, List<cw> list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            j jVar;
            View view2;
            cw cwVar = (cw) getItem(i);
            if (view == null) {
                RelativeLayout relativeLayout = new RelativeLayout(xt.this.j);
                relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                relativeLayout.setPadding(0, 0, 0, ed.cw(xt.this.j, 17.0f));
                TextView textView = new TextView(xt.this.j);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                int iCw = ed.cw(xt.this.j, 16.0f);
                layoutParams.leftMargin = iCw;
                layoutParams.rightMargin = iCw;
                textView.setGravity(16);
                textView.setId(View.generateViewId());
                textView.setTextColor(Color.parseColor("#161823"));
                textView.setTextSize(16.0f);
                textView.setTypeface(null, 1);
                textView.setPadding(0, ed.cw(xt.this.j, 19.0f), 0, 0);
                textView.setLayoutParams(layoutParams);
                relativeLayout.addView(textView);
                ImageView imageView = new ImageView(xt.this.j);
                imageView.setId(View.generateViewId());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iCw, iCw);
                layoutParams2.topMargin = ed.cw(xt.this.j, 7.0f);
                layoutParams2.addRule(3, textView.getId());
                layoutParams2.addRule(5, textView.getId());
                kt.j(xt.this.j, "tt_open_app_detail_list_item", (View) imageView);
                imageView.setLayoutParams(layoutParams2);
                relativeLayout.addView(imageView);
                TextView textView2 = new TextView(xt.this.j);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams3.leftMargin = ed.cw(xt.this.j, 8.0f);
                layoutParams3.topMargin = ed.cw(xt.this.j, 6.0f);
                layoutParams3.addRule(3, textView.getId());
                layoutParams3.addRule(1, imageView.getId());
                textView2.setLayoutParams(layoutParams3);
                textView2.setTextColor(Color.parseColor("#161823"));
                textView2.setTextSize(13.0f);
                textView2.setAlpha(0.5f);
                textView2.setGravity(16);
                relativeLayout.addView(textView2);
                jVar = new j();
                jVar.xt = textView;
                jVar.cw = textView2;
                jVar.r = imageView;
                relativeLayout.setTag(jVar);
                view2 = relativeLayout;
            } else {
                jVar = (j) view.getTag();
                view2 = view;
            }
            jVar.r.setVisibility(0);
            if ("补充中，可于应用官网查看".equals(cwVar.j())) {
                jVar.r.setVisibility(4);
            }
            jVar.xt.setText(cwVar.j());
            jVar.cw.setText(cwVar.xt());
            return view2;
        }
    }

    public xt(Context context, String str) {
        super(context, kt.tl(context, "tt_dialog_full"));
        this.vl = new ArrayList();
        this.jy = false;
        this.j = context;
        this.oq = str;
    }

    private LinearLayout cw(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        LinearLayout linearLayout2 = new LinearLayout(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout2.setOrientation(0);
        int iCw = ed.cw(this.j, 16.0f);
        linearLayout2.setPadding(iCw, iCw, iCw, iCw);
        linearLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(linearLayout2);
        this.r = new Button(this.j);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        int iCw2 = ed.cw(this.j, 7.0f);
        layoutParams2.leftMargin = iCw2;
        layoutParams2.rightMargin = iCw2;
        layoutParams2.weight = 1.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(ed.cw(this.j, 3.0f));
        gradientDrawable.setStroke(ed.cw(this.j, 0.5f), Color.parseColor("#E0161823"));
        this.r.setBackground(gradientDrawable);
        int iCw3 = ed.cw(this.j, 12.0f);
        this.r.setText("上一步");
        this.r.setPadding(0, iCw3, 0, iCw3);
        this.r.setTextColor(Color.parseColor("#A8161823"));
        this.r.setLayoutParams(layoutParams2);
        linearLayout2.addView(this.r);
        return j(i, linearLayout, relativeLayout, linearLayout2, iCw2, iCw3);
    }

    private void r() {
        if (this.j == null) {
            this.j = v.getContext();
        }
        if (this.j.getResources().getConfiguration().orientation == 1) {
            setContentView(j(1));
        } else {
            setContentView(j(0));
        }
    }

    private void up() {
        if (this.j == null) {
            this.j = v.getContext();
        }
        if (this.j.getResources().getConfiguration().orientation == 1) {
            setContentView(xt(1));
        } else {
            setContentView(xt(0));
        }
    }

    private LinearLayout xt(int i, LinearLayout linearLayout, LinearLayout linearLayout2) {
        if (i == 0) {
            return linearLayout;
        }
        View view = new View(this.j);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, ed.cw(this.j, 34.0f)));
        linearLayout2.addView(view);
        return linearLayout;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        xt.set(0);
        j jVar = this.g;
        if (jVar != null) {
            jVar.xt(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xt();
        if (this.jy) {
            up();
        } else {
            r();
        }
        cw();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    private View j(int i) {
        LinearLayout linearLayout = new LinearLayout(this.j);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(0);
        linearLayout.setLayoutParams(layoutParams);
        View view = new View(this.j);
        LinearLayout.LayoutParams layoutParams2 = i == 0 ? new LinearLayout.LayoutParams(0, -1) : new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 0.38f;
        view.setLayoutParams(layoutParams2);
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(this.j);
        LinearLayout.LayoutParams layoutParams3 = i == 0 ? new LinearLayout.LayoutParams(0, -1) : new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.62f;
        layoutParams3.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(ed.cw(this.j, 8.0f));
        linearLayout2.setBackground(gradientDrawable);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(layoutParams3);
        linearLayout.addView(linearLayout2);
        RelativeLayout relativeLayout = new RelativeLayout(this.j);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        return j(i, linearLayout, linearLayout2, relativeLayout);
    }

    private LinearLayout r(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        if (i == 0) {
            return linearLayout;
        }
        View view = new View(this.j);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, ed.cw(this.j, 34.0f)));
        relativeLayout.addView(view);
        return linearLayout;
    }

    private View xt(int i) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = new LinearLayout(this.j);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(0);
        linearLayout.setLayoutParams(layoutParams3);
        View view = new View(this.j);
        if (i == 0) {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams.weight = 0.38f;
        view.setLayoutParams(layoutParams);
        linearLayout.addView(view);
        RelativeLayout relativeLayout = new RelativeLayout(this.j);
        if (i == 0) {
            layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams2.weight = 0.62f;
        layoutParams2.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(ed.cw(this.j, 8.0f));
        relativeLayout.setBackground(gradientDrawable);
        relativeLayout.setLayoutParams(layoutParams2);
        linearLayout.addView(relativeLayout);
        return j(i, linearLayout, relativeLayout);
    }

    protected void cw() {
        if (this.jy) {
            j();
        } else {
            SSWebView sSWebView = this.ae;
            if (sSWebView != null) {
                sSWebView.setWebViewClient(new SSWebView.j());
            }
        }
        this.cw.setVisibility(0);
        this.cw.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.xt.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                xt.xt.set(0);
                if (xt.this.g != null) {
                    xt.this.g.j(xt.this);
                }
            }
        });
        this.up.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.xt.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                xt.xt.set(0);
                if (xt.this.g != null) {
                    xt.this.g.xt(xt.this);
                }
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.xt.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                xt.xt.set(0);
                if (xt.this.g != null) {
                    xt.this.g.cw(xt.this);
                }
            }
        });
        List<cw> list = this.vl;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.m.setAdapter((ListAdapter) new C0374xt(this.j, 0, this.vl));
    }

    private LinearLayout j(int i, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout) {
        ImageView imageView = new ImageView(this.j);
        this.up = imageView;
        imageView.setMaxHeight(ed.cw(this.j, 46.0f));
        this.up.setMaxWidth(ed.cw(this.j, 46.0f));
        this.up.setMinimumHeight(ed.cw(this.j, 46.0f));
        this.up.setMinimumWidth(ed.cw(this.j, 46.0f));
        this.up.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        com.bytedance.sdk.openadsdk.res.cw cwVar = new com.bytedance.sdk.openadsdk.res.cw(ed.cw(this.j, 14.0f));
        cwVar.j(ViewCompat.MEASURED_STATE_MASK);
        cwVar.j(ed.cw(this.j, 2.0f));
        this.up.setImageDrawable(cwVar);
        relativeLayout.addView(this.up);
        TextView textView = new TextView(this.j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText("权限列表");
        textView.setLayoutParams(layoutParams);
        relativeLayout.addView(textView);
        linearLayout2.addView(relativeLayout);
        View view = new View(this.j);
        view.setId(View.generateViewId());
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, ed.cw(this.j, 1.0f)));
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view);
        return j(i, linearLayout, j(linearLayout2, view));
    }

    private LinearLayout xt(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        View view = new View(this.j);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, ed.cw(this.j, 1.0f)));
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        relativeLayout.addView(view);
        this.ae = new SSWebView(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        this.ae.setLayoutParams(layoutParams);
        relativeLayout.addView(this.ae);
        View view2 = new View(this.j);
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, ed.cw(this.j, 1.0f)));
        view2.setBackgroundColor(Color.parseColor("#E8E8E8"));
        relativeLayout.addView(view2);
        return cw(i, linearLayout, relativeLayout);
    }

    protected void xt() {
        if (TextUtils.isEmpty(this.oq)) {
            j(this.qv);
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.tj.m mVarUp = com.bytedance.sdk.openadsdk.core.j.up(new JSONObject(this.oq));
            if (mVarUp != null) {
                HashMap<String, String> mapJ = mVarUp.j();
                this.qv = mapJ;
                if (!mapJ.isEmpty()) {
                    this.jy = false;
                    j(this.qv);
                } else if (!TextUtils.isEmpty(mVarUp.xt())) {
                    this.tl = mVarUp.xt();
                    this.jy = true;
                } else {
                    j(this.qv);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    private LinearLayout j(LinearLayout linearLayout, View view) {
        LinearLayout linearLayout2 = new LinearLayout(this.j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, view.getId());
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2);
        this.m = new ListView(this.j);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 1.0f;
        layoutParams2.topMargin = ed.cw(this.j, 20.0f);
        int iCw = ed.cw(this.j, 16.0f);
        this.m.setPadding(iCw, 0, iCw, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(2);
        gradientDrawable.setStroke(ed.cw(this.j, 1.0f), Color.parseColor("#F0F0F0"));
        this.m.setDivider(gradientDrawable);
        this.m.setDividerHeight(ed.cw(this.j, 24.0f));
        this.m.setSelector(new ColorDrawable(0));
        this.m.setLayoutParams(layoutParams2);
        linearLayout2.addView(this.m);
        View view2 = new View(this.j);
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, ed.cw(this.j, 1.0f)));
        view2.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view2);
        return linearLayout2;
    }

    private LinearLayout j(int i, LinearLayout linearLayout, LinearLayout linearLayout2) {
        LinearLayout linearLayout3 = new LinearLayout(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout3.setOrientation(0);
        int iCw = ed.cw(this.j, 16.0f);
        linearLayout3.setPadding(iCw, iCw, iCw, iCw);
        linearLayout3.setLayoutParams(layoutParams);
        linearLayout2.addView(linearLayout3);
        this.r = new Button(this.j);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        int iCw2 = ed.cw(this.j, 7.0f);
        layoutParams2.leftMargin = iCw2;
        layoutParams2.rightMargin = iCw2;
        layoutParams2.weight = 1.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(ed.cw(this.j, 3.0f));
        gradientDrawable.setStroke(ed.cw(this.j, 0.5f), Color.parseColor("#E0161823"));
        this.r.setBackground(gradientDrawable);
        int iCw3 = ed.cw(this.j, 12.0f);
        this.r.setText("上一步");
        this.r.setPadding(0, iCw3, 0, iCw3);
        this.r.setTextColor(Color.parseColor("#A8161823"));
        this.r.setLayoutParams(layoutParams2);
        linearLayout3.addView(this.r);
        return j(iCw2, iCw3, linearLayout3, xt(i, linearLayout, linearLayout2));
    }

    private LinearLayout j(int i, int i2, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.cw = new Button(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        layoutParams.weight = 1.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F93F3F"));
        gradientDrawable.setCornerRadius(ed.cw(this.j, 3.0f));
        this.cw.setBackground(gradientDrawable);
        this.cw.setText("立即下载");
        this.cw.setPadding(0, i2, 0, i2);
        this.cw.setTextColor(-1);
        this.cw.setLayoutParams(layoutParams);
        linearLayout.addView(this.cw);
        return linearLayout2;
    }

    private LinearLayout j(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        RelativeLayout relativeLayout2 = new RelativeLayout(this.j);
        relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(this.j);
        this.up = imageView;
        imageView.setMaxHeight(ed.cw(this.j, 46.0f));
        this.up.setMaxWidth(ed.cw(this.j, 46.0f));
        this.up.setMinimumHeight(ed.cw(this.j, 46.0f));
        this.up.setMinimumWidth(ed.cw(this.j, 46.0f));
        this.up.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        com.bytedance.sdk.openadsdk.res.cw cwVar = new com.bytedance.sdk.openadsdk.res.cw(ed.cw(this.j, 14.0f));
        cwVar.j(ViewCompat.MEASURED_STATE_MASK);
        cwVar.j(ed.cw(this.j, 2.0f));
        this.up.setImageDrawable(cwVar);
        relativeLayout2.addView(this.up);
        TextView textView = new TextView(this.j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText("权限列表");
        textView.setLayoutParams(layoutParams);
        relativeLayout2.addView(textView);
        relativeLayout.addView(relativeLayout2);
        return xt(i, linearLayout, relativeLayout);
    }

    private LinearLayout j(int i, LinearLayout linearLayout, RelativeLayout relativeLayout, LinearLayout linearLayout2, int i2, int i3) {
        return j(i2, i3, linearLayout2, r(i, linearLayout, relativeLayout));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void j() {
        this.ae.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.j.r(this.j, null, 0 == true ? 1 : 0) { // from class: com.bytedance.sdk.openadsdk.core.widget.xt.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r
            protected boolean j(WebView webView, WebResourceRequest webResourceRequest) {
                this.tl = xt.xt;
                return super.j(webView, webResourceRequest);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (webView == null) {
                    return true;
                }
                try {
                    if (TextUtils.isEmpty(str)) {
                        return true;
                    }
                    String scheme = Uri.parse(str).getScheme();
                    if (TextUtils.isEmpty(scheme)) {
                        return true;
                    }
                    String lowerCase = scheme.toLowerCase(Locale.ROOT);
                    if (!lowerCase.contains("http") && !lowerCase.contains("https")) {
                        return true;
                    }
                    webView.loadUrl(str);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r
            public boolean j(WebView webView, String str) {
                this.tl = xt.xt;
                return super.j(webView, str);
            }
        });
        this.ae.setJavaScriptEnabled(true);
        this.ae.setDisplayZoomControls(false);
        this.ae.setCacheMode(2);
        this.ae.loadUrl(this.tl);
    }

    private void j(HashMap<String, String> map) {
        List<cw> list = this.vl;
        if (list != null && list.size() > 0) {
            this.vl.clear();
        }
        if (this.vl == null) {
            this.vl = new ArrayList();
        }
        if (map != null && map.size() > 0) {
            for (String str : map.keySet()) {
                this.vl.add(new cw(str, map.get(str)));
            }
            return;
        }
        this.vl.add(new cw("补充中，可于应用官网查看", ""));
    }

    public xt j(j jVar) {
        this.g = jVar;
        return this;
    }
}
