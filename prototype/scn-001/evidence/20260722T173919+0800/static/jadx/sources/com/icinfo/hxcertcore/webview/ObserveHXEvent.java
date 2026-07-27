package com.icinfo.hxcertcore.webview;

import android.app.Activity;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeWebView;

/* JADX INFO: loaded from: classes4.dex */
public class ObserveHXEvent extends HXEventListen {
    private Activity activity;

    @Override // com.icinfo.hxcertcore.webview.HXEventListen
    public void init(HXBridgeWebView hXBridgeWebView, Activity activity) {
        super.init(hXBridgeWebView, activity);
        this.activity = activity;
    }

    @Override // com.icinfo.hxcertcore.webview.HXEventListen
    public void observer(String str) {
        this.activity.runOnUiThread(new Runnable() { // from class: com.icinfo.hxcertcore.webview.ObserveHXEvent.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }
}
