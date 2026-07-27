package com.google.protobuf;

import com.google.protobuf.e;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
interface w0<T> {
    void a(T t, T t2);

    void b(T t, Writer writer) throws IOException;

    void c(T t);

    boolean d(T t);

    int e(T t);

    int f(T t);

    void g(T t, v0 v0Var, o oVar) throws IOException;

    void h(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException;

    boolean i(T t, T t2);

    T newInstance();
}
