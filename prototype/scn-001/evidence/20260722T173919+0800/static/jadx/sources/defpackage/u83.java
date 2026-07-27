package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class u83 {
    public static <TInput, TResult, TException extends Throwable> TResult a(int i, TInput tinput, a41<TInput, TResult, TException> a41Var, w83<TInput, TResult> w83Var) throws Throwable {
        TResult tresultApply;
        if (i < 1) {
            return a41Var.apply(tinput);
        }
        do {
            tresultApply = a41Var.apply(tinput);
            tinput = w83Var.a(tinput, tresultApply);
            if (tinput == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return tresultApply;
    }
}
