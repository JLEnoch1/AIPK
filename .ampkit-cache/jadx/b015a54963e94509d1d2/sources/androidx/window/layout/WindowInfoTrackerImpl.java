package androidx.window.layout;

import android.app.Activity;
import androidx.core.util.Consumer;
import androidx.window.layout.WindowInfoTrackerImpl;
import defpackage.ce0;
import defpackage.i13;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import defpackage.vv;
import defpackage.zv;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.flow.c;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInfoTrackerImpl implements WindowInfoTracker {
    private static final int BUFFER_CAPACITY = 10;
    public static final Companion Companion = new Companion(null);
    private final WindowBackend windowBackend;
    private final WindowMetricsCalculator windowMetricsCalculator;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ce0 ce0Var) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1, reason: invalid class name */
    @j90(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", f = "WindowInfoTrackerImpl.kt", l = {54, 55}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements s31<my0<? super WindowLayoutInfo>, o40<? super k34>, Object> {
        final /* synthetic */ Activity $activity;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Activity activity, o40<? super AnonymousClass1> o40Var) {
            super(2, o40Var);
            this.$activity = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
        public static final void m16invokeSuspend$lambda0(vv vvVar, WindowLayoutInfo windowLayoutInfo) {
            pn1.e(windowLayoutInfo, "info");
            vvVar.f(windowLayoutInfo);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            AnonymousClass1 anonymousClass1 = WindowInfoTrackerImpl.this.new AnonymousClass1(this.$activity, o40Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.s31
        public final Object invoke(my0<? super WindowLayoutInfo> my0Var, o40<? super k34> o40Var) {
            return ((AnonymousClass1) create(my0Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0072 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007e A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:17:0x0064, B:21:0x0076, B:23:0x007e), top: B:35:0x0064 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0093 -> B:35:0x0064). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            AnonymousClass1 anonymousClass1;
            my0 my0Var;
            Consumer<WindowLayoutInfo> consumer;
            ChannelIterator it;
            Object objA;
            Object objD = b.d();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        p83.b(obj);
                        my0Var = (my0) this.L$0;
                        final vv vvVarB = zv.b(10, BufferOverflow.DROP_OLDEST, null, 4, null);
                        consumer = new Consumer() { // from class: androidx.window.layout.a
                            @Override // androidx.core.util.Consumer
                            public final void accept(Object obj2) {
                                WindowInfoTrackerImpl.AnonymousClass1.m16invokeSuspend$lambda0(vvVarB, (WindowLayoutInfo) obj2);
                            }
                        };
                        WindowInfoTrackerImpl.this.windowBackend.registerLayoutChangeCallback(this.$activity, new i13(), consumer);
                        it = vvVarB.iterator();
                    } else if (i == 1) {
                        it = (ChannelIterator) this.L$2;
                        consumer = (Consumer) this.L$1;
                        my0 my0Var2 = (my0) this.L$0;
                        p83.b(obj);
                        my0 my0Var3 = my0Var2;
                        anonymousClass1 = this;
                        if (!((Boolean) obj).booleanValue()) {
                            WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) it.next();
                            anonymousClass1.L$0 = my0Var3;
                            anonymousClass1.L$1 = consumer;
                            anonymousClass1.L$2 = it;
                            anonymousClass1.label = 2;
                            if (my0Var3.emit(windowLayoutInfo, anonymousClass1) == objD) {
                                return objD;
                            }
                            my0Var = my0Var3;
                            anonymousClass1.L$0 = my0Var;
                            anonymousClass1.L$1 = consumer;
                            anonymousClass1.L$2 = it;
                            anonymousClass1.label = 1;
                            objA = it.a(anonymousClass1);
                            if (objA != objD) {
                                return objD;
                            }
                            my0Var3 = my0Var;
                            obj = objA;
                            if (!((Boolean) obj).booleanValue()) {
                                WindowInfoTrackerImpl.this.windowBackend.unregisterLayoutChangeCallback(consumer);
                                return k34.f23233a;
                            }
                        }
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = (ChannelIterator) this.L$2;
                        consumer = (Consumer) this.L$1;
                        my0 my0Var4 = (my0) this.L$0;
                        p83.b(obj);
                        my0Var = my0Var4;
                    }
                    anonymousClass1.L$0 = my0Var;
                    anonymousClass1.L$1 = consumer;
                    anonymousClass1.L$2 = it;
                    anonymousClass1.label = 1;
                    objA = it.a(anonymousClass1);
                    if (objA != objD) {
                    }
                } catch (Throwable th) {
                    th = th;
                    WindowInfoTrackerImpl.this.windowBackend.unregisterLayoutChangeCallback(consumer);
                    throw th;
                }
                anonymousClass1 = this;
            } catch (Throwable th2) {
                th = th2;
                anonymousClass1 = this;
            }
        }
    }

    public WindowInfoTrackerImpl(WindowMetricsCalculator windowMetricsCalculator, WindowBackend windowBackend) {
        pn1.f(windowMetricsCalculator, "windowMetricsCalculator");
        pn1.f(windowBackend, "windowBackend");
        this.windowMetricsCalculator = windowMetricsCalculator;
        this.windowBackend = windowBackend;
    }

    @Override // androidx.window.layout.WindowInfoTracker
    public ly0<WindowLayoutInfo> windowLayoutInfo(Activity activity) {
        pn1.f(activity, "activity");
        return c.u(new AnonymousClass1(activity, null));
    }
}
