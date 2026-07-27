package kotlin.jvm.internal;

import defpackage.at1;
import defpackage.js1;
import defpackage.ms1;
import defpackage.t43;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KParameter;
import kotlin.reflect.KVisibility;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CallableReference implements js1, Serializable {
    public static final Object NO_RECEIVER = NoReceiver.INSTANCE;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient js1 reflected;
    private final String signature;

    private static class NoReceiver implements Serializable {
        private static final NoReceiver INSTANCE = new NoReceiver();

        private NoReceiver() {
        }

        private Object readResolve() throws ObjectStreamException {
            return INSTANCE;
        }
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    @Override // defpackage.js1
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.js1
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public js1 compute() {
        js1 js1Var = this.reflected;
        if (js1Var != null) {
            return js1Var;
        }
        js1 js1VarComputeReflected = computeReflected();
        this.reflected = js1VarComputeReflected;
        return js1VarComputeReflected;
    }

    protected abstract js1 computeReflected();

    @Override // defpackage.is1
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // defpackage.js1
    public String getName() {
        return this.name;
    }

    public ms1 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? t43.c(cls) : t43.b(cls);
    }

    @Override // defpackage.js1
    public List<KParameter> getParameters() {
        return getReflected().getParameters();
    }

    protected js1 getReflected() {
        js1 js1VarCompute = compute();
        if (js1VarCompute != this) {
            return js1VarCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // defpackage.js1
    public at1 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.js1
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.js1
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.js1
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.js1
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.js1
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.js1
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    protected CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    protected CallableReference(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }
}
