package com.netease.nimlib.sdk.generic.param;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class GenericTypeAPICallParam {
    private Object data;

    @NonNull
    private final String name;

    @NonNull
    private final String param;
    private long sn;

    public GenericTypeAPICallParam(@NonNull String str, @NonNull String str2) {
        this.sn = 0L;
        this.data = null;
        this.name = str;
        this.param = str2;
    }

    public Object getData() {
        return this.data;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    @NonNull
    public String getParam() {
        return this.param;
    }

    public long getSn() {
        return this.sn;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.name) || TextUtils.isEmpty(this.param)) ? false : true;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public void setSn(long j) {
        this.sn = j;
    }

    public GenericTypeAPICallParam(long j, Object obj, @NonNull String str, @NonNull String str2) {
        this.sn = j;
        this.data = obj;
        this.name = str;
        this.param = str2;
    }
}
