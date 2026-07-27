package com.google.common.hash;

import com.google.errorprone.annotations.DoNotMock;
import defpackage.k03;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
@DoNotMock("Implement with a lambda")
public interface Funnel<T> extends Serializable {
    void funnel(T t, k03 k03Var);
}
