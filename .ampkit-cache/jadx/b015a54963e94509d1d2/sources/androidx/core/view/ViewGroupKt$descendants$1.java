package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import defpackage.j90;
import defpackage.k34;
import defpackage.nh3;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@j90(c = "androidx.core.view.ViewGroupKt$descendants$1", f = "ViewGroup.kt", l = {119, 121}, m = "invokeSuspend")
final class ViewGroupKt$descendants$1 extends RestrictedSuspendLambda implements s31<oh3<? super View>, o40<? super k34>, Object> {
    final /* synthetic */ ViewGroup $this_descendants;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewGroupKt$descendants$1(ViewGroup viewGroup, o40<? super ViewGroupKt$descendants$1> o40Var) {
        super(2, o40Var);
        this.$this_descendants = viewGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ViewGroupKt$descendants$1 viewGroupKt$descendants$1 = new ViewGroupKt$descendants$1(this.$this_descendants, o40Var);
        viewGroupKt$descendants$1.L$0 = obj;
        return viewGroupKt$descendants$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<? super View> oh3Var, o40<? super k34> o40Var) {
        return ((ViewGroupKt$descendants$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008f -> B:22:0x0091). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0098 -> B:24:0x009c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        oh3 oh3Var;
        ViewGroup viewGroup;
        int childCount;
        int i;
        ViewGroupKt$descendants$1 viewGroupKt$descendants$1;
        ViewGroupKt$descendants$1 viewGroupKt$descendants$12;
        oh3 oh3Var2;
        ViewGroup viewGroup2;
        View view;
        int i2;
        int i3;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i4 = this.label;
        if (i4 == 0) {
            p83.b(obj);
            oh3Var = (oh3) this.L$0;
            viewGroup = this.$this_descendants;
            childCount = viewGroup.getChildCount();
            i = 0;
            viewGroupKt$descendants$1 = this;
            if (i >= childCount) {
            }
        } else if (i4 == 1) {
            i3 = this.I$1;
            i2 = this.I$0;
            view = (View) this.L$2;
            viewGroup2 = (ViewGroup) this.L$1;
            oh3Var2 = (oh3) this.L$0;
            p83.b(obj);
            viewGroupKt$descendants$12 = this;
            if (view instanceof ViewGroup) {
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.I$1;
            i2 = this.I$0;
            ViewGroup viewGroup3 = (ViewGroup) this.L$1;
            oh3 oh3Var3 = (oh3) this.L$0;
            p83.b(obj);
            viewGroupKt$descendants$12 = this;
            oh3 oh3Var4 = oh3Var3;
            viewGroupKt$descendants$1 = viewGroupKt$descendants$12;
            oh3Var = oh3Var4;
            ViewGroup viewGroup4 = viewGroup3;
            int i5 = i3;
            viewGroup = viewGroup4;
            int i6 = i5;
            i = i2 + 1;
            childCount = i6;
            if (i >= childCount) {
                View childAt = viewGroup.getChildAt(i);
                pn1.e(childAt, "getChildAt(index)");
                viewGroupKt$descendants$1.L$0 = oh3Var;
                viewGroupKt$descendants$1.L$1 = viewGroup;
                viewGroupKt$descendants$1.L$2 = childAt;
                viewGroupKt$descendants$1.I$0 = i;
                viewGroupKt$descendants$1.I$1 = childCount;
                viewGroupKt$descendants$1.label = 1;
                if (oh3Var.a(childAt, viewGroupKt$descendants$1) == objD) {
                    return objD;
                }
                oh3Var2 = oh3Var;
                viewGroupKt$descendants$12 = viewGroupKt$descendants$1;
                viewGroup2 = viewGroup;
                i3 = childCount;
                i2 = i;
                view = childAt;
                if (view instanceof ViewGroup) {
                    i5 = i3;
                    viewGroup = viewGroup2;
                    viewGroupKt$descendants$1 = viewGroupKt$descendants$12;
                    oh3Var = oh3Var2;
                    int i62 = i5;
                    i = i2 + 1;
                    childCount = i62;
                    if (i >= childCount) {
                    }
                } else {
                    nh3<View> descendants = ViewGroupKt.getDescendants((ViewGroup) view);
                    viewGroupKt$descendants$12.L$0 = oh3Var2;
                    viewGroupKt$descendants$12.L$1 = viewGroup2;
                    viewGroupKt$descendants$12.L$2 = null;
                    viewGroupKt$descendants$12.I$0 = i2;
                    viewGroupKt$descendants$12.I$1 = i3;
                    viewGroupKt$descendants$12.label = 2;
                    if (oh3Var2.b(descendants, viewGroupKt$descendants$12) == objD) {
                        return objD;
                    }
                    viewGroup3 = viewGroup2;
                    oh3Var3 = oh3Var2;
                    oh3 oh3Var42 = oh3Var3;
                    viewGroupKt$descendants$1 = viewGroupKt$descendants$12;
                    oh3Var = oh3Var42;
                    ViewGroup viewGroup42 = viewGroup3;
                    int i52 = i3;
                    viewGroup = viewGroup42;
                    int i622 = i52;
                    i = i2 + 1;
                    childCount = i622;
                    if (i >= childCount) {
                        return k34.f23233a;
                    }
                }
            }
        }
    }
}
