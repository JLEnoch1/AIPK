package xyz.adscope.common.v2.conn.http;

/* JADX INFO: loaded from: classes6.dex */
public enum RequestMethod {
    POST("POST"),
    GET("GET"),
    DOWNLOAD("DOWNLOAD"),
    STREAM("STREAM"),
    CACHE_IMAGE("CACHE");

    private final String name;

    RequestMethod(String str) {
        this.name = str;
    }

    public String getMethodName() {
        return this.name;
    }
}
