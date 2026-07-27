package com.beizi.fusion.tool;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebView;
import com.beizi.fusion.model.RequestInfo;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static x f7444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7445b;

    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f7446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7447b;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7446a == null) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = this.f7447b;
            this.f7446a.sendMessage(messageObtain);
        }

        private a(final Context context) {
            this.f7447b = 100100;
            this.f7446a = new j(context) { // from class: com.beizi.fusion.tool.x.a.1
                @Override // com.beizi.fusion.tool.j
                public void a(Message message) {
                    Context contextA;
                    if (message == null) {
                        return;
                    }
                    try {
                        if (message.what == a.this.f7447b && (contextA = a()) != null) {
                            if (System.currentTimeMillis() - an.b(context, "updateUserAgentTime") < 172800000) {
                                return;
                            }
                            WebView webView = new WebView(contextA);
                            WebView.setWebContentsDebuggingEnabled(false);
                            webView.getSettings().setSavePassword(false);
                            String userAgentString = webView.getSettings().getUserAgentString();
                            RequestInfo.getInstance(contextA).updateUserAgent(userAgentString);
                            com.beizi.ad.f.b(userAgentString);
                            an.a(contextA, "userAgent", userAgentString);
                            an.a(contextA, "updateUserAgentTime", Long.valueOf(System.currentTimeMillis()));
                        }
                    } catch (Exception unused) {
                    }
                }
            };
        }
    }

    public static synchronized x a() {
        if (f7444a == null) {
            synchronized (x.class) {
                f7444a = new x();
            }
        }
        return f7444a;
    }

    public void b(Context context) {
        if (TextUtils.isEmpty(this.f7445b)) {
            Executors.newSingleThreadScheduledExecutor().schedule(new a(context), 15000L, TimeUnit.MILLISECONDS);
        }
    }

    public String a(Context context) {
        if (TextUtils.isEmpty(this.f7445b)) {
            this.f7445b = an.a(context, "userAgent");
        }
        return this.f7445b;
    }

    public void a(String str) {
        this.f7445b = str;
    }
}
