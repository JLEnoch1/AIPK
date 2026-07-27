package com.google.protobuf;

import com.google.protobuf.t;
import com.google.protobuf.t.b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class p<T extends t.b<T>> {
    p() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(o oVar, k0 k0Var, int i);

    abstract t<T> c(Object obj);

    abstract t<T> d(Object obj);

    abstract boolean e(k0 k0Var);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(v0 v0Var, Object obj, o oVar, t<T> tVar, UB ub, c1<UT, UB> c1Var) throws IOException;

    abstract void h(v0 v0Var, Object obj, o oVar, t<T> tVar) throws IOException;

    abstract void i(ByteString byteString, Object obj, o oVar, t<T> tVar) throws IOException;

    abstract void j(Writer writer, Map.Entry<?, ?> entry) throws IOException;
}
