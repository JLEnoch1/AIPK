package defpackage;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
final class fb2 extends s02 implements lh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f20750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20751b;

    public fb2(Throwable th, String str) {
        this.f20750a = th;
        this.f20751b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Void S() {
        /*
            r4 = this;
            java.lang.Throwable r0 = r4.f20750a
            if (r0 == 0) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Module with the Main dispatcher had failed to initialize"
            r0.append(r1)
            java.lang.String r1 = r4.f20751b
            if (r1 == 0) goto L25
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ". "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            if (r1 != 0) goto L27
        L25:
            java.lang.String r1 = ""
        L27:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.Throwable r2 = r4.f20750a
            r1.<init>(r0, r2)
            throw r1
        L36:
            defpackage.v02.d()
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb2.S():java.lang.Void");
    }

    @Override // defpackage.s02
    public s02 J() {
        return this;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public Void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        S();
        throw new KotlinNothingValueException();
    }

    @Override // defpackage.lh0
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Void h(long j, lu<? super k34> luVar) {
        S();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        S();
        throw new KotlinNothingValueException();
    }

    @Override // defpackage.s02, kotlinx.coroutines.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int i) {
        S();
        throw new KotlinNothingValueException();
    }

    @Override // defpackage.lh0
    public zj0 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        S();
        throw new KotlinNothingValueException();
    }

    @Override // defpackage.s02, kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.f20750a != null) {
            str = ", cause=" + this.f20750a;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }
}
