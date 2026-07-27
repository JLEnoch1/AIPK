package xyz.adscope.common.v2.conn.http;

import xyz.adscope.common.v2.conn.IBaseHttpResponse;

/* JADX INFO: loaded from: classes6.dex */
public class HttpRedirected implements IBaseHttpResponse {
    private final int mCode;
    private final String mLocated;

    public HttpRedirected(int i, String str) {
        this.mCode = i;
        this.mLocated = str;
    }

    @Override // xyz.adscope.common.v2.conn.IBaseHttpResponse
    public int getResponseCode() {
        return this.mCode;
    }

    @Override // xyz.adscope.common.v2.conn.IBaseHttpResponse
    public String getResponseResult() {
        return this.mLocated;
    }
}
