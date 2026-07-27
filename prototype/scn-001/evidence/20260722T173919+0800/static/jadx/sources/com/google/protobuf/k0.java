package com.google.protobuf;

import defpackage.b82;
import defpackage.eq2;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface k0 extends b82 {

    public interface a extends b82, Cloneable {
        k0 T();

        a b0(byte[] bArr) throws InvalidProtocolBufferException;

        k0 build();

        a m(k0 k0Var);
    }

    ByteString a();

    int b();

    byte[] c();

    a d();

    void f(CodedOutputStream codedOutputStream) throws IOException;

    eq2<? extends k0> g();

    a toBuilder();
}
