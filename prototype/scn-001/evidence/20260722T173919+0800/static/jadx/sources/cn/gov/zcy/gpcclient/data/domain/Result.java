package cn.gov.zcy.gpcclient.data.domain;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class Result<T> {
    public String code;
    private T data;
    public String message;
    private T result;
    public boolean success;

    public T getData() {
        T t = this.data;
        return t != null ? t : this.result;
    }

    public String toString() {
        return "Result{data=" + this.data + ", code='" + this.code + "', message='" + this.message + "', success=" + this.success + '}';
    }
}
