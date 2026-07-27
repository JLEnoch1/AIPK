package k4;

import io.jsonwebtoken.JwtParser;
import kotlin.jvm.internal.l;
import kotlin.text.x;
import okhttp3.dnsoverhttps.DnsOverHttps;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11488a;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8 A[Catch: ClassCastException -> 0x00bd, ClassNotFoundException -> 0x00f3, TRY_ENTER, TryCatch #4 {ClassCastException -> 0x00bd, blocks: (B:35:0x00b8, B:38:0x00bf, B:39:0x00c4), top: B:64:0x00b6, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf A[Catch: ClassCastException -> 0x00bd, ClassNotFoundException -> 0x00f3, TryCatch #4 {ClassCastException -> 0x00bd, blocks: (B:35:0x00b8, B:38:0x00bf, B:39:0x00c4), top: B:64:0x00b6, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        a aVar;
        Object objNewInstance;
        int iA = a();
        if (iA >= 65544 || iA < 65536) {
            try {
                Object objNewInstance2 = m4.a.class.newInstance();
                l.c(objNewInstance2, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    try {
                        if (objNewInstance2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                        }
                        aVar = (a) objNewInstance2;
                    } catch (ClassCastException e6) {
                        ClassLoader classLoader = objNewInstance2.getClass().getClassLoader();
                        ClassLoader classLoader2 = a.class.getClassLoader();
                        if (l.a(classLoader, classLoader2)) {
                            throw e6;
                        }
                        throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, e6);
                    }
                } catch (ClassNotFoundException unused) {
                    if (iA < 65543) {
                        try {
                            try {
                                objNewInstance = l4.a.class.newInstance();
                                l.c(objNewInstance, "forName(\"kotlin.internal…entations\").newInstance()");
                                try {
                                    if (objNewInstance != null) {
                                    }
                                } catch (ClassCastException e7) {
                                    ClassLoader classLoader3 = objNewInstance.getClass().getClassLoader();
                                    ClassLoader classLoader4 = a.class.getClassLoader();
                                    if (l.a(classLoader3, classLoader4)) {
                                        throw e7;
                                    }
                                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader3 + ", base type classloader: " + classLoader4, e7);
                                }
                            } catch (ClassNotFoundException unused2) {
                                Object objNewInstance3 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                                l.c(objNewInstance3, "forName(\"kotlin.internal…entations\").newInstance()");
                                try {
                                    if (objNewInstance3 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                                    }
                                    aVar = (a) objNewInstance3;
                                } catch (ClassCastException e8) {
                                    ClassLoader classLoader5 = objNewInstance3.getClass().getClassLoader();
                                    ClassLoader classLoader6 = a.class.getClassLoader();
                                    if (l.a(classLoader5, classLoader6)) {
                                        throw e8;
                                    }
                                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader5 + ", base type classloader: " + classLoader6, e8);
                                }
                            }
                        } catch (ClassNotFoundException unused3) {
                            aVar = new a();
                        }
                    }
                }
            } catch (ClassNotFoundException unused4) {
                Object objNewInstance4 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
                l.c(objNewInstance4, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    if (objNewInstance4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                    }
                    aVar = (a) objNewInstance4;
                } catch (ClassCastException e9) {
                    ClassLoader classLoader7 = objNewInstance4.getClass().getClassLoader();
                    ClassLoader classLoader8 = a.class.getClassLoader();
                    if (l.a(classLoader7, classLoader8)) {
                        throw e9;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader7 + ", base type classloader: " + classLoader8, e9);
                }
            }
        } else if (iA < 65543 || iA < 65536) {
            objNewInstance = l4.a.class.newInstance();
            l.c(objNewInstance, "forName(\"kotlin.internal…entations\").newInstance()");
            if (objNewInstance != null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
            }
            aVar = (a) objNewInstance;
        } else {
            aVar = new a();
        }
        f11488a = aVar;
    }

    private static final int a() {
        String property = System.getProperty("java.specification.version");
        if (property == null) {
            return 65542;
        }
        int iN = x.N(property, JwtParser.SEPARATOR_CHAR, 0, false, 6, null);
        if (iN < 0) {
            try {
                return Integer.parseInt(property) * DnsOverHttps.MAX_RESPONSE_SIZE;
            } catch (NumberFormatException unused) {
                return 65542;
            }
        }
        int i6 = iN + 1;
        int iN2 = x.N(property, JwtParser.SEPARATOR_CHAR, i6, false, 4, null);
        if (iN2 < 0) {
            iN2 = property.length();
        }
        String strSubstring = property.substring(0, iN);
        l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String strSubstring2 = property.substring(i6, iN2);
        l.c(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        try {
            return (Integer.parseInt(strSubstring) * DnsOverHttps.MAX_RESPONSE_SIZE) + Integer.parseInt(strSubstring2);
        } catch (NumberFormatException unused2) {
            return 65542;
        }
    }
}
