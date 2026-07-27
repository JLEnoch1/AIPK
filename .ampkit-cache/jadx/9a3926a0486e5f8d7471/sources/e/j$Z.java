package e;

import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final boolean f9485a = ((Boolean) AccessController.doPrivileged(new PrivilegedAction() { // from class: e.j$Y
        @Override // java.security.PrivilegedAction
        public final Object run() {
            return Boolean.valueOf(Boolean.getBoolean("org.openjdk.java.util.stream.tripwire"));
        }
    })).booleanValue();

    static void a(Class cls, String str) {
        throw new UnsupportedOperationException(cls + " tripwire tripped but logging not supported: " + str);
    }
}
