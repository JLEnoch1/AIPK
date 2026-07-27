package com.beizi.ad.internal.view;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.core.view.ViewCompat;
import com.beizi.ad.internal.h.u;

/* JADX INFO: loaded from: classes2.dex */
public class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebChromeClient.CustomViewCallback f6932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FrameLayout f6933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f6934c;
    private AdViewImpl d;
    private AdWebView e;

    public h(Activity activity) {
        this.f6934c = activity;
    }

    private void a(FrameLayout frameLayout) {
        ImageButton imageButton = new ImageButton(this.f6934c);
        imageButton.setImageDrawable(this.f6934c.getResources().getDrawable(R.drawable.ic_menu_close_clear_cancel));
        imageButton.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 53));
        imageButton.setBackgroundColor(0);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.h.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.this.onHideCustomView();
            }
        });
        frameLayout.addView(imageButton);
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        AdViewImpl adViewImpl = this.d;
        if (adViewImpl == null || adViewImpl.e() || this.d.a()) {
            return;
        }
        this.d.getAdDispatcher().b();
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(final String str, final GeolocationPermissions.Callback callback) {
        AdWebView adWebView = this.e;
        AlertDialog.Builder builder = new AlertDialog.Builder(adWebView != null ? u.b(adWebView) : this.f6934c);
        builder.setTitle(String.format(this.f6934c.getResources().getString(com.beizi.fusion.R.string.beizi_html5_geo_permission_prompt_title), str));
        builder.setMessage(com.beizi.fusion.R.string.beizi_html5_geo_permission_prompt);
        builder.setPositiveButton(com.beizi.fusion.R.string.beizi_allow, new DialogInterface.OnClickListener() { // from class: com.beizi.ad.internal.view.h.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                callback.invoke(str, true, true);
            }
        });
        builder.setNegativeButton(com.beizi.fusion.R.string.beizi_deny, new DialogInterface.OnClickListener() { // from class: com.beizi.ad.internal.view.h.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                callback.invoke(str, false, false);
            }
        });
        builder.create().show();
        AdViewImpl adViewImpl = this.d;
        if (adViewImpl == null || adViewImpl.e() || this.d.a()) {
            return;
        }
        this.d.getAdDispatcher().c();
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        super.onHideCustomView();
        Activity activity = this.f6934c;
        if (activity == null || this.f6933b == null) {
            return;
        }
        AdWebView adWebView = this.e;
        ViewGroup viewGroup = adWebView != null ? (ViewGroup) adWebView.getRootView().findViewById(R.id.content) : (ViewGroup) activity.findViewById(R.id.content);
        if (viewGroup == null) {
            return;
        }
        viewGroup.removeView(this.f6933b);
        WebChromeClient.CustomViewCallback customViewCallback = this.f6932a;
        if (customViewCallback != null) {
            try {
                customViewCallback.onCustomViewHidden();
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
        Activity activity = this.f6934c;
        if (activity == null) {
            return;
        }
        AdWebView adWebView = this.e;
        ViewGroup viewGroup = adWebView != null ? (ViewGroup) adWebView.getRootView().findViewById(R.id.content) : (ViewGroup) activity.findViewById(R.id.content);
        if (viewGroup == null) {
            return;
        }
        this.f6932a = customViewCallback;
        if (!(view instanceof FrameLayout)) {
            this.f6933b = null;
            return;
        }
        FrameLayout frameLayout = (FrameLayout) view;
        this.f6933b = frameLayout;
        frameLayout.setClickable(true);
        this.f6933b.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        try {
            a(this.f6933b);
            viewGroup.addView(this.f6933b, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception unused) {
        }
    }

    public h(AdWebView adWebView) {
        this.f6934c = (Activity) adWebView.getContextFromMutableContext();
        this.e = adWebView;
        this.d = adWebView.adViewImpl;
    }
}
