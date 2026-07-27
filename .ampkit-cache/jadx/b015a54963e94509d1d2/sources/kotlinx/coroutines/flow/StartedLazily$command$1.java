package kotlinx.coroutines.flow;

import defpackage.fp3;
import defpackage.j90;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", l = {155}, m = "invokeSuspend")
final class StartedLazily$command$1 extends SuspendLambda implements s31<my0<? super SharingCommand>, o40<? super k34>, Object> {
    final /* synthetic */ fp3<Integer> $subscriptionCount;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StartedLazily$command$1$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$BooleanRef f23610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ my0<SharingCommand> f23611b;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Ref$BooleanRef ref$BooleanRef, my0<? super SharingCommand> my0Var) {
            this.f23610a = ref$BooleanRef;
            this.f23611b = my0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object b(int i, o40<? super k34> o40Var) {
            StartedLazily$command$1$1$emit$1 startedLazily$command$1$1$emit$1;
            if (o40Var instanceof StartedLazily$command$1$1$emit$1) {
                startedLazily$command$1$1$emit$1 = (StartedLazily$command$1$1$emit$1) o40Var;
                int i2 = startedLazily$command$1$1$emit$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    startedLazily$command$1$1$emit$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, o40Var);
                }
            }
            Object obj = startedLazily$command$1$1$emit$1.result;
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i3 = startedLazily$command$1$1$emit$1.label;
            if (i3 == 0) {
                p83.b(obj);
                if (i > 0) {
                    Ref$BooleanRef ref$BooleanRef = this.f23610a;
                    if (!ref$BooleanRef.element) {
                        ref$BooleanRef.element = true;
                        my0<SharingCommand> my0Var = this.f23611b;
                        SharingCommand sharingCommand = SharingCommand.START;
                        startedLazily$command$1$1$emit$1.label = 1;
                        if (my0Var.emit(sharingCommand, startedLazily$command$1$1$emit$1) == objD) {
                            return objD;
                        }
                    }
                }
                return k34.f23233a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            return k34.f23233a;
        }

        @Override // defpackage.my0
        public /* bridge */ /* synthetic */ Object emit(Object obj, o40 o40Var) {
            return b(((Number) obj).intValue(), o40Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StartedLazily$command$1(fp3<Integer> fp3Var, o40<? super StartedLazily$command$1> o40Var) {
        super(2, o40Var);
        this.$subscriptionCount = fp3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        StartedLazily$command$1 startedLazily$command$1 = new StartedLazily$command$1(this.$subscriptionCount, o40Var);
        startedLazily$command$1.L$0 = obj;
        return startedLazily$command$1;
    }

    @Override // defpackage.s31
    public final Object invoke(my0<? super SharingCommand> my0Var, o40<? super k34> o40Var) {
        return ((StartedLazily$command$1) create(my0Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            my0 my0Var = (my0) this.L$0;
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            fp3<Integer> fp3Var = this.$subscriptionCount;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(ref$BooleanRef, my0Var);
            this.label = 1;
            if (fp3Var.collect(anonymousClass1, this) == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
