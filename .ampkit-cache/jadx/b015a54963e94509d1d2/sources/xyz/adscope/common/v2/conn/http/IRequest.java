package xyz.adscope.common.v2.conn.http;

/* JADX INFO: loaded from: classes6.dex */
public interface IRequest {
    CommonHeader getHeader();

    byte[] getRequestBodyBytes();

    RequestMethod getRequestMethod();

    String getRequestURL();

    boolean isAutoRedirected();
}
