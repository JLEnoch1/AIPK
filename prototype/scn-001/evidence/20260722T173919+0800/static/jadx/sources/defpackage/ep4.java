package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface ep4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final me5 f20543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me5 f20544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me5 f20545c;
    public static final me5 d;
    public static final me5 e;

    static {
        me5 me5Var = new me5("1.3.6.1.4.1.22554");
        me5 me5Var2 = new me5(me5Var, "1");
        me5 me5Var3 = new me5(me5Var2, "1");
        me5 me5Var4 = new me5(me5Var2, "2.1");
        new me5(me5Var2, "2.2");
        new me5(me5Var2, "2.3");
        new me5(me5Var2, "2.4");
        new me5(me5Var3, "1");
        me5 me5Var5 = new me5(me5Var3, "2");
        new me5(me5Var4, "1");
        me5 me5Var6 = new me5(me5Var4, "2");
        new me5(me5Var5, "1.2");
        new me5(me5Var5, "1.22");
        new me5(me5Var5, "1.42");
        new me5(me5Var6, "1.2");
        new me5(me5Var6, "1.22");
        new me5(me5Var6, "1.42");
        me5 me5Var7 = new me5(new me5(me5Var, "2"), "1");
        f20543a = me5Var7;
        f20544b = new me5(me5Var7, "1");
        f20545c = new me5(me5Var7, "2");
        d = new me5(me5Var7, "3");
        e = new me5(new me5(me5Var, "3"), "1");
    }
}
