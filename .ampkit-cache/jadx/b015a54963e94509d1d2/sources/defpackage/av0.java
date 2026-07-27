package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.p;

/* JADX INFO: loaded from: classes5.dex */
public final class av0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av0 f1922a = new av0();

    private av0() {
    }

    private final <S> S a(String str, ClassLoader classLoader, Class<S> cls) throws ClassNotFoundException {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    private final <S> List<S> b(Class<S> cls, ClassLoader classLoader) {
        try {
            return d(cls, classLoader);
        } catch (Throwable unused) {
            return CollectionsKt___CollectionsKt.i0(ServiceLoader.load(cls, classLoader));
        }
    }

    private final List<String> e(URL url) throws IOException {
        BufferedReader bufferedReader;
        String string = url.toString();
        if (!p.z(string, "jar", false, 2, null)) {
            bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
            try {
                List<String> listF = f1922a.f(bufferedReader);
                wx.a(bufferedReader, null);
                return listF;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        }
        String strY0 = StringsKt__StringsKt.y0(StringsKt__StringsKt.t0(string, "jar:file:", null, 2, null), '!', null, 2, null);
        String strT0 = StringsKt__StringsKt.t0(string, "!/", null, 2, null);
        JarFile jarFile = new JarFile(strY0, false);
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(strT0)), "UTF-8"));
            try {
                List<String> listF2 = f1922a.f(bufferedReader);
                wx.a(bufferedReader, null);
                jarFile.close();
                return listF2;
            } finally {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    jarFile.close();
                    throw th3;
                } catch (Throwable th4) {
                    qq0.a(th2, th4);
                    throw th2;
                }
            }
        }
    }

    private final List<String> f(BufferedReader bufferedReader) throws IOException {
        boolean z;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return CollectionsKt___CollectionsKt.i0(linkedHashSet);
            }
            String string = StringsKt__StringsKt.C0(StringsKt__StringsKt.z0(line, "#", null, 2, null)).toString();
            int i = 0;
            while (true) {
                if (i >= string.length()) {
                    z = true;
                    break;
                }
                char cCharAt = string.charAt(i);
                if (!(cCharAt == '.' || Character.isJavaIdentifierPart(cCharAt))) {
                    z = false;
                    break;
                }
                i++;
            }
            if (!z) {
                throw new IllegalArgumentException(("Illegal service provider class name: " + string).toString());
            }
            if (string.length() > 0) {
                linkedHashSet.add(string);
            }
        }
    }

    public final List<t02> c() {
        t02 t02Var;
        if (!bv0.a()) {
            return b(t02.class, t02.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            t02 t02Var2 = null;
            try {
                t02Var = (t02) t02.class.cast(Class.forName("b8", true, t02.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused) {
                t02Var = null;
            }
            if (t02Var != null) {
                arrayList.add(t02Var);
            }
            try {
                t02Var2 = (t02) t02.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, t02.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused2) {
            }
            if (t02Var2 == null) {
                return arrayList;
            }
            arrayList.add(t02Var2);
            return arrayList;
        } catch (Throwable unused3) {
            return b(t02.class, t02.class.getClassLoader());
        }
    }

    public final <S> List<S> d(Class<S> cls, ClassLoader classLoader) {
        ArrayList list = Collections.list(classLoader.getResources("META-INF/services/" + cls.getName()));
        pn1.e(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t.w(arrayList, f1922a.e((URL) it.next()));
        }
        Set setM0 = CollectionsKt___CollectionsKt.m0(arrayList);
        if (!(!setM0.isEmpty())) {
            throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(setM0, 10));
        Iterator it2 = setM0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(f1922a.a((String) it2.next(), classLoader, cls));
        }
        return arrayList2;
    }
}
