package com.baidu.platform.comapi.longlink;

/* JADX INFO: loaded from: classes2.dex */
public class BNLongLink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static BNLongLinkInitCallBack f5823a;

    public static void initLongLink() {
        BNLongLinkInitCallBack bNLongLinkInitCallBack = f5823a;
        if (bNLongLinkInitCallBack != null) {
            bNLongLinkInitCallBack.onLongLinkInit();
        }
    }

    public static void registerLongLinkInitCallBack(BNLongLinkInitCallBack bNLongLinkInitCallBack) {
        f5823a = bNLongLinkInitCallBack;
    }

    public static void unRegisterLongLinkInitCallBack(BNLongLinkInitCallBack bNLongLinkInitCallBack) {
        f5823a = bNLongLinkInitCallBack;
    }
}
