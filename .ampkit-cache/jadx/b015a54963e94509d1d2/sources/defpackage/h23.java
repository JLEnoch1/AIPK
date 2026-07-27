package defpackage;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* JADX INFO: loaded from: classes5.dex */
final class h23 extends Authenticator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21727b;

    h23(String str, String str2) {
        this.f21726a = (String) tl2.c(str, "user is required");
        this.f21727b = (String) tl2.c(str2, "password is required");
    }

    @Override // java.net.Authenticator
    protected PasswordAuthentication getPasswordAuthentication() {
        if (getRequestorType() == Authenticator.RequestorType.PROXY) {
            return new PasswordAuthentication(this.f21726a, this.f21727b.toCharArray());
        }
        return null;
    }
}
