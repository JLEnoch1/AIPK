package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class jq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final sr3 f23144a = new sr3("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sr3 f23145b = new sr3("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final sr3 f23146c = new sr3("COMPLETING_RETRY");
    private static final sr3 d = new sr3("TOO_LATE_TO_CANCEL");
    private static final sr3 e = new sr3("SEALED");
    private static final yn0 f = new yn0(false);
    private static final yn0 g = new yn0(true);

    public static final Object g(Object obj) {
        return obj instanceof qk1 ? new rk1((qk1) obj) : obj;
    }

    public static final Object h(Object obj) {
        qk1 qk1Var;
        rk1 rk1Var = obj instanceof rk1 ? (rk1) obj : null;
        return (rk1Var == null || (qk1Var = rk1Var.f25939a) == null) ? obj : qk1Var;
    }
}
