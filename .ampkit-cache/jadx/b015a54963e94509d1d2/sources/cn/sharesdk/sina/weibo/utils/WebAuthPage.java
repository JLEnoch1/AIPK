package cn.sharesdk.sina.weibo.utils;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.i;
import com.baidu.mapapi.SDKInitializer;
import com.mob.tools.FakeActivity;
import com.mob.tools.RxMob;
import com.mob.tools.network.KVPair;
import com.mob.tools.utils.ResHelper;
import com.taobao.accs.utl.UtilityImpl;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WebAuthPage extends FakeActivity implements View.OnClickListener {
    private static final String AUTH_URL = "https://open.weibo.cn/oauth2/authorize";
    public static final String SCOPE = "email,direct_messages_read,direct_messages_write,friendships_groups_read,friendships_groups_write,statuses_to_me_read,follow_app_official_microblog,invitation_write";
    private AuthorizeListener actionListener;
    private String appKey;
    private Button btnRetry;
    private cn.sharesdk.sina.weibo.sdk.a.a layout;
    private LinearLayout llRetry;
    private int pageStatus;
    private String redirectUrl;
    private String token;
    private TextView tvBack;
    private WebView webView;

    /* JADX INFO: Access modifiers changed from: private */
    public String getAuthorizeUrl() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KVPair("client_id", this.appKey));
        arrayList.add(new KVPair("response_type", "code"));
        arrayList.add(new KVPair("redirect_uri", this.redirectUrl));
        arrayList.add(new KVPair("packagename", this.activity.getPackageName()));
        arrayList.add(new KVPair("response_type", "code"));
        arrayList.add(new KVPair("luicode", "10000360"));
        String str = this.token;
        if (str != null && !TextUtils.isEmpty(str)) {
            arrayList.add(new KVPair("trans_token", this.token));
            arrayList.add(new KVPair("trans_access_token", this.token));
        }
        arrayList.add(new KVPair("version", "0041005000"));
        arrayList.add(new KVPair("scope", SCOPE));
        arrayList.add(new KVPair("display", UtilityImpl.NET_TYPE_MOBILE));
        return "https://open.weibo.cn/oauth2/authorize?" + ResHelper.encodeUrl((ArrayList<KVPair<String>>) arrayList);
    }

    private void initView() {
        this.tvBack = this.layout.b();
        this.webView = this.layout.c();
        this.llRetry = this.layout.d();
        this.btnRetry = this.layout.a();
        this.tvBack.setOnClickListener(this);
        this.btnRetry.setOnClickListener(this);
        if (ShareSDK.isRemoveCookieOnAuthorize()) {
            CookieSyncManager.createInstance(this.activity);
            CookieManager.getInstance().removeAllCookie();
        }
        this.webView.setWebViewClient(new WebViewClient() { // from class: cn.sharesdk.sina.weibo.utils.WebAuthPage.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (WebAuthPage.this.pageStatus == -1) {
                    WebAuthPage.this.llRetry.setVisibility(0);
                    WebAuthPage.this.webView.setVisibility(8);
                }
                WebAuthPage.this.pageStatus = 0;
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                String url = webView.getUrl();
                if (TextUtils.isEmpty(url) || TextUtils.isEmpty(str2)) {
                    return;
                }
                Uri uri = Uri.parse(url);
                Uri uri2 = Uri.parse(str2);
                if (uri.getHost().equals(uri2.getHost()) && uri.getScheme().equals(uri2.getScheme())) {
                    WebAuthPage.this.pageStatus = -1;
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (!str.startsWith(WebAuthPage.this.redirectUrl)) {
                    return false;
                }
                if (WebAuthPage.this.actionListener == null) {
                    return true;
                }
                WebAuthPage.this.reCode(str);
                return true;
            }
        });
        loadWebView();
    }

    private String loadWebView() {
        RxMob.Subscribable subscribableCreate = RxMob.create(new RxMob.OnSubscribe<String>() { // from class: cn.sharesdk.sina.weibo.utils.WebAuthPage.2
            @Override // com.mob.tools.RxMob.OnSubscribe
            public void call(RxMob.Subscriber<String> subscriber) {
                WebAuthPage.this.webView.loadUrl(WebAuthPage.this.getAuthorizeUrl());
                subscriber.onCompleted();
            }
        });
        RxMob.Thread thread = RxMob.Thread.UI_THREAD;
        subscribableCreate.subscribeOn(thread);
        subscribableCreate.observeOn(thread);
        subscribableCreate.subscribe(new RxMob.Subscriber<String>() { // from class: cn.sharesdk.sina.weibo.utils.WebAuthPage.3
            @Override // com.mob.tools.RxMob.Subscriber
            public void onCompleted() {
                super.onCompleted();
            }

            @Override // com.mob.tools.RxMob.Subscriber
            public void onError(Throwable th) {
                SSDKLog.b().a(th);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reCode(String str) {
        Bundle bundleUrlToBundle = ResHelper.urlToBundle(str);
        if (bundleUrlToBundle.containsKey("access_token")) {
            this.actionListener.onComplete(bundleUrlToBundle);
        } else if (bundleUrlToBundle.containsKey("error")) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_uri:", bundleUrlToBundle.containsKey("error_uri") ? bundleUrlToBundle.getString("error_uri") : "");
                jSONObject.put("error:", bundleUrlToBundle.containsKey("error") ? bundleUrlToBundle.getString("error") : "");
                jSONObject.put("error_description:", bundleUrlToBundle.containsKey("error_description") ? bundleUrlToBundle.getString("error_description") : "");
                jSONObject.put("error_code:", bundleUrlToBundle.containsKey(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE) ? bundleUrlToBundle.getString(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE) : "");
                this.actionListener.onError(new Throwable(jSONObject.toString()));
            } catch (Throwable th) {
                SSDKLog.b().d(th);
                this.actionListener.onError(th);
            }
        }
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AuthorizeListener authorizeListener;
        if (view == this.tvBack && (authorizeListener = this.actionListener) != null) {
            authorizeListener.onCancel();
            finish();
        } else if (view == this.btnRetry) {
            this.llRetry.setVisibility(8);
            this.webView.setVisibility(0);
            loadWebView();
        }
    }

    @Override // com.mob.tools.FakeActivity
    public void onCreate() {
        this.layout = new cn.sharesdk.sina.weibo.sdk.a.a(getContext());
        RelativeLayout relativeLayoutA = this.layout.a(ResHelper.getStringRes(getContext(), "ssdk_sina_web_login_title"));
        i.a(relativeLayoutA);
        this.activity.setContentView(relativeLayoutA);
        initView();
    }

    @Override // com.mob.tools.FakeActivity
    public void onDestroy() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.setFocusable(false);
        }
    }

    @Override // com.mob.tools.FakeActivity
    public boolean onFinish() {
        if (this.actionListener != null) {
            this.actionListener = null;
        }
        return super.onFinish();
    }

    @Override // com.mob.tools.FakeActivity
    public boolean onKeyEvent(int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        AuthorizeListener authorizeListener = this.actionListener;
        if (authorizeListener != null) {
            authorizeListener.onCancel();
        }
        finish();
        return true;
    }

    public void setAuthParams(String str, String str2, String str3) {
        this.appKey = str;
        this.redirectUrl = str2;
        this.token = str3;
    }

    public void setListener(AuthorizeListener authorizeListener) {
        this.actionListener = authorizeListener;
    }
}
