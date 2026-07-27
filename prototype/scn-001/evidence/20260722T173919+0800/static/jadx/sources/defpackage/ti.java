package defpackage;

import java.net.Authenticator;

/* JADX INFO: loaded from: classes5.dex */
final class ti {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ti f26503a = new ti();

    private ti() {
    }

    public static ti a() {
        return f26503a;
    }

    public void b(Authenticator authenticator) {
        Authenticator.setDefault(authenticator);
    }
}
