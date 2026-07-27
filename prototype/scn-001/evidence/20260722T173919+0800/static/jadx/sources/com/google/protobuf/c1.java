package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
abstract class c1<T, B> {
    c1() {
    }

    abstract void a(B b2, int i, int i2);

    abstract void b(B b2, int i, long j);

    abstract void c(B b2, int i, T t);

    abstract void d(B b2, int i, ByteString byteString);

    abstract void e(B b2, int i, long j);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t);

    abstract int i(T t);

    abstract void j(Object obj);

    abstract T k(T t, T t2);

    final void l(B b2, v0 v0Var) throws IOException {
        while (v0Var.F() != Integer.MAX_VALUE && m(b2, v0Var)) {
        }
    }

    final boolean m(B b2, v0 v0Var) throws IOException {
        int tag = v0Var.getTag();
        int iA = WireFormat.a(tag);
        int iB = WireFormat.b(tag);
        if (iB == 0) {
            e(b2, iA, v0Var.N());
            return true;
        }
        if (iB == 1) {
            b(b2, iA, v0Var.a());
            return true;
        }
        if (iB == 2) {
            d(b2, iA, v0Var.r());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            a(b2, iA, v0Var.y());
            return true;
        }
        B bN = n();
        int iC = WireFormat.c(iA, 4);
        l(bN, v0Var);
        if (iC != v0Var.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        c(b2, iA, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b2);

    abstract void p(Object obj, T t);

    abstract boolean q(v0 v0Var);

    abstract T r(B b2);

    abstract void s(T t, Writer writer) throws IOException;

    abstract void t(T t, Writer writer) throws IOException;
}
