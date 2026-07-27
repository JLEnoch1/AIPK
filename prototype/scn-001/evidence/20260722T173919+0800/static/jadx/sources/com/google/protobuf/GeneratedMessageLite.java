package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.GeneratedMessageLite.a;
import com.google.protobuf.WireFormat;
import com.google.protobuf.a;
import com.google.protobuf.e;
import com.google.protobuf.k0;
import com.google.protobuf.t;
import com.google.protobuf.x;
import defpackage.b82;
import defpackage.e23;
import defpackage.eq2;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a<MessageType, BuilderType> {
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected d1 unknownFields = d1.e();
    protected int memoizedSerializedSize = -1;

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final Class<?> messageClass;
        private final String messageClassName;

        SerializedForm(k0 k0Var) {
            Class<?> cls = k0Var.getClass();
            this.messageClass = cls;
            this.messageClassName = cls.getName();
            this.asBytes = k0Var.c();
        }

        public static SerializedForm of(k0 k0Var) {
            return new SerializedForm(k0Var);
        }

        @Deprecated
        private Object readResolveFallback() throws ObjectStreamException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((k0) declaredField.get(null)).d().b0(this.asBytes).T();
            } catch (InvalidProtocolBufferException e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException e4) {
                throw new RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e4);
            } catch (SecurityException e5) {
                throw new RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e5);
            }
        }

        private Class<?> resolveMessageClass() throws ClassNotFoundException {
            Class<?> cls = this.messageClass;
            return cls != null ? cls : Class.forName(this.messageClassName);
        }

        protected Object readResolve() throws ObjectStreamException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((k0) declaredField.get(null)).d().b0(this.asBytes).T();
            } catch (InvalidProtocolBufferException e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException unused) {
                return readResolveFallback();
            } catch (SecurityException e4) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e4);
            }
        }
    }

    public static abstract class a<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.AbstractC0472a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f11655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f11656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected boolean f11657c = false;

        protected a(MessageType messagetype) {
            this.f11655a = messagetype;
            this.f11656b = (MessageType) messagetype.r(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        }

        private void z(MessageType messagetype, MessageType messagetype2) {
            t0.a().e(messagetype).a(messagetype, messagetype2);
        }

        @Override // com.google.protobuf.k0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) T();
            if (messagetype.h()) {
                return messagetype;
            }
            throw a.AbstractC0472a.n(messagetype);
        }

        @Override // com.google.protobuf.k0.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public MessageType T() {
            if (this.f11657c) {
                return this.f11656b;
            }
            this.f11656b.z();
            this.f11657c = true;
            return this.f11656b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            e23.a aVar = (BuilderType) e().d();
            aVar.w(T());
            return aVar;
        }

        protected final void s() {
            if (this.f11657c) {
                t();
                this.f11657c = false;
            }
        }

        protected void t() {
            MessageType messagetype = (MessageType) this.f11656b.r(MethodToInvoke.NEW_MUTABLE_INSTANCE);
            z(messagetype, this.f11656b);
            this.f11656b = messagetype;
        }

        @Override // defpackage.b82
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public MessageType e() {
            return this.f11655a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.a.AbstractC0472a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public BuilderType i(MessageType messagetype) {
            return (BuilderType) w(messagetype);
        }

        public BuilderType w(MessageType messagetype) {
            s();
            z(this.f11656b, messagetype);
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0472a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public BuilderType l(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            return (BuilderType) y(bArr, i, i2, o.b());
        }

        public BuilderType y(byte[] bArr, int i, int i2, o oVar) throws InvalidProtocolBufferException {
            s();
            try {
                t0.a().e(this.f11656b).h(this.f11656b, bArr, i, i + i2, new e.b(oVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }
    }

    protected static class b<T extends GeneratedMessageLite<T, ?>> extends com.google.protobuf.b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f11658b;

        public b(T t) {
            this.f11658b = t;
        }

        @Override // defpackage.eq2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T b(i iVar, o oVar) throws InvalidProtocolBufferException {
            return (T) GeneratedMessageLite.E(this.f11658b, iVar, oVar);
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends GeneratedMessageLite<MessageType, BuilderType> implements b82 {
        protected t<d> extensions = t.h();

        t<d> I() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.k0
        public /* bridge */ /* synthetic */ k0.a d() {
            return super.d();
        }

        @Override // com.google.protobuf.GeneratedMessageLite, defpackage.b82
        public /* bridge */ /* synthetic */ k0 e() {
            return super.e();
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.k0
        public /* bridge */ /* synthetic */ k0.a toBuilder() {
            return super.toBuilder();
        }
    }

    static final class d implements t.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final x.d<?> f11659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WireFormat.FieldType f11661c;
        final boolean d;
        final boolean e;

        @Override // com.google.protobuf.t.b
        public boolean I() {
            return this.d;
        }

        @Override // com.google.protobuf.t.b
        public WireFormat.FieldType J() {
            return this.f11661c;
        }

        @Override // com.google.protobuf.t.b
        public WireFormat.JavaType L() {
            return this.f11661c.getJavaType();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f11660b - dVar.f11660b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.t.b
        public k0.a b(k0.a aVar, k0 k0Var) {
            return ((a) aVar).w((GeneratedMessageLite) k0Var);
        }

        public x.d<?> c() {
            return this.f11659a;
        }

        @Override // com.google.protobuf.t.b
        public int getNumber() {
            return this.f11660b;
        }

        @Override // com.google.protobuf.t.b
        public boolean isPacked() {
            return this.e;
        }
    }

    public static class e<ContainingType extends k0, Type> extends m<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k0 f11662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f11663b;

        public WireFormat.FieldType a() {
            return this.f11663b.J();
        }

        public k0 b() {
            return this.f11662a;
        }

        public int c() {
            return this.f11663b.getNumber();
        }

        public boolean d() {
            return this.f11663b.d;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.x$g] */
    protected static x.g A(x.g gVar) {
        int size = gVar.size();
        return gVar.b2(size == 0 ? 10 : size * 2);
    }

    protected static Object C(k0 k0Var, String str, Object[] objArr) {
        return new u0(k0Var, str, objArr);
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T D(T t, byte[] bArr) throws InvalidProtocolBufferException {
        return (T) p(F(t, bArr, 0, bArr.length, o.b()));
    }

    static <T extends GeneratedMessageLite<T, ?>> T E(T t, i iVar, o oVar) throws InvalidProtocolBufferException {
        T t2 = (T) t.r(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            w0 w0VarE = t0.a().e(t2);
            w0VarE.g(t2, j.P(iVar), oVar);
            w0VarE.c(t2);
            return t2;
        } catch (IOException e2) {
            if (e2.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e2.getCause());
            }
            throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(t2);
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw e3;
        }
    }

    static <T extends GeneratedMessageLite<T, ?>> T F(T t, byte[] bArr, int i, int i2, o oVar) throws InvalidProtocolBufferException {
        T t2 = (T) t.r(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            w0 w0VarE = t0.a().e(t2);
            w0VarE.h(t2, bArr, i, i + i2, new e.b(oVar));
            w0VarE.c(t2);
            if (t2.memoizedHashCode == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e2) {
            if (e2.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e2.getCause());
            }
            throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(t2);
        }
    }

    protected static <T extends GeneratedMessageLite<?, ?>> void G(Class<T> cls, T t) {
        defaultInstanceMap.put(cls, t);
    }

    private static <T extends GeneratedMessageLite<T, ?>> T p(T t) throws InvalidProtocolBufferException {
        if (t == null || t.h()) {
            return t;
        }
        throw t.l().asInvalidProtocolBufferException().setUnfinishedMessage(t);
    }

    protected static x.g u() {
        return w.i();
    }

    static <T extends GeneratedMessageLite<?, ?>> T v(Class<T> cls) {
        GeneratedMessageLite<?, ?> generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (generatedMessageLite == null) {
            generatedMessageLite = (T) ((GeneratedMessageLite) f1.j(cls)).e();
            if (generatedMessageLite == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, generatedMessageLite);
        }
        return (T) generatedMessageLite;
    }

    static Object x(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final <T extends GeneratedMessageLite<T, ?>> boolean y(T t, boolean z) {
        byte bByteValue = ((Byte) t.r(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = t0.a().e(t).d(t);
        if (z) {
            t.s(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zD ? t : null);
        }
        return zD;
    }

    @Override // com.google.protobuf.k0
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final BuilderType d() {
        return (BuilderType) r(MethodToInvoke.NEW_BUILDER);
    }

    @Override // com.google.protobuf.k0
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        BuilderType buildertype = (BuilderType) r(MethodToInvoke.NEW_BUILDER);
        buildertype.w(this);
        return buildertype;
    }

    @Override // com.google.protobuf.k0
    public int b() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = t0.a().e(this).e(this);
        }
        return this.memoizedSerializedSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (e().getClass().isInstance(obj)) {
            return t0.a().e(this).i(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // com.google.protobuf.k0
    public void f(CodedOutputStream codedOutputStream) throws IOException {
        t0.a().e(this).b(this, k.P(codedOutputStream));
    }

    @Override // com.google.protobuf.k0
    public final eq2<MessageType> g() {
        return (eq2) r(MethodToInvoke.GET_PARSER);
    }

    @Override // defpackage.b82
    public final boolean h() {
        return y(this, true);
    }

    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iF = t0.a().e(this).f(this);
        this.memoizedHashCode = iF;
        return iF;
    }

    @Override // com.google.protobuf.a
    int i() {
        return this.memoizedSerializedSize;
    }

    @Override // com.google.protobuf.a
    void n(int i) {
        this.memoizedSerializedSize = i;
    }

    Object o() throws Exception {
        return r(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    protected final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType q() {
        return (BuilderType) r(MethodToInvoke.NEW_BUILDER);
    }

    protected Object r(MethodToInvoke methodToInvoke) {
        return t(methodToInvoke, null, null);
    }

    protected Object s(MethodToInvoke methodToInvoke, Object obj) {
        return t(methodToInvoke, obj, null);
    }

    protected abstract Object t(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    public String toString() {
        return l0.e(this, super.toString());
    }

    @Override // defpackage.b82
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final MessageType e() {
        return (MessageType) r(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    protected void z() {
        t0.a().e(this).c(this);
    }
}
