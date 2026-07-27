package com.netease.nimlib.sdk.generic.result;

import androidx.annotation.NonNull;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class GenericTypeAPICallResult implements Serializable {
    private Object data;

    @NonNull
    private final String name;

    @NonNull
    private final String result;
    private long sn;

    public GenericTypeAPICallResult(@NonNull String str, @NonNull String str2) {
        this.sn = 0L;
        this.data = null;
        this.name = str;
        this.result = str2;
    }

    public Object getData() {
        return this.data;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    @NonNull
    public String getResult() {
        return this.result;
    }

    public long getSn() {
        return this.sn;
    }

    public GenericTypeAPICallResult(long j, Object obj, @NonNull String str, @NonNull String str2) {
        this.sn = j;
        this.data = obj;
        this.name = str;
        this.result = str2;
    }
}
