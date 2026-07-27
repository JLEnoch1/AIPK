package com.baidu.mapapi.search.handlers;

import defpackage.sb1;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class MethodChannelHandler {
    protected sb1 mGson = null;
    protected MethodChannel mMethodChannel = null;
    protected MethodChannel.Result mResult = null;

    public abstract void destroy();

    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        this.mResult = result;
    }

    public void sendReturnResult(boolean z) {
        MethodChannel.Result result = this.mResult;
        if (result == null) {
            return;
        }
        result.success(new HashMap<String, Boolean>(z) { // from class: com.baidu.mapapi.search.handlers.MethodChannelHandler.1
            final /* synthetic */ boolean val$ret;

            {
                this.val$ret = z;
                put("result", Boolean.valueOf(z));
            }
        });
    }

    public abstract void sendSearchResult(Object obj, int i);

    public void sendSearchResult(String str, Object obj, int i) {
        MethodChannel methodChannel = this.mMethodChannel;
        if (methodChannel == null) {
            return;
        }
        methodChannel.invokeMethod(str, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.MethodChannelHandler.2
            final /* synthetic */ int val$errorCode;
            final /* synthetic */ Object val$value;

            {
                this.val$value = obj;
                this.val$errorCode = i;
                put("result", obj);
                put("errorCode", Integer.valueOf(i));
            }
        });
    }
}
