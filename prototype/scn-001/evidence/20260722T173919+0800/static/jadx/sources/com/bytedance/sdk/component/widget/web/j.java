package com.bytedance.sdk.component.widget.web;

import android.webkit.JavascriptInterface;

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
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object j(java.lang.String r4, java.lang.Object... r5) {
        /*
            r3 = this;
            r0 = 0
            if (r5 == 0) goto L22
            int r1 = r5.length     // Catch: java.lang.Exception -> L39
            if (r1 <= 0) goto L22
            int r1 = r5.length     // Catch: java.lang.Exception -> L39
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L39
        L9:
            int r2 = r5.length     // Catch: java.lang.Exception -> L39
            if (r0 >= r2) goto L17
            r2 = r5[r0]     // Catch: java.lang.Exception -> L39
            java.lang.Class r2 = r2.getClass()     // Catch: java.lang.Exception -> L39
            r1[r0] = r2     // Catch: java.lang.Exception -> L39
            int r0 = r0 + 1
            goto L9
        L17:
            java.lang.Object r0 = r3.j     // Catch: java.lang.Exception -> L39
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Exception -> L39
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r4, r1)     // Catch: java.lang.Exception -> L39
            goto L2e
        L22:
            java.lang.Object r1 = r3.j     // Catch: java.lang.Exception -> L39
            java.lang.Class r1 = r1.getClass()     // Catch: java.lang.Exception -> L39
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L39
            java.lang.reflect.Method r0 = r1.getDeclaredMethod(r4, r0)     // Catch: java.lang.Exception -> L39
        L2e:
            r1 = 1
            r0.setAccessible(r1)     // Catch: java.lang.Exception -> L39
            java.lang.Object r1 = r3.j     // Catch: java.lang.Exception -> L39
            java.lang.Object r4 = r0.invoke(r1, r5)     // Catch: java.lang.Exception -> L39
            return r4
        L39:
            r5 = move-exception
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r0 = "invokeMethod name= "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "JavascriptInterfaceProxy"
            com.bytedance.sdk.component.utils.vl.xt(r0, r4, r5)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.widget.web.j.j(java.lang.String, java.lang.Object[]):java.lang.Object");
    }
}
