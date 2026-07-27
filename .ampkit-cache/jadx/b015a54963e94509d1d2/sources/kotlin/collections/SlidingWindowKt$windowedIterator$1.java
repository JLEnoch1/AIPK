package kotlin.collections;

import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.s31;
import defpackage.z33;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", l = {34, 40, 49, 55, 58}, m = "invokeSuspend")
final class SlidingWindowKt$windowedIterator$1 extends RestrictedSuspendLambda implements s31<oh3<? super List<Object>>, o40<? super k34>, Object> {
    final /* synthetic */ Iterator<Object> $iterator;
    final /* synthetic */ boolean $partialWindows;
    final /* synthetic */ boolean $reuseBuffer;
    final /* synthetic */ int $size;
    final /* synthetic */ int $step;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SlidingWindowKt$windowedIterator$1(int i, int i2, Iterator<Object> it, boolean z, boolean z2, o40<? super SlidingWindowKt$windowedIterator$1> o40Var) {
        super(2, o40Var);
        this.$size = i;
        this.$step = i2;
        this.$iterator = it;
        this.$reuseBuffer = z;
        this.$partialWindows = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$1 = new SlidingWindowKt$windowedIterator$1(this.$size, this.$step, this.$iterator, this.$reuseBuffer, this.$partialWindows, o40Var);
        slidingWindowKt$windowedIterator$1.L$0 = obj;
        return slidingWindowKt$windowedIterator$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<? super List<Object>> oh3Var, o40<? super k34> o40Var) {
        return ((SlidingWindowKt$windowedIterator$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0154  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a6 -> B:16:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x011d -> B:59:0x0120). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x014b -> B:72:0x014e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        e0 e0Var;
        Iterator<Object> it;
        oh3 oh3Var;
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$1;
        oh3 oh3Var2;
        ArrayList arrayList;
        int i;
        Iterator<Object> it2;
        int i2;
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$12;
        e0 e0Var2;
        oh3 oh3Var3;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i3 = this.label;
        if (i3 == 0) {
            p83.b(obj);
            oh3 oh3Var4 = (oh3) this.L$0;
            int iD = z33.d(this.$size, 1024);
            int i4 = this.$step - this.$size;
            if (i4 < 0) {
                e0Var = new e0(iD);
                it = this.$iterator;
                oh3Var = oh3Var4;
                slidingWindowKt$windowedIterator$1 = this;
                while (it.hasNext()) {
                }
                if (slidingWindowKt$windowedIterator$1.$partialWindows) {
                }
                return k34.f23233a;
            }
            oh3Var2 = oh3Var4;
            arrayList = new ArrayList(iD);
            i = 0;
            it2 = this.$iterator;
            i2 = i4;
            slidingWindowKt$windowedIterator$12 = this;
            while (it2.hasNext()) {
            }
            if (!arrayList.isEmpty()) {
                slidingWindowKt$windowedIterator$12.L$0 = null;
                slidingWindowKt$windowedIterator$12.L$1 = null;
                slidingWindowKt$windowedIterator$12.L$2 = null;
                slidingWindowKt$windowedIterator$12.label = 2;
                if (oh3Var2.a(arrayList, slidingWindowKt$windowedIterator$12) == objD) {
                }
            }
            return k34.f23233a;
        }
        if (i3 == 1) {
            i2 = this.I$0;
            it2 = (Iterator) this.L$2;
            arrayList = (ArrayList) this.L$1;
            oh3Var2 = (oh3) this.L$0;
            p83.b(obj);
            slidingWindowKt$windowedIterator$12 = this;
            i = i2;
            if (slidingWindowKt$windowedIterator$12.$reuseBuffer) {
                arrayList = new ArrayList(slidingWindowKt$windowedIterator$12.$size);
            } else {
                arrayList.clear();
            }
            i2 = i;
            while (it2.hasNext()) {
                Object next = it2.next();
                if (i > 0) {
                    i--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == slidingWindowKt$windowedIterator$12.$size) {
                        slidingWindowKt$windowedIterator$12.L$0 = oh3Var2;
                        slidingWindowKt$windowedIterator$12.L$1 = arrayList;
                        slidingWindowKt$windowedIterator$12.L$2 = it2;
                        slidingWindowKt$windowedIterator$12.I$0 = i2;
                        slidingWindowKt$windowedIterator$12.label = 1;
                        if (oh3Var2.a(arrayList, slidingWindowKt$windowedIterator$12) == objD) {
                            return objD;
                        }
                        i = i2;
                        if (slidingWindowKt$windowedIterator$12.$reuseBuffer) {
                        }
                        i2 = i;
                        while (it2.hasNext()) {
                        }
                    }
                }
            }
            if ((!arrayList.isEmpty()) && (slidingWindowKt$windowedIterator$12.$partialWindows || arrayList.size() == slidingWindowKt$windowedIterator$12.$size)) {
                slidingWindowKt$windowedIterator$12.L$0 = null;
                slidingWindowKt$windowedIterator$12.L$1 = null;
                slidingWindowKt$windowedIterator$12.L$2 = null;
                slidingWindowKt$windowedIterator$12.label = 2;
                if (oh3Var2.a(arrayList, slidingWindowKt$windowedIterator$12) == objD) {
                    return objD;
                }
            }
            return k34.f23233a;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                it = (Iterator) this.L$2;
                e0Var = (e0) this.L$1;
                oh3Var = (oh3) this.L$0;
                p83.b(obj);
                slidingWindowKt$windowedIterator$1 = this;
                e0Var.k(slidingWindowKt$windowedIterator$1.$step);
                while (it.hasNext()) {
                    e0Var.f(it.next());
                    if (e0Var.j()) {
                        int size = e0Var.size();
                        int i5 = slidingWindowKt$windowedIterator$1.$size;
                        if (size >= i5) {
                            RandomAccess arrayList2 = slidingWindowKt$windowedIterator$1.$reuseBuffer ? e0Var : new ArrayList(e0Var);
                            slidingWindowKt$windowedIterator$1.L$0 = oh3Var;
                            slidingWindowKt$windowedIterator$1.L$1 = e0Var;
                            slidingWindowKt$windowedIterator$1.L$2 = it;
                            slidingWindowKt$windowedIterator$1.label = 3;
                            if (oh3Var.a(arrayList2, slidingWindowKt$windowedIterator$1) == objD) {
                                return objD;
                            }
                            e0Var.k(slidingWindowKt$windowedIterator$1.$step);
                            while (it.hasNext()) {
                            }
                        } else {
                            e0Var = e0Var.i(i5);
                        }
                    }
                }
                if (slidingWindowKt$windowedIterator$1.$partialWindows) {
                    e0Var2 = e0Var;
                    oh3Var3 = oh3Var;
                    if (e0Var2.size() <= slidingWindowKt$windowedIterator$1.$step) {
                    }
                }
                return k34.f23233a;
            }
            if (i3 == 4) {
                e0Var2 = (e0) this.L$1;
                oh3Var3 = (oh3) this.L$0;
                p83.b(obj);
                slidingWindowKt$windowedIterator$1 = this;
                e0Var2.k(slidingWindowKt$windowedIterator$1.$step);
                if (e0Var2.size() <= slidingWindowKt$windowedIterator$1.$step) {
                    RandomAccess arrayList3 = slidingWindowKt$windowedIterator$1.$reuseBuffer ? e0Var2 : new ArrayList(e0Var2);
                    slidingWindowKt$windowedIterator$1.L$0 = oh3Var3;
                    slidingWindowKt$windowedIterator$1.L$1 = e0Var2;
                    slidingWindowKt$windowedIterator$1.L$2 = null;
                    slidingWindowKt$windowedIterator$1.label = 4;
                    if (oh3Var3.a(arrayList3, slidingWindowKt$windowedIterator$1) == objD) {
                        return objD;
                    }
                    e0Var2.k(slidingWindowKt$windowedIterator$1.$step);
                    if (e0Var2.size() <= slidingWindowKt$windowedIterator$1.$step) {
                        if (!e0Var2.isEmpty()) {
                            slidingWindowKt$windowedIterator$1.L$0 = null;
                            slidingWindowKt$windowedIterator$1.L$1 = null;
                            slidingWindowKt$windowedIterator$1.L$2 = null;
                            slidingWindowKt$windowedIterator$1.label = 5;
                            if (oh3Var3.a(e0Var2, slidingWindowKt$windowedIterator$1) == objD) {
                                return objD;
                            }
                        }
                        return k34.f23233a;
                    }
                }
            } else if (i3 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        p83.b(obj);
        return k34.f23233a;
    }
}
