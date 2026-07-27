package xyz.adscope.amps.tool.request.inter;

import xyz.adscope.common.network.simple.SimpleCallback;
import xyz.adscope.common.network.simple.SimpleResponse;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IHttpResponseCallback<T> extends SimpleCallback<T> {
    public abstract void failCallback(String str, int i);

    @Override // xyz.adscope.common.network.simple.SimpleCallback, xyz.adscope.common.network.simple.Callback
    public void onException(Exception exc) {
        if (exc != null) {
            failCallback(exc.getMessage(), 1100001);
        } else {
            failCallback("network request error", 1100001);
        }
    }

    @Override // xyz.adscope.common.network.simple.Callback
    public void onResponse(SimpleResponse<T, String> simpleResponse) {
        if (simpleResponse.isSucceed()) {
            successCallback(simpleResponse.succeed());
        } else {
            failCallback(simpleResponse.failed(), simpleResponse.code());
        }
    }

    public abstract void successCallback(T t);
}
