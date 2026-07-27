package anet.channel.security;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ISecurityFactory f1639a;

    public static ISecurityFactory a() {
        if (f1639a == null) {
            f1639a = new d();
        }
        return f1639a;
    }
}
