package defpackage;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.h1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class ow3 {
    private static final Pattern d = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");
    private static final Pattern e = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");
    private static final Pattern f = Pattern.compile(" *(?:native: )?#\\d+ \\S+ [0-9a-fA-F]+\\s+(.*?)\\s+\\((.*)\\+(\\d+)\\)(?: \\(.*\\))?");
    private static final Pattern g = Pattern.compile(" *(?:native: )?#\\d+ \\S+ [0-9a-fA-F]+\\s+(.*)\\s*\\(?(.*)\\)?(?: \\(.*\\))?");
    private static final Pattern h = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");
    private static final Pattern i = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");
    private static final Pattern j = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    private static final Pattern k = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    private static final Pattern l = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    private static final Pattern m = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    private static final Pattern n = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");
    private static final Pattern o = Pattern.compile(" *- waiting to lock an unknown object");
    private static final Pattern p = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f25061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gh3 f25063c;

    public ow3(SentryOptions sentryOptions, boolean z) {
        this.f25061a = sentryOptions;
        this.f25062b = z;
        this.f25063c = new gh3(sentryOptions);
    }

    private void a(hh3 hh3Var, h1 h1Var) {
        Map<String, h1> mapK = hh3Var.k();
        if (mapK == null) {
            mapK = new HashMap<>();
        }
        h1 h1Var2 = mapK.get(h1Var.f());
        if (h1Var2 != null) {
            h1Var2.k(Math.max(h1Var2.getType(), h1Var.getType()));
        } else {
            mapK.put(h1Var.f(), new h1(h1Var));
        }
        hh3Var.t(mapK);
    }

    private Integer b(Matcher matcher, int i2, Integer num) {
        String strGroup = matcher.group(i2);
        return (strGroup == null || strGroup.length() == 0) ? num : Integer.valueOf(Integer.parseInt(strGroup));
    }

    private Long c(Matcher matcher, int i2, Long l2) {
        String strGroup = matcher.group(i2);
        return (strGroup == null || strGroup.length() == 0) ? l2 : Long.valueOf(Long.parseLong(strGroup));
    }

    private Integer d(Matcher matcher, int i2, Integer num) {
        String strGroup = matcher.group(i2);
        if (strGroup == null || strGroup.length() == 0) {
            return num;
        }
        Integer numValueOf = Integer.valueOf(Integer.parseInt(strGroup));
        return numValueOf.intValue() >= 0 ? numValueOf : num;
    }

    private boolean e(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    private fh3 g(tu1 tu1Var, hh3 hh3Var) {
        Matcher matcher;
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = f.matcher("");
        Matcher matcher3 = g.matcher("");
        Matcher matcher4 = h.matcher("");
        Matcher matcher5 = i.matcher("");
        Matcher matcher6 = j.matcher("");
        Matcher matcher7 = l.matcher("");
        Matcher matcher8 = k.matcher("");
        Matcher matcher9 = n.matcher("");
        Matcher matcher10 = m.matcher("");
        Matcher matcher11 = o.matcher("");
        Matcher matcher12 = p.matcher("");
        eh3 eh3Var = null;
        while (true) {
            if (!tu1Var.a()) {
                break;
            }
            su1 su1VarB = tu1Var.b();
            Matcher matcher13 = matcher12;
            if (su1VarB == null) {
                this.f25061a.getLogger().c(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                break;
            }
            String str = su1VarB.f26315b;
            if (e(matcher2, str)) {
                eh3 eh3Var2 = new eh3();
                eh3Var2.z(matcher2.group(1));
                eh3Var2.t(matcher2.group(2));
                eh3Var2.v(b(matcher2, 3, null));
                arrayList.add(eh3Var2);
            } else if (e(matcher3, str)) {
                eh3 eh3Var3 = new eh3();
                eh3Var3.z(matcher3.group(1));
                eh3Var3.t(matcher3.group(2));
                arrayList.add(eh3Var3);
            } else {
                matcher = matcher2;
                if (e(matcher4, str)) {
                    eh3Var = new eh3();
                    String str2 = String.format("%s.%s", matcher4.group(1), matcher4.group(2));
                    eh3Var.x(str2);
                    eh3Var.t(matcher4.group(3));
                    eh3Var.s(matcher4.group(4));
                    eh3Var.v(d(matcher4, 5, null));
                    eh3Var.u(this.f25063c.b(str2));
                    arrayList.add(eh3Var);
                } else if (e(matcher5, str)) {
                    eh3Var = new eh3();
                    String str3 = String.format("%s.%s", matcher5.group(1), matcher5.group(2));
                    eh3Var.x(str3);
                    eh3Var.t(matcher5.group(3));
                    eh3Var.u(this.f25063c.b(str3));
                    arrayList.add(eh3Var);
                } else if (e(matcher6, str)) {
                    if (eh3Var != null) {
                        h1 h1Var = new h1();
                        h1Var.k(1);
                        h1Var.g(matcher6.group(1));
                        h1Var.i(matcher6.group(2));
                        h1Var.h(matcher6.group(3));
                        eh3Var.w(h1Var);
                        a(hh3Var, h1Var);
                    }
                } else if (e(matcher7, str)) {
                    if (eh3Var != null) {
                        h1 h1Var2 = new h1();
                        h1Var2.k(2);
                        h1Var2.g(matcher7.group(1));
                        h1Var2.i(matcher7.group(2));
                        h1Var2.h(matcher7.group(3));
                        eh3Var.w(h1Var2);
                        a(hh3Var, h1Var2);
                    }
                } else if (!e(matcher8, str)) {
                    if (!e(matcher9, str)) {
                        if (!e(matcher10, str)) {
                            if (!e(matcher11, str)) {
                                if (str.length() == 0) {
                                    break;
                                }
                                matcher12 = matcher13;
                                if (e(matcher12, str)) {
                                    break;
                                }
                                matcher2 = matcher;
                            } else if (eh3Var != null) {
                                h1 h1Var3 = new h1();
                                h1Var3.k(8);
                                eh3Var.w(h1Var3);
                                a(hh3Var, h1Var3);
                            }
                        } else if (eh3Var != null) {
                            h1 h1Var4 = new h1();
                            h1Var4.k(8);
                            h1Var4.g(matcher10.group(1));
                            h1Var4.i(matcher10.group(2));
                            h1Var4.h(matcher10.group(3));
                            eh3Var.w(h1Var4);
                            a(hh3Var, h1Var4);
                        }
                    } else if (eh3Var != null) {
                        h1 h1Var5 = new h1();
                        h1Var5.k(8);
                        h1Var5.g(matcher9.group(1));
                        h1Var5.i(matcher9.group(2));
                        h1Var5.h(matcher9.group(3));
                        h1Var5.j(c(matcher9, 4, null));
                        eh3Var.w(h1Var5);
                        a(hh3Var, h1Var5);
                    }
                    matcher12 = matcher13;
                    matcher2 = matcher;
                } else if (eh3Var != null) {
                    h1 h1Var6 = new h1();
                    h1Var6.k(4);
                    h1Var6.g(matcher8.group(1));
                    h1Var6.i(matcher8.group(2));
                    h1Var6.h(matcher8.group(3));
                    eh3Var.w(h1Var6);
                    a(hh3Var, h1Var6);
                }
                matcher12 = matcher13;
                matcher2 = matcher;
            }
            matcher = matcher2;
            matcher12 = matcher13;
            eh3Var = null;
            matcher2 = matcher;
        }
        Collections.reverse(arrayList);
        fh3 fh3Var = new fh3(arrayList);
        fh3Var.e(Boolean.TRUE);
        return fh3Var;
    }

    private hh3 h(tu1 tu1Var) {
        hh3 hh3Var = new hh3();
        Matcher matcher = d.matcher("");
        Matcher matcher2 = e.matcher("");
        if (!tu1Var.a()) {
            return null;
        }
        su1 su1VarB = tu1Var.b();
        boolean z = false;
        if (su1VarB == null) {
            this.f25061a.getLogger().c(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
            return null;
        }
        if (e(matcher, su1VarB.f26315b)) {
            Long lC = c(matcher, 4, null);
            if (lC == null) {
                this.f25061a.getLogger().c(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            hh3Var.u(lC);
            hh3Var.w(matcher.group(1));
            String strGroup = matcher.group(5);
            if (strGroup != null) {
                if (strGroup.contains(" ")) {
                    hh3Var.z(strGroup.substring(0, strGroup.indexOf(32)));
                } else {
                    hh3Var.z(strGroup);
                }
            }
        } else if (e(matcher2, su1VarB.f26315b)) {
            Long lC2 = c(matcher2, 3, null);
            if (lC2 == null) {
                this.f25061a.getLogger().c(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            hh3Var.u(lC2);
            hh3Var.w(matcher2.group(1));
        }
        String strM = hh3Var.m();
        if (strM != null) {
            boolean zEquals = strM.equals("main");
            hh3Var.v(Boolean.valueOf(zEquals));
            hh3Var.q(Boolean.valueOf(zEquals));
            if (zEquals && !this.f25062b) {
                z = true;
            }
            hh3Var.r(Boolean.valueOf(z));
        }
        hh3Var.y(g(tu1Var, hh3Var));
        return hh3Var;
    }

    public List<hh3> f(tu1 tu1Var) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = d.matcher("");
        Matcher matcher2 = e.matcher("");
        while (tu1Var.a()) {
            su1 su1VarB = tu1Var.b();
            if (su1VarB == null) {
                this.f25061a.getLogger().c(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                return arrayList;
            }
            String str = su1VarB.f26315b;
            if (e(matcher, str) || e(matcher2, str)) {
                tu1Var.d();
                hh3 hh3VarH = h(tu1Var);
                if (hh3VarH != null) {
                    arrayList.add(hh3VarH);
                }
            }
        }
        return arrayList;
    }
}
