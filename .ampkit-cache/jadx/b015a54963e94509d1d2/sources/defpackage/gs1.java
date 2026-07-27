package defpackage;

import org.python.core.PySystemState;

/* JADX INFO: loaded from: classes5.dex */
class gs1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final fs1 f21637a;

    static {
        try {
            int iF0 = iq3.f0(PySystemState.class.getField("version").get(null).toString());
            ClassLoader classLoader = fs1.class.getClassLoader();
            try {
                if (iF0 >= 2005000) {
                    f21637a = (fs1) classLoader.loadClass("freemarker.ext.jython._Jython25VersionAdapter").newInstance();
                } else if (iF0 >= 2002000) {
                    f21637a = (fs1) classLoader.loadClass("freemarker.ext.jython._Jython22VersionAdapter").newInstance();
                } else {
                    f21637a = (fs1) classLoader.loadClass("freemarker.ext.jython._Jython20And21VersionAdapter").newInstance();
                }
            } catch (ClassNotFoundException e) {
                throw a(e);
            } catch (IllegalAccessException e2) {
                throw a(e2);
            } catch (InstantiationException e3) {
                throw a(e3);
            }
        } catch (Exception e4) {
            throw new RuntimeException("Failed to get Jython version: " + e4);
        }
    }

    private static RuntimeException a(Exception exc) {
        return new RuntimeException("Unexpected exception when creating JythonVersionAdapter", exc);
    }
}
