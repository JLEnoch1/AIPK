package defpackage;

import com.bouncycastle.math.a;

/* JADX INFO: loaded from: classes6.dex */
public interface mq4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lb5 f24303a;

    static {
        lb5 lb5Var = new lb5("1.2.804.2.1.1.1");
        if (!lb5.p("1.3.1.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1.3.1.1", " not a valid OID branch"));
        }
        f24303a = new lb5(lb5Var, "1.3.1.1.1.1");
    }
}
