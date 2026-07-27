package freemarker.core;

import androidx.core.app.NotificationCompat;
import com.litepal_n.parser.LitePalParser;
import defpackage.jt3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import java.io.Writer;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<String> f21089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f21090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<String> f21091c;

    static {
        TreeSet treeSet = new TreeSet();
        TreeSet treeSet2 = new TreeSet();
        TreeSet treeSet3 = new TreeSet();
        a(treeSet, treeSet2, treeSet3, "assign");
        a(treeSet, treeSet2, treeSet3, "attempt");
        b(treeSet, treeSet2, treeSet3, "autoesc", "autoEsc");
        a(treeSet, treeSet2, treeSet3, "break");
        a(treeSet, treeSet2, treeSet3, NotificationCompat.CATEGORY_CALL);
        a(treeSet, treeSet2, treeSet3, "case");
        a(treeSet, treeSet2, treeSet3, "comment");
        a(treeSet, treeSet2, treeSet3, "compress");
        a(treeSet, treeSet2, treeSet3, "continue");
        a(treeSet, treeSet2, treeSet3, "default");
        a(treeSet, treeSet2, treeSet3, "else");
        b(treeSet, treeSet2, treeSet3, "elseif", "elseIf");
        a(treeSet, treeSet2, treeSet3, "escape");
        a(treeSet, treeSet2, treeSet3, "fallback");
        a(treeSet, treeSet2, treeSet3, "flush");
        b(treeSet, treeSet2, treeSet3, "foreach", "forEach");
        a(treeSet, treeSet2, treeSet3, "ftl");
        a(treeSet, treeSet2, treeSet3, "function");
        a(treeSet, treeSet2, treeSet3, "global");
        a(treeSet, treeSet2, treeSet3, "if");
        a(treeSet, treeSet2, treeSet3, "import");
        a(treeSet, treeSet2, treeSet3, "include");
        a(treeSet, treeSet2, treeSet3, "items");
        a(treeSet, treeSet2, treeSet3, LitePalParser.NODE_LIST);
        a(treeSet, treeSet2, treeSet3, AgooConstants.MESSAGE_LOCAL);
        a(treeSet, treeSet2, treeSet3, "lt");
        a(treeSet, treeSet2, treeSet3, "macro");
        a(treeSet, treeSet2, treeSet3, "nested");
        b(treeSet, treeSet2, treeSet3, "noautoesc", "noAutoEsc");
        b(treeSet, treeSet2, treeSet3, "noescape", "noEscape");
        b(treeSet, treeSet2, treeSet3, "noparse", "noParse");
        a(treeSet, treeSet2, treeSet3, "nt");
        b(treeSet, treeSet2, treeSet3, "outputformat", "outputFormat");
        a(treeSet, treeSet2, treeSet3, "recover");
        a(treeSet, treeSet2, treeSet3, "recurse");
        a(treeSet, treeSet2, treeSet3, "return");
        a(treeSet, treeSet2, treeSet3, "rt");
        a(treeSet, treeSet2, treeSet3, "sep");
        a(treeSet, treeSet2, treeSet3, "setting");
        a(treeSet, treeSet2, treeSet3, "stop");
        a(treeSet, treeSet2, treeSet3, "switch");
        a(treeSet, treeSet2, treeSet3, "t");
        a(treeSet, treeSet2, treeSet3, "transform");
        a(treeSet, treeSet2, treeSet3, "visit");
        f21089a = Collections.unmodifiableSet(treeSet);
        f21090b = Collections.unmodifiableSet(treeSet2);
        f21091c = Collections.unmodifiableSet(treeSet3);
    }

    private static void a(Set<String> set, Set<String> set2, Set<String> set3, String str) {
        set.add(str);
        set2.add(str);
        set3.add(str);
    }

    private static void b(Set<String> set, Set<String> set2, Set<String> set3, String str, String str2) {
        set.add(str);
        set.add(str2);
        set2.add(str);
        set3.add(str2);
    }

    public static void c(String str, Class<?> cls, Collection<?> collection) {
        if (collection == null) {
            return;
        }
        for (Object obj : collection) {
            if (!cls.isInstance(obj)) {
                throw new IllegalArgumentException(str + " must be instances of " + ClassUtil.g(cls) + ", but one of them was a(n) " + ClassUtil.i(obj) + ".");
            }
        }
    }

    public static TemplateModelException d(String str, TemplateException templateException) {
        return templateException instanceof TemplateModelException ? (TemplateModelException) templateException : new _TemplateModelException(freemarker.template.n.b(templateException), templateException.getCause(), templateException.getEnvironment(), str);
    }

    public static w7[] e(Environment environment) {
        return environment.x2();
    }

    public static w7 f(w7 w7Var) {
        return w7Var.Z();
    }

    public static boolean g(jt3 jt3Var) {
        return (jt3Var instanceof e6) && ((e6) jt3Var).d();
    }

    public static void h(w7[] w7VarArr, boolean z, Writer writer) {
        Environment.D3(w7VarArr, z, writer);
    }

    public static final void i(a8 a8Var, String str) {
        a8Var.x0(str);
    }

    public static void j(FMParser fMParser, boolean z) {
        fMParser.D3(z);
    }
}
