package cn.gov.zcy.gpcclient.ui.fragments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import cn.gov.zcy.gpcclient.R;
import cn.gov.zcy.gpcclient.ui.activity.TodoActivity;
import cn.gov.zcy.gpcclient.ui.fragments.ZcyWebViewFragment;
import cn.gov.zcy.gpcclient.views.ZcyWebView;
import com.aliyun.ams.emas.push.AgooMessageReceiver;
import com.example.config.APPConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.f;
import defpackage.c82;
import defpackage.ce0;
import defpackage.pn1;
import defpackage.t23;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ZcyWebViewFragment extends Fragment implements c82 {
    public static final a j = new a(null);
    private String d;
    private boolean e;
    private ZcyWebView f;
    private BroadcastReceiver g;
    public Map<Integer, View> i = new LinkedHashMap();
    private Handler h = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: ni4
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return ZcyWebViewFragment.n(message);
        }
    });

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final ZcyWebViewFragment a(String str, boolean z) {
            ZcyWebViewFragment zcyWebViewFragment = new ZcyWebViewFragment();
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putBoolean("observer", z);
            zcyWebViewFragment.setArguments(bundle);
            return zcyWebViewFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(Message message) {
        pn1.f(message, "it");
        return false;
    }

    private final void o() {
        if (this.e) {
            t23.a().d(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(ZcyWebViewFragment zcyWebViewFragment, String str, String str2, ValueCallback valueCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            valueCallback = null;
        }
        zcyWebViewFragment.p(str, str2, valueCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(String str, ZcyWebViewFragment zcyWebViewFragment, String str2, ValueCallback valueCallback) {
        pn1.f(zcyWebViewFragment, "this$0");
        pn1.f(str2, "$methodName");
        ZcyWebView zcyWebView = null;
        if (str == null) {
            ZcyWebView zcyWebView2 = zcyWebViewFragment.f;
            if (zcyWebView2 == null) {
                pn1.x("webView");
            } else {
                zcyWebView = zcyWebView2;
            }
            zcyWebView.evaluateJavascript(HXBridgeUtil.JAVASCRIPT_STR + str2 + "()", valueCallback);
            return;
        }
        ZcyWebView zcyWebView3 = zcyWebViewFragment.f;
        if (zcyWebView3 == null) {
            pn1.x("webView");
        } else {
            zcyWebView = zcyWebView3;
        }
        zcyWebView.evaluateJavascript(HXBridgeUtil.JAVASCRIPT_STR + str2 + "(`" + str + "`)", valueCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(ZcyWebViewFragment zcyWebViewFragment) {
        pn1.f(zcyWebViewFragment, "this$0");
        ZcyWebView zcyWebView = zcyWebViewFragment.f;
        String str = null;
        if (zcyWebView == null) {
            pn1.x("webView");
            zcyWebView = null;
        }
        String str2 = zcyWebViewFragment.d;
        if (str2 == null) {
            pn1.x("url");
            str2 = null;
        }
        zcyWebView.setCookies(str2);
        ZcyWebView zcyWebView2 = zcyWebViewFragment.f;
        if (zcyWebView2 == null) {
            pn1.x("webView");
            zcyWebView2 = null;
        }
        String str3 = zcyWebViewFragment.d;
        if (str3 == null) {
            pn1.x("url");
        } else {
            str = str3;
        }
        zcyWebView2.loadUrl(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(String str) {
        Log.e(NotificationCompat.CATEGORY_CALL, "callback {" + str + '}');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(String str, ZcyWebViewFragment zcyWebViewFragment) {
        pn1.f(zcyWebViewFragment, "this$0");
        TodoActivity.a.a(TodoActivity.e, zcyWebViewFragment.getContext(), APPConfig.INSTANCE.getBuildConfig().getHost() + "/m/todo/index.html?operatorId=" + str, str, null, 8, null);
    }

    private final void v() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("EVALUATE_MESSAGE_STATUS_ACTION");
        this.g = new BroadcastReceiver() { // from class: cn.gov.zcy.gpcclient.ui.fragments.ZcyWebViewFragment$registerBroadcaster$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String string;
                if (intent != null) {
                    ZcyWebViewFragment zcyWebViewFragment = this.f2584a;
                    Bundle extras = intent.getExtras();
                    if (extras == null || (string = extras.getString("arguments")) == null) {
                        return;
                    }
                    ZcyWebViewFragment.q(zcyWebViewFragment, "GPCNativeApi.notifyAllObservers", string, null, 4, null);
                }
            }
        };
        Context context = getContext();
        if (context != null) {
            LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(context);
            BroadcastReceiver broadcastReceiver = this.g;
            if (broadcastReceiver == null) {
                pn1.x("broadcastReceiver");
                broadcastReceiver = null;
            }
            localBroadcastManager.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    private final void w() {
        ZcyWebView zcyWebView = this.f;
        if (zcyWebView == null) {
            pn1.x("webView");
            zcyWebView = null;
        }
        try {
            ViewParent parent = zcyWebView.getParent();
            if (parent != null) {
                pn1.e(parent, "parent");
                ViewParent parent2 = zcyWebView.getParent();
                pn1.d(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent2).removeView(zcyWebView);
            }
            zcyWebView.removeAllViews();
            zcyWebView.destroy();
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(ZcyWebViewFragment zcyWebViewFragment, String str) {
        pn1.f(zcyWebViewFragment, "this$0");
        zcyWebViewFragment.d = str;
        ZcyWebView zcyWebView = zcyWebViewFragment.f;
        ZcyWebView zcyWebView2 = null;
        if (zcyWebView == null) {
            pn1.x("webView");
            zcyWebView = null;
        }
        zcyWebView.setCookies(str);
        ZcyWebView zcyWebView3 = zcyWebViewFragment.f;
        if (zcyWebView3 == null) {
            pn1.x("webView");
        } else {
            zcyWebView2 = zcyWebView3;
        }
        zcyWebView2.loadUrl(str);
    }

    @Override // defpackage.c82
    public void e(Context context, String str, String str2, Map<String, String> map) {
        p("reload", null, new ValueCallback() { // from class: ki4
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                ZcyWebViewFragment.t((String) obj);
            }
        });
    }

    @Override // defpackage.c82
    public void g(Context context, String str, String str2, String str3) {
        try {
            final String string = new JSONObject(str3).getString("operatorIds");
            this.h.post(new Runnable() { // from class: pi4
                @Override // java.lang.Runnable
                public final void run() {
                    ZcyWebViewFragment.u(string, this);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.c82
    public void k(Context context, String str, String str2, String str3, String str4) {
        pn1.f(context, f.X);
        pn1.f(str, AgooMessageReceiver.MESSAGE_ID);
        pn1.f(str2, "title");
        pn1.f(str3, "content");
        pn1.f(str4, "extra");
    }

    public void m() {
        this.i.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.h.post(new Runnable() { // from class: li4
            @Override // java.lang.Runnable
            public final void run() {
                ZcyWebViewFragment.s(this.f23928a);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        pn1.c(arguments);
        this.d = String.valueOf(arguments.getString("url"));
        Bundle arguments2 = getArguments();
        pn1.c(arguments2);
        this.e = arguments2.getBoolean("observer");
        v();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        pn1.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.fragment_x5_web_view, viewGroup, false);
        FragmentActivity activity = getActivity();
        pn1.c(activity);
        ZcyWebView zcyWebView = null;
        this.f = new ZcyWebView(activity, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        ZcyWebView zcyWebView2 = this.f;
        if (zcyWebView2 == null) {
            pn1.x("webView");
            zcyWebView2 = null;
        }
        zcyWebView2.setLayoutParams(layoutParams);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.container);
        ZcyWebView zcyWebView3 = this.f;
        if (zcyWebView3 == null) {
            pn1.x("webView");
        } else {
            zcyWebView = zcyWebView3;
        }
        viewGroup2.addView(zcyWebView, 0);
        o();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Context context = getContext();
        if (context != null) {
            LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(context);
            BroadcastReceiver broadcastReceiver = this.g;
            if (broadcastReceiver == null) {
                pn1.x("broadcastReceiver");
                broadcastReceiver = null;
            }
            localBroadcastManager.unregisterReceiver(broadcastReceiver);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.e) {
            t23.a().e(this);
        }
        Context context = getContext();
        if (context != null) {
            LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(context);
            BroadcastReceiver broadcastReceiver = this.g;
            if (broadcastReceiver == null) {
                pn1.x("broadcastReceiver");
                broadcastReceiver = null;
            }
            localBroadcastManager.unregisterReceiver(broadcastReceiver);
        }
        m();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        w();
    }

    public final void p(final String str, final String str2, final ValueCallback<String> valueCallback) {
        pn1.f(str, "methodName");
        this.h.post(new Runnable() { // from class: mi4
            @Override // java.lang.Runnable
            public final void run() {
                ZcyWebViewFragment.r(str2, this, str, valueCallback);
            }
        });
    }

    public final void x(final String str) {
        if (str != null) {
            this.h.post(new Runnable() { // from class: oi4
                @Override // java.lang.Runnable
                public final void run() {
                    ZcyWebViewFragment.y(this.f24843a, str);
                }
            });
        }
    }
}
