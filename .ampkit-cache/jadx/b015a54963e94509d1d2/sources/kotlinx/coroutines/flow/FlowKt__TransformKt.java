package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.cl1;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__TransformKt {
    public static final <T> ly0<T> a(final ly0<? extends T> ly0Var, final s31<? super T, ? super o40<? super k34>, ? extends Object> s31Var) {
        return new ly0<T>() { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements my0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ my0 f23604a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ s31 f23605b;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
                @j90(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_OUTPUT_LOG, 224}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(o40 o40Var) {
                        super(o40Var);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(my0 my0Var, s31 s31Var) {
                    this.f23604a = my0Var;
                    this.f23605b = s31Var;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.my0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T t, o40<? super k34> o40Var) {
                    AnonymousClass1 anonymousClass1;
                    Object obj;
                    my0 my0Var;
                    if (o40Var instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) o40Var;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(o40Var);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objD = kotlin.coroutines.intrinsics.b.d();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        p83.b(obj2);
                        my0 my0Var2 = this.f23604a;
                        s31 s31Var = this.f23605b;
                        anonymousClass1.L$0 = t;
                        anonymousClass1.L$1 = my0Var2;
                        anonymousClass1.label = 1;
                        cl1.c(6);
                        Object objInvoke = s31Var.invoke(t, anonymousClass1);
                        cl1.c(7);
                        if (objInvoke == objD) {
                            return objD;
                        }
                        obj = t;
                        my0Var = my0Var2;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p83.b(obj2);
                            return k34.f23233a;
                        }
                        my0 my0Var3 = (my0) anonymousClass1.L$1;
                        obj = anonymousClass1.L$0;
                        p83.b(obj2);
                        my0Var = my0Var3;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (my0Var.emit(obj, anonymousClass1) == objD) {
                        return objD;
                    }
                    return k34.f23233a;
                }
            }

            @Override // defpackage.ly0
            public Object collect(my0 my0Var, o40 o40Var) {
                Object objCollect = ly0Var.collect(new AnonymousClass2(my0Var, s31Var), o40Var);
                return objCollect == kotlin.coroutines.intrinsics.b.d() ? objCollect : k34.f23233a;
            }
        };
    }
}
