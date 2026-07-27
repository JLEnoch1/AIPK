package kotlinx.coroutines.debug.internal;

import defpackage.g50;
import defpackage.k34;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.so3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.o;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class DebugCoroutineInfoImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<CoroutineContext> f23543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23544c;
    public Thread d;
    private WeakReference<g50> e;

    private final List<StackTraceElement> b() {
        return o.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004a -> B:25:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005b -> B:24:0x005e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(oh3<? super StackTraceElement> oh3Var, g50 g50Var, o40<? super k34> o40Var) {
        DebugCoroutineInfoImpl$yieldFrames$1 debugCoroutineInfoImpl$yieldFrames$1;
        DebugCoroutineInfoImpl debugCoroutineInfoImpl;
        if (o40Var instanceof DebugCoroutineInfoImpl$yieldFrames$1) {
            debugCoroutineInfoImpl$yieldFrames$1 = (DebugCoroutineInfoImpl$yieldFrames$1) o40Var;
            int i = debugCoroutineInfoImpl$yieldFrames$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                debugCoroutineInfoImpl$yieldFrames$1.label = i - Integer.MIN_VALUE;
            } else {
                debugCoroutineInfoImpl$yieldFrames$1 = new DebugCoroutineInfoImpl$yieldFrames$1(this, o40Var);
            }
        }
        Object obj = debugCoroutineInfoImpl$yieldFrames$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = debugCoroutineInfoImpl$yieldFrames$1.label;
        if (i2 == 0) {
            p83.b(obj);
            debugCoroutineInfoImpl = this;
            if (g50Var == null) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g50 g50Var2 = (g50) debugCoroutineInfoImpl$yieldFrames$1.L$2;
            oh3<? super StackTraceElement> oh3Var2 = (oh3) debugCoroutineInfoImpl$yieldFrames$1.L$1;
            debugCoroutineInfoImpl = (DebugCoroutineInfoImpl) debugCoroutineInfoImpl$yieldFrames$1.L$0;
            p83.b(obj);
            oh3<? super StackTraceElement> oh3Var3 = oh3Var2;
            g50Var = g50Var2;
            oh3Var = oh3Var3;
            g50Var = g50Var.getCallerFrame();
            if (g50Var == null) {
                return k34.f23233a;
            }
            if (g50Var == null) {
                StackTraceElement stackTraceElement = g50Var.getStackTraceElement();
                if (stackTraceElement != null) {
                    debugCoroutineInfoImpl$yieldFrames$1.L$0 = debugCoroutineInfoImpl;
                    debugCoroutineInfoImpl$yieldFrames$1.L$1 = oh3Var;
                    debugCoroutineInfoImpl$yieldFrames$1.L$2 = g50Var;
                    debugCoroutineInfoImpl$yieldFrames$1.label = 1;
                    if (oh3Var.a(stackTraceElement, debugCoroutineInfoImpl$yieldFrames$1) == objD) {
                        return objD;
                    }
                    g50 g50Var3 = g50Var;
                    oh3Var2 = oh3Var;
                    g50Var2 = g50Var3;
                    oh3<? super StackTraceElement> oh3Var32 = oh3Var2;
                    g50Var = g50Var2;
                    oh3Var = oh3Var32;
                }
                g50Var = g50Var.getCallerFrame();
                if (g50Var == null) {
                }
                if (g50Var == null) {
                    return k34.f23233a;
                }
            }
        }
    }

    public final so3 c() {
        return null;
    }

    public final List<StackTraceElement> d() {
        return b();
    }

    public final g50 e() {
        WeakReference<g50> weakReference = this.e;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final String f() {
        return this.f23544c;
    }

    public final List<StackTraceElement> g() {
        g50 g50VarE = e();
        if (g50VarE == null) {
            return o.j();
        }
        ArrayList arrayList = new ArrayList();
        while (g50VarE != null) {
            StackTraceElement stackTraceElement = g50VarE.getStackTraceElement();
            if (stackTraceElement != null) {
                arrayList.add(stackTraceElement);
            }
            g50VarE = g50VarE.getCallerFrame();
        }
        return arrayList;
    }

    public final CoroutineContext getContext() {
        return this.f23543b.get();
    }

    public String toString() {
        return "DebugCoroutineInfo(state=" + f() + ",context=" + getContext() + ')';
    }
}
