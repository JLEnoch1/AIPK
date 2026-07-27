package kotlinx.coroutines.flow;

import defpackage.bd2;
import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.o40;
import defpackage.p83;
import defpackage.rp;
import defpackage.s31;
import defpackage.wi3;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {214, 218, 219, 225}, m = "invokeSuspend")
final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
    final /* synthetic */ Object $initialValue;
    final /* synthetic */ bd2<Object> $shared;
    final /* synthetic */ p $started;
    final /* synthetic */ ly0<Object> $upstream;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements s31<Integer, o40<? super Boolean>, Object> {
        /* synthetic */ int I$0;
        int label;

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(2, o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(o40Var);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        public final Object invoke(int i, o40<? super Boolean> o40Var) {
            return ((AnonymousClass1) create(Integer.valueOf(i), o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // defpackage.s31
        public /* bridge */ /* synthetic */ Object invoke(Integer num, o40<? super Boolean> o40Var) {
            return invoke(num.intValue(), o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            return rp.a(this.I$0 > 0);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {227}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements s31<SharingCommand, o40<? super k34>, Object> {
        final /* synthetic */ Object $initialValue;
        final /* synthetic */ bd2<Object> $shared;
        final /* synthetic */ ly0<Object> $upstream;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2$a */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f23599a;

            static {
                int[] iArr = new int[SharingCommand.values().length];
                iArr[SharingCommand.START.ordinal()] = 1;
                iArr[SharingCommand.STOP.ordinal()] = 2;
                iArr[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                f23599a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ly0<Object> ly0Var, bd2<Object> bd2Var, Object obj, o40<? super AnonymousClass2> o40Var) {
            super(2, o40Var);
            this.$upstream = ly0Var;
            this.$shared = bd2Var;
            this.$initialValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, o40Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.s31
        public final Object invoke(SharingCommand sharingCommand, o40<? super k34> o40Var) {
            return ((AnonymousClass2) create(sharingCommand, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                int i2 = a.f23599a[((SharingCommand) this.L$0).ordinal()];
                if (i2 == 1) {
                    ly0<Object> ly0Var = this.$upstream;
                    bd2<Object> bd2Var = this.$shared;
                    this.label = 1;
                    if (ly0Var.collect(bd2Var, this) == objD) {
                        return objD;
                    }
                } else if (i2 == 3) {
                    Object obj2 = this.$initialValue;
                    if (obj2 == wi3.f27426a) {
                        this.$shared.i();
                    } else {
                        this.$shared.a(obj2);
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__ShareKt$launchSharing$1(p pVar, ly0<Object> ly0Var, bd2<Object> bd2Var, Object obj, o40<? super FlowKt__ShareKt$launchSharing$1> o40Var) {
        super(2, o40Var);
        this.$started = pVar;
        this.$upstream = ly0Var;
        this.$shared = bd2Var;
        this.$initialValue = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        return new FlowKt__ShareKt$launchSharing$1(this.$started, this.$upstream, this.$shared, this.$initialValue, o40Var);
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
        return ((FlowKt__ShareKt$launchSharing$1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0068 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r7.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r4) goto L1d
            if (r1 == r3) goto L21
            if (r1 != r2) goto L15
            goto L21
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            defpackage.p83.b(r8)
            goto L5c
        L21:
            defpackage.p83.b(r8)
            goto L8d
        L25:
            defpackage.p83.b(r8)
            kotlinx.coroutines.flow.p r8 = r7.$started
            kotlinx.coroutines.flow.p$a r1 = kotlinx.coroutines.flow.p.f23638a
            kotlinx.coroutines.flow.p r6 = r1.a()
            if (r8 != r6) goto L3f
            ly0<java.lang.Object> r8 = r7.$upstream
            bd2<java.lang.Object> r1 = r7.$shared
            r7.label = r5
            java.lang.Object r8 = r8.collect(r1, r7)
            if (r8 != r0) goto L8d
            return r0
        L3f:
            kotlinx.coroutines.flow.p r8 = r7.$started
            kotlinx.coroutines.flow.p r1 = r1.b()
            r5 = 0
            if (r8 != r1) goto L69
            bd2<java.lang.Object> r8 = r7.$shared
            fp3 r8 = r8.f()
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1 r1 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1
            r1.<init>(r5)
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.flow.c.p(r8, r1, r7)
            if (r8 != r0) goto L5c
            return r0
        L5c:
            ly0<java.lang.Object> r8 = r7.$upstream
            bd2<java.lang.Object> r1 = r7.$shared
            r7.label = r3
            java.lang.Object r8 = r8.collect(r1, r7)
            if (r8 != r0) goto L8d
            return r0
        L69:
            kotlinx.coroutines.flow.p r8 = r7.$started
            bd2<java.lang.Object> r1 = r7.$shared
            fp3 r1 = r1.f()
            ly0 r8 = r8.a(r1)
            ly0 r8 = kotlinx.coroutines.flow.c.k(r8)
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2 r1 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2
            ly0<java.lang.Object> r3 = r7.$upstream
            bd2<java.lang.Object> r4 = r7.$shared
            java.lang.Object r6 = r7.$initialValue
            r1.<init>(r3, r4, r6, r5)
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.flow.c.h(r8, r1, r7)
            if (r8 != r0) goto L8d
            return r0
        L8d:
            k34 r8 = defpackage.k34.f23233a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
