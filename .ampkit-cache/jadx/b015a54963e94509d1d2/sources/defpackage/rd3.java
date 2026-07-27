package defpackage;

import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes5.dex */
public class rd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final rz1 f25877a = rz1.j("freemarker.security");

    static class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25878a;

        a(String str) {
            this.f25878a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.f25878a);
        }
    }

    static class b implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25880b;

        b(String str, String str2) {
            this.f25879a = str;
            this.f25880b = str2;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.f25879a, this.f25880b);
        }
    }

    static class c implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f25882b;

        c(String str, int i) {
            this.f25881a = str;
            this.f25882b = i;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return Integer.getInteger(this.f25881a, this.f25882b);
        }
    }

    public static Integer a(String str, int i) {
        try {
            return (Integer) AccessController.doPrivileged(new c(str, i));
        } catch (AccessControlException unused) {
            f25877a.y("Insufficient permissions to read system property " + iq3.G(str) + ", using default value " + i);
            return Integer.valueOf(i);
        }
    }

    public static String b(String str) {
        return (String) AccessController.doPrivileged(new a(str));
    }

    public static String c(String str, String str2) {
        try {
            return (String) AccessController.doPrivileged(new b(str, str2));
        } catch (AccessControlException unused) {
            f25877a.y("Insufficient permissions to read system property " + iq3.I(str) + ", using default value " + iq3.I(str2));
            return str2;
        }
    }
}
