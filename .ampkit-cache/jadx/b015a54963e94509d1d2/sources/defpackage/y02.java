package defpackage;

import io.sentry.SentryLevel;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
@ApiStatus.Experimental
public final class y02 extends yb2 {
    private final Pattern d;
    private final Pattern e;
    private final ClassLoader f;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f28254b;

        public a(String str, String str2) {
            this.f28253a = str;
            this.f28254b = str2;
        }
    }

    public y02(mf1 mf1Var) {
        this(y02.class.getClassLoader(), mf1Var);
    }

    private a d(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = this.e.matcher(str);
        if (matcher.matches() && matcher.groupCount() == 2) {
            return new a(matcher.group(1), matcher.group(2));
        }
        return null;
    }

    private List<a> e() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f.getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                a aVarD = d(f(resources.nextElement()));
                if (aVarD != null) {
                    arrayList.add(aVarD);
                }
            }
        } catch (Throwable th) {
            this.f28371a.b(SentryLevel.ERROR, "Unable to detect modules via manifest files.", th);
        }
        return arrayList;
    }

    private String f(URL url) {
        Matcher matcher = this.d.matcher(url.toString());
        if (matcher.matches() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        return null;
    }

    @Override // defpackage.yb2
    protected Map<String, String> b() {
        HashMap map = new HashMap();
        for (a aVar : e()) {
            map.put(aVar.f28253a, aVar.f28254b);
        }
        return map;
    }

    y02(ClassLoader classLoader, mf1 mf1Var) {
        super(mf1Var);
        this.d = Pattern.compile(".*/(.+)!/META-INF/MANIFEST.MF");
        this.e = Pattern.compile("(.*?)-(\\d+\\.\\d+.*).jar");
        this.f = dx.a(classLoader);
    }
}
