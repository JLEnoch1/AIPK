package xyz.adscope.common.v2.conn;

/* JADX INFO: loaded from: classes6.dex */
public interface IBaseHttpResponseCallback {
    void failCallback(IHttpRequestError iHttpRequestError);

    void successCallback(IBaseHttpResponse iBaseHttpResponse);
}
