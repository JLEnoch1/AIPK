package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import defpackage.ce0;
import defpackage.e31;
import defpackage.eq1;
import defpackage.jj0;
import defpackage.k34;
import defpackage.lu;
import defpackage.nc1;
import defpackage.pn1;
import defpackage.qf2;
import defpackage.z33;
import defpackage.zj0;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: loaded from: classes5.dex */
public final class HandlerContext extends nc1 {
    private volatile HandlerContext _immediate;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f23510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23512c;
    private final HandlerContext d;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ lu f23513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HandlerContext f23514b;

        public a(lu luVar, HandlerContext handlerContext) {
            this.f23513a = luVar;
            this.f23514b = handlerContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f23513a.p(this.f23514b, k34.f23233a);
        }
    }

    private HandlerContext(Handler handler, String str, boolean z) {
        super(null);
        this.f23510a = handler;
        this.f23511b = str;
        this.f23512c = z;
        this._immediate = z ? this : null;
        HandlerContext handlerContext = this._immediate;
        if (handlerContext == null) {
            handlerContext = new HandlerContext(handler, str, true);
            this._immediate = handlerContext;
        }
        this.d = handlerContext;
    }

    private final void T(CoroutineContext coroutineContext, Runnable runnable) {
        eq1.c(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        jj0.b().dispatch(coroutineContext, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(HandlerContext handlerContext, Runnable runnable) {
        handlerContext.f23510a.removeCallbacks(runnable);
    }

    @Override // defpackage.s02
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public HandlerContext J() {
        return this.d;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.f23510a.post(runnable)) {
            return;
        }
        T(coroutineContext, runnable);
    }

    public boolean equals(Object obj) {
        return (obj instanceof HandlerContext) && ((HandlerContext) obj).f23510a == this.f23510a;
    }

    @Override // defpackage.lh0
    public void h(long j, lu<? super k34> luVar) {
        final a aVar = new a(luVar, this);
        if (this.f23510a.postDelayed(aVar, z33.e(j, 4611686018427387903L))) {
            luVar.l(new e31<Throwable, k34>() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
                    invoke2(th);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    this.this$0.f23510a.removeCallbacks(aVar);
                }
            });
        } else {
            T(luVar.getContext(), aVar);
        }
    }

    public int hashCode() {
        return System.identityHashCode(this.f23510a);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return (this.f23512c && pn1.a(Looper.myLooper(), this.f23510a.getLooper())) ? false : true;
    }

    @Override // defpackage.nc1, defpackage.lh0
    public zj0 m(long j, final Runnable runnable, CoroutineContext coroutineContext) {
        if (this.f23510a.postDelayed(runnable, z33.e(j, 4611686018427387903L))) {
            return new zj0() { // from class: mc1
                @Override // defpackage.zj0
                public final void dispose() {
                    HandlerContext.V(this.f24162a, runnable);
                }
            };
        }
        T(coroutineContext, runnable);
        return qf2.f25541a;
    }

    @Override // defpackage.s02, kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String strM = M();
        if (strM != null) {
            return strM;
        }
        String string = this.f23511b;
        if (string == null) {
            string = this.f23510a.toString();
        }
        if (!this.f23512c) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ HandlerContext(Handler handler, String str, int i, ce0 ce0Var) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public HandlerContext(Handler handler, String str) {
        this(handler, str, false);
    }
}
