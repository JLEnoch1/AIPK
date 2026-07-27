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
    */
    private final Void S() {
        String str;
        if (this.f20750a == null) {
            v02.d();
            throw new KotlinNothingValueException();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.f20751b;
        if (str2 != null) {
            str = ". " + str2;
            if (str == null) {
                str = "";
            }
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString(), this.f20750a);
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
