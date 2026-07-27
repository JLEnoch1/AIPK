package com.netease.yunxin.artemis.Network;

import anet.channel.request.Request;

/* JADX INFO: loaded from: classes4.dex */
public enum HttpRequestMethod {
    DELETE("DELETE"),
    GET("GET"),
    HEAD(Request.Method.HEAD),
    OPTIONS(Request.Method.OPTION),
    POST("POST"),
    PUT("PUT"),
    TRACE("TRACE");

    String key;

    HttpRequestMethod(String str) {
        this.key = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.key;
    }
}
