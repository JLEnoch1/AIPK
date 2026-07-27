package com.baidu.mapapi.base;

import android.app.Application;
import android.content.Context;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapapi.map.OverlayUtil;

/* JADX INFO: loaded from: classes.dex */
public class BmfMapApplication extends Application {
    public static Context mContext;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        mContext = getApplicationContext();
        try {
            SDKInitializer.setAgreePrivacy(this, false);
            SDKInitializer.initialize(this);
            OverlayUtil.setOverlayUpgrade(false);
        } catch (BaiduMapSDKException e) {
            e.getMessage();
        }
    }
}
