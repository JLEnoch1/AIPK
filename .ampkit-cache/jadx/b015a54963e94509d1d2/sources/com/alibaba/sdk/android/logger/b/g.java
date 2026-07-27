package com.alibaba.sdk.android.logger.b;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3348a;

    public g(String str) {
        this.f3348a = str;
        if (str == null) {
            this.f3348a = "default";
        }
    }

    public String a(Object obj) {
        String simpleName;
        if (obj == null) {
            simpleName = "";
        } else if (obj instanceof Class) {
            simpleName = ((Class) obj).getSimpleName();
        } else if (obj instanceof String) {
            simpleName = (String) obj;
        } else {
            simpleName = obj.getClass().getSimpleName() + "@" + obj.hashCode();
        }
        return this.f3348a + HXBridgeUtil.UNDERLINE_STR + simpleName;
    }
}
