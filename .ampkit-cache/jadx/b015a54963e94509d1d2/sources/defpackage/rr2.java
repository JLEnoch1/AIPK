package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class rr2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final gp5 f26002a = new zo5();

    public interface a<R extends f83, T> {
        @Nullable
        T a(@NonNull R r);
    }

    @NonNull
    public static <R extends f83, T extends a83<R>> Task1<T> a(@NonNull qr2<R> qr2Var, @NonNull T t) {
        return b(qr2Var, new dp5(t));
    }

    @NonNull
    public static <R extends f83, T> Task1<T> b(@NonNull qr2<R> qr2Var, @NonNull a<R, T> aVar) {
        gp5 gp5Var = f26002a;
        ns3 ns3Var = new ns3();
        qr2Var.a(new cp5(qr2Var, ns3Var, aVar, gp5Var));
        return ns3Var.a();
    }
}
