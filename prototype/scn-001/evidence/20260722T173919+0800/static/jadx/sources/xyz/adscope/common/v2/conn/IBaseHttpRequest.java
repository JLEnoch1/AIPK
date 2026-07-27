package xyz.adscope.common.v2.conn;

/* JADX INFO: loaded from: classes6.dex */
public interface IBaseHttpRequest {
    void requestWithGetMethod(String str, IBaseHttpResponseCallback iBaseHttpResponseCallback);

    void requestWithPostMethod(String str, String str2, IBaseHttpResponseCallback iBaseHttpResponseCallback);

    void requestWithStreamMethod(String str, byte[] bArr, IBaseHttpResponseCallback iBaseHttpResponseCallback);
}
