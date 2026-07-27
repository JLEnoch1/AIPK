package com.bytedance.sdk.component.widget.web;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.utils.vl;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    private final Object j;
    private final String xt;

    public j(Object obj, String str) {
        this.j = obj;
        this.xt = str;
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        j("adAnalysisData", str);
    }

    @JavascriptInterface
    public String adInfo() {
        Object objJ = j("adInfo", new Object[0]);
        return objJ != null ? objJ.toString() : "";
    }

    @JavascriptInterface
    public String appInfo() {
        Object objJ = j("appInfo", new Object[0]);
        return objJ != null ? objJ.toString() : "";
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        j("changeVideoState", str);
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        j("clickEvent", str);
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        j("dynamicTrack", str);
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        Object objJ = j("getCurrentVideoState", new Object[0]);
        return objJ != null ? objJ.toString() : "";
    }

    @JavascriptInterface
    public String getData(String str) {
        Object objJ = j("getData", str);
        return objJ != null ? objJ.toString() : "";
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        Object objJ = j("getTemplateInfo", new Object[0]);
        return objJ != null ? objJ.toString() : "";
    }

    @JavascriptInterface
    public void getUrl(String str) {
        j("getUrl", str);
    }

    @JavascriptInterface
    public void initRenderFinish() {
        j("initRenderFinish", new Object[0]);
    }

    @JavascriptInterface
    public Object invokeMethod(String str) {
        return j("invokeMethod", str);
    }

    public Object j() {
        return this.j;
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        j("muteVideo", str);
    }

    @JavascriptInterface
    public void readHtml(String str, String str2) {
        j("readHtml", str, str2);
    }

    @JavascriptInterface
    public void readPercent(String str) {
        j("readPercent", str);
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        j("renderDidFinish", str);
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        j("requestPauseVideo", str);
    }

    @JavascriptInterface
    public String sendNetworkSwitch(String str) {
        Object objJ = j("sendNetworkSwitch", str);
        return objJ != null ? objJ.toString() : "";
    }

    @JavascriptInterface
    public void skipVideo() {
        j("skipVideo", new Object[0]);
    }

    public String xt() {
        return this.xt;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[Catch: Exception -> 0x0039, TryCatch #0 {Exception -> 0x0039, blocks: (B:4:0x0003, B:6:0x0006, B:7:0x0009, B:9:0x000c, B:10:0x0017, B:12:0x002e, B:11:0x0022), top: B:17:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object j(String str, Object... objArr) {
        Method declaredMethod;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Class<?>[] clsArr = new Class[objArr.length];
                    for (int i = 0; i < objArr.length; i++) {
                        clsArr[i] = objArr[i].getClass();
                    }
                    declaredMethod = this.j.getClass().getDeclaredMethod(str, clsArr);
                } else {
                    declaredMethod = this.j.getClass().getDeclaredMethod(str, new Class[0]);
                }
            } catch (Exception e) {
                vl.xt("JavascriptInterfaceProxy", "invokeMethod name= ".concat(String.valueOf(str)), e);
                return null;
            }
        }
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(this.j, objArr);
    }
}
