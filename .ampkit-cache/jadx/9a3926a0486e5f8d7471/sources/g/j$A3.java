package g;

import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$A3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final boolean f10159a = ((Boolean) AccessController.doPrivileged(new PrivilegedAction() { // from class: g.j$z3
        @Override // java.security.PrivilegedAction
        public final Object run() {
            return Boolean.valueOf(Boolean.getBoolean("org.openjdk.java.util.stream.tripwire"));
        }
    })).booleanValue();

    static void a(Class cls, String str) {
        throw new UnsupportedOperationException(cls + " tripwire tripped but logging not supported: " + str);
    }
}
