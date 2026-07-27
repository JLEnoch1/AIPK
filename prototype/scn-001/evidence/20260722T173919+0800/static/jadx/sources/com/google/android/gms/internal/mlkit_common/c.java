package com.google.android.gms.internal.mlkit_common;

import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f10649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f10650c;

    c(Object obj, Object obj2, Object obj3) {
        this.f10648a = obj;
        this.f10649b = obj2;
        this.f10650c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f10650c;
        Object obj2 = this.f10649b;
        Object obj3 = this.f10648a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(obj2) + " and " + String.valueOf(obj3) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(obj));
    }
}
