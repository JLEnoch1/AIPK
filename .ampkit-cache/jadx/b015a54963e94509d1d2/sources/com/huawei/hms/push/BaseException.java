package com.huawei.hms.push;

import com.huawei.hms.aaid.constant.ErrorEnum;

/* JADX INFO: loaded from: classes4.dex */
public class BaseException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ErrorEnum f12447b;

    public BaseException(int i) {
        ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(i);
        this.f12447b = errorEnumFromCode;
        this.f12446a = errorEnumFromCode.getExternalCode();
    }

    public int getErrorCode() {
        return this.f12446a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f12447b.getMessage();
    }
}
