package cn.sharesdk.sina.weibo.sdk.a;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.sharesdk.framework.utils.n;
import cn.sharesdk.sina.weibo.sdk.LoadingBar;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.tools.utils.ResHelper;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f2974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f2975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebView f2976c;
    private LoadingBar d;
    private LinearLayout e;
    private TextView f;
    private Button g;
    private Context h;

    public a(Context context) {
        this.h = context;
    }

    private void e() {
        n.a(this.f2976c.getSettings(), true);
        n.a(this.f2976c, false);
        this.f2976c.getSettings().setSavePassword(false);
        this.f2976c.getSettings().setUserAgentString(Build.MANUFACTURER + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.MODEL + HXBridgeUtil.UNDERLINE_STR + Build.VERSION.RELEASE + HXBridgeUtil.UNDERLINE_STR + "weibosdk" + HXBridgeUtil.UNDERLINE_STR + "0031405000_android");
        this.f2976c.requestFocus();
        this.f2976c.setScrollBarStyle(0);
        this.f2976c.setWebChromeClient(new WebChromeClient() { // from class: cn.sharesdk.sina.weibo.sdk.a.a.2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                a.this.d.a(i);
                if (i == 100) {
                    a.this.d.setVisibility(4);
                } else {
                    a.this.d.setVisibility(0);
                }
            }
        });
    }

    public TextView b() {
        return this.f2974a;
    }

    public WebView c() {
        return this.f2976c;
    }

    public LinearLayout d() {
        return this.e;
    }

    public RelativeLayout a(int i) {
        RelativeLayout relativeLayout = new RelativeLayout(this.h);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.setBackgroundColor(-1);
        RelativeLayout relativeLayout2 = new RelativeLayout(this.h);
        relativeLayout2.setId(ResHelper.getIdRes(this.h, "ssdk_sina_web_title_id"));
        relativeLayout2.setBackgroundColor(-131587);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, ResHelper.dipToPx(this.h, 55));
        layoutParams.addRule(10);
        relativeLayout.addView(relativeLayout2, layoutParams);
        TextView textView = new TextView(this.h);
        this.f2974a = textView;
        textView.setTextSize(1, 17.0f);
        this.f2974a.setTextColor(cn.sharesdk.sina.weibo.sdk.a.a(-32256, 1728020992));
        int stringRes = ResHelper.getStringRes(this.h, "ssdk_sina_web_close");
        if (stringRes > 0) {
            this.f2974a.setText(stringRes);
        }
        int iDipToPx = ResHelper.dipToPx(this.h, 10);
        this.f2974a.setPadding(iDipToPx, 0, iDipToPx, 0);
        this.f2974a.setOnTouchListener(new View.OnTouchListener() { // from class: cn.sharesdk.sina.weibo.sdk.a.a.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    view.setBackgroundColor(-1);
                    return false;
                }
                if (motionEvent.getAction() != 1) {
                    return false;
                }
                view.setBackgroundColor(-131587);
                return false;
            }
        });
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        relativeLayout2.addView(this.f2974a, layoutParams2);
        TextView textView2 = new TextView(this.h);
        this.f2975b = textView2;
        textView2.setTextColor(-11382190);
        this.f2975b.setTextSize(1, 18.0f);
        if (i > 0) {
            this.f2975b.setText(i);
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(13);
        relativeLayout2.addView(this.f2975b, layoutParams3);
        this.f2976c = new WebView(this.h);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams4.addRule(3, relativeLayout2.getId());
        relativeLayout.addView(this.f2976c, layoutParams4);
        this.d = new LoadingBar(this.h);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, ResHelper.dipToPx(this.h, 3));
        layoutParams5.addRule(3, relativeLayout2.getId());
        relativeLayout.addView(this.d, layoutParams5);
        View view = new View(this.h);
        int bitmapRes = ResHelper.getBitmapRes(this.h, "ssdk_weibo_common_shadow_top");
        if (bitmapRes > 0) {
            view.setBackgroundResource(bitmapRes);
        }
        relativeLayout.addView(view, layoutParams5);
        LinearLayout linearLayout = new LinearLayout(this.h);
        this.e = linearLayout;
        linearLayout.setVisibility(8);
        this.e.setGravity(17);
        this.e.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(13);
        relativeLayout.addView(this.e, layoutParams6);
        ImageView imageView = new ImageView(this.h);
        int bitmapRes2 = ResHelper.getBitmapRes(this.h, "ssdk_weibo_empty_failed");
        if (bitmapRes2 > 0) {
            imageView.setImageResource(bitmapRes2);
        }
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams7.bottomMargin = ResHelper.dipToPx(this.h, 8);
        this.e.addView(imageView, layoutParams7);
        this.f = new TextView(this.h);
        int stringRes2 = ResHelper.getStringRes(this.h, "ssdk_sina_web_net_error");
        if (stringRes2 > 0) {
            this.f.setText(stringRes2);
        }
        this.f.setTextColor(-4342339);
        this.f.setTextSize(1, 14.0f);
        this.e.addView(this.f, new LinearLayout.LayoutParams(-2, -2));
        Button button = new Button(this.h);
        this.g = button;
        button.setTextColor(-8882056);
        this.g.setGravity(17);
        this.g.setTextSize(1, 16.0f);
        int stringRes3 = ResHelper.getStringRes(this.h, "ssdk_sina_web_refresh");
        if (stringRes3 > 0) {
            this.g.setText(stringRes3);
        }
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(ResHelper.dipToPx(this.h, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO), ResHelper.dipToPx(this.h, 46));
        layoutParams8.topMargin = iDipToPx;
        this.e.addView(this.g, layoutParams8);
        e();
        return relativeLayout;
    }

    public Button a() {
        return this.g;
    }
}
