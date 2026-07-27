package com.bytedance.sdk.component.widget.web;

import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.component.jy.cw;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class xt extends j {
    private final com.bytedance.sdk.component.jy.j j;
    private final WebViewImpl xt;

    public xt(Object obj, String str, com.bytedance.sdk.component.jy.j jVar, WebViewImpl webViewImpl) {
        super(obj, str);
        this.j = jVar;
        this.xt = webViewImpl;
    }

    private boolean cw(JSONObject jSONObject) {
        JSONObject jSONObjectXt = xt(jSONObject, "sendWebviewEvent");
        if (jSONObjectXt == null) {
            return false;
        }
        String strOptString = jSONObjectXt.optString(NotificationCompat.CATEGORY_EVENT);
        if (strOptString == null) {
            return true;
        }
        this.j.j(this.xt, xt(), strOptString, jSONObjectXt.opt(RemoteMessageConst.MessageBody.PARAM));
        return true;
    }

    private boolean j(JSONObject jSONObject) {
        JSONObject jSONObjectXt = xt(jSONObject, "addWebviewListener");
        if (jSONObjectXt == null) {
            return false;
        }
        String strOptString = jSONObjectXt.optString(NotificationCompat.CATEGORY_EVENT);
        if (strOptString == null || strOptString.length() <= 0) {
            return true;
        }
        this.j.j(this.xt, strOptString);
        return true;
    }

    private boolean r(JSONObject jSONObject) {
        JSONObject jSONObjectXt = xt(jSONObject, "pushWebview");
        if (jSONObjectXt == null) {
            return false;
        }
        int iJ = this.j.j(jSONObjectXt.optString("url"));
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(iJ));
            jSONObject2.putOpt("result", Boolean.valueOf(iJ == 0));
        } catch (Exception unused) {
        }
        this.xt.j(xt(), jSONObject.optString("__callback_id"), jSONObject2);
        return true;
    }

    private boolean up(JSONObject jSONObject) {
        if (!j(jSONObject, "popWebview")) {
            return false;
        }
        cw cwVarJ = this.j.j();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(cwVarJ == null ? 1 : 0));
            jSONObject2.putOpt("result", Boolean.valueOf(cwVarJ != null));
        } catch (Exception unused) {
        }
        this.xt.j(xt(), jSONObject.optString("__callback_id"), jSONObject2);
        return true;
    }

    private boolean xt(JSONObject jSONObject) {
        JSONObject jSONObjectXt = xt(jSONObject, "removeWebviewListener");
        if (jSONObjectXt == null) {
            return false;
        }
        String strOptString = jSONObjectXt.optString(NotificationCompat.CATEGORY_EVENT);
        if (strOptString == null || strOptString.length() <= 0) {
            return true;
        }
        this.j.xt(this.xt, strOptString);
        return true;
    }

    @Override // com.bytedance.sdk.component.widget.web.j
    @JavascriptInterface
    public Object invokeMethod(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.contains("popWebview")) {
            if (up(new JSONObject(str))) {
                return null;
            }
        } else if (str.contains("pushWebview")) {
            if (r(new JSONObject(str))) {
                return null;
            }
        } else if (str.contains("addWebviewListener")) {
            if (j(new JSONObject(str))) {
                return null;
            }
        } else {
            if (!str.contains("removeWebviewListener")) {
                if (str.contains("sendWebviewEvent")) {
                    if (cw(new JSONObject(str))) {
                        return null;
                    }
                }
                return super.invokeMethod(str);
            }
            if (xt(new JSONObject(str))) {
                return null;
            }
        }
        return super.invokeMethod(str);
    }

    private boolean j(JSONObject jSONObject, String str) {
        return jSONObject.optString("func").equals(str);
    }

    private JSONObject xt(JSONObject jSONObject, String str) {
        if (j(jSONObject, str)) {
            return jSONObject.optJSONObject("params");
        }
        return null;
    }
}
