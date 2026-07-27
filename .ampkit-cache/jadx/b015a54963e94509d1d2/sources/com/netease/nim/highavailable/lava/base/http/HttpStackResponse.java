package com.netease.nim.highavailable.lava.base.http;

import com.netease.nim.highavailable.lava.base.annotation.CalledByNative;
import com.netease.nim.highavailable.lava.base.annotation.Keep;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class HttpStackResponse {
    public int code;
    public String headers;
    public long lastModified;
    public String result;

    @Keep
    @CalledByNative
    public int getCode() {
        return this.code;
    }

    @Keep
    @CalledByNative
    public String getHeaderFields() {
        return this.headers;
    }

    @Keep
    @CalledByNative
    public long getLastModified() {
        return this.lastModified;
    }

    @Keep
    @CalledByNative
    public String getResult() {
        return this.result;
    }

    public String toString() {
        return "code:" + this.code + ", headers:" + this.headers + ", res:" + this.result;
    }
}
