package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__CollectionKt {

    static final class a<T> implements my0 {

        /* JADX INFO: Incorrect field signature: TC; */
        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Collection f23562a;

        /* JADX WARN: Incorrect types in method signature: (TC;)V */
        a(Collection collection) {
            this.f23562a = collection;
        }

        @Override // defpackage.my0
        public final Object emit(T t, o40<? super k34> o40Var) {
            this.f23562a.add(t);
            return k34.f23233a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T, C extends Collection<? super T>> Object a(ly0<? extends T> ly0Var, C c2, o40<? super C> o40Var) {
        FlowKt__CollectionKt$toCollection$1 flowKt__CollectionKt$toCollection$1;
        if (o40Var instanceof FlowKt__CollectionKt$toCollection$1) {
            flowKt__CollectionKt$toCollection$1 = (FlowKt__CollectionKt$toCollection$1) o40Var;
            int i = flowKt__CollectionKt$toCollection$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__CollectionKt$toCollection$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__CollectionKt$toCollection$1 = new FlowKt__CollectionKt$toCollection$1(o40Var);
            }
        }
        Object obj = flowKt__CollectionKt$toCollection$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__CollectionKt$toCollection$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Collection collection = (Collection) flowKt__CollectionKt$toCollection$1.L$0;
            p83.b(obj);
            return collection;
        }
        p83.b(obj);
        my0<? super Object> aVar = new a<>(c2);
        flowKt__CollectionKt$toCollection$1.L$0 = c2;
        flowKt__CollectionKt$toCollection$1.label = 1;
        return ly0Var.collect(aVar, flowKt__CollectionKt$toCollection$1) == objD ? objD : c2;
    }
}
