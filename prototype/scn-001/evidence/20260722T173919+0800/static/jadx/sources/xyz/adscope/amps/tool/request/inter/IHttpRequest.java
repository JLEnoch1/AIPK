package xyz.adscope.amps.tool.request.inter;

/* JADX INFO: loaded from: classes6.dex */
public interface IHttpRequest<T> {
    void doRequestWithJson(String str, String str2, IHttpResponseCallback<T> iHttpResponseCallback);

    void requestWithGetMethod(String str, IHttpResponseCallback iHttpResponseCallback);

    void requestWithPostMethod(String str, String str2, IHttpResponseCallback iHttpResponseCallback);
}
