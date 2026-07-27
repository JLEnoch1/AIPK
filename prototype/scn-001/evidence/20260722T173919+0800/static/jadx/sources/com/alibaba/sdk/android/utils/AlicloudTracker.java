package com.alibaba.sdk.android.utils;

import android.text.TextUtils;
import android.util.Log;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AlicloudTracker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f3612a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3613b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Map<String, String> f130b = new HashMap();

    AlicloudTracker(c cVar, String str, String str2) {
        this.f3612a = cVar;
        this.f129a = str;
        this.f3613b = str2;
    }

    public void removeGlobalProperty(String str) {
        if (TextUtils.isEmpty(str) || !this.f130b.containsKey(str)) {
            Log.e("AlicloudTracker", "key is null or key is empty,please check it!");
        } else {
            this.f130b.remove(str);
        }
    }

    public void sendCustomHit(String str, long j, Map<String, String> map) {
        try {
            if (this.f3612a == null) {
                Log.e("AlicloudTracker", "dataTracker is null, can not sendCustomHit");
                return;
            }
            if (map == null) {
                map = new HashMap<>();
            }
            map.putAll(this.f130b);
            map.put("sdkId", this.f129a);
            map.put(Constants.KEY_SDK_VERSION, this.f3613b);
            this.f3612a.sendCustomHit(this.f129a + HXBridgeUtil.UNDERLINE_STR + str, j, map);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setGlobalProperty(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            Log.e("AlicloudTracker", "key is null or key is empty or value is null,please check it!");
            return;
        }
        if (this.f130b.containsKey(str)) {
            this.f130b.remove(str);
        }
        this.f130b.put(str, str2);
    }

    public void sendCustomHit(String str, Map<String, String> map) {
        sendCustomHit(str, 0L, map);
    }
}
