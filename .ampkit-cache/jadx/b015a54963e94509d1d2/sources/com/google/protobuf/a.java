package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0472a;
import com.google.protobuf.k0;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0472a<MessageType, BuilderType>> implements k0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0472a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0472a<MessageType, BuilderType>> implements k0.a {
        protected static UninitializedMessageException n(k0 k0Var) {
            return new UninitializedMessageException(k0Var);
        }

        protected abstract BuilderType i(MessageType messagetype);

        @Override // com.google.protobuf.k0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public BuilderType m(k0 k0Var) {
            if (e().getClass().isInstance(k0Var)) {
                return (BuilderType) i((a) k0Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        @Override // com.google.protobuf.k0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public BuilderType b0(byte[] bArr) throws InvalidProtocolBufferException {
            return (BuilderType) l(bArr, 0, bArr.length);
        }

        public abstract BuilderType l(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException;
    }

    private String k(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Override // com.google.protobuf.k0
    public ByteString a() {
        try {
            ByteString.g gVarNewCodedBuilder = ByteString.newCodedBuilder(b());
            f(gVarNewCodedBuilder.b());
            return gVarNewCodedBuilder.a();
        } catch (IOException e) {
            throw new RuntimeException(k("ByteString"), e);
        }
    }

    @Override // com.google.protobuf.k0
    public byte[] c() {
        try {
            byte[] bArr = new byte[b()];
            CodedOutputStream codedOutputStreamE0 = CodedOutputStream.e0(bArr);
            f(codedOutputStreamE0);
            codedOutputStreamE0.d();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(k("byte array"), e);
        }
    }

    int i() {
        throw new UnsupportedOperationException();
    }

    int j(w0 w0Var) {
        int i = i();
        if (i != -1) {
            return i;
        }
        int iE = w0Var.e(this);
        n(iE);
        return iE;
    }

    UninitializedMessageException l() {
        return new UninitializedMessageException(this);
    }

    void n(int i) {
        throw new UnsupportedOperationException();
    }
}
