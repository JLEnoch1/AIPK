package e;

import java.lang.reflect.Field;
import java.util.DoubleSummaryStatistics;

/* JADX INFO: renamed from: e.j$g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0233j$g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Field f9497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Field f9498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Field f9499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Field f9500d;

    static {
        b(C0232j$f.class, "count").setAccessible(true);
        b(C0232j$f.class, "sum").setAccessible(true);
        b(C0232j$f.class, "min").setAccessible(true);
        b(C0232j$f.class, "max").setAccessible(true);
        Field fieldB = b(DoubleSummaryStatistics.class, "count");
        f9497a = fieldB;
        fieldB.setAccessible(true);
        Field fieldB2 = b(DoubleSummaryStatistics.class, "sum");
        f9498b = fieldB2;
        fieldB2.setAccessible(true);
        Field fieldB3 = b(DoubleSummaryStatistics.class, "min");
        f9499c = fieldB3;
        fieldB3.setAccessible(true);
        Field fieldB4 = b(DoubleSummaryStatistics.class, "max");
        f9500d = fieldB4;
        fieldB4.setAccessible(true);
    }

    public static DoubleSummaryStatistics a(C0232j$f c0232j$f) {
        if (c0232j$f == null) {
            return null;
        }
        DoubleSummaryStatistics doubleSummaryStatistics = new DoubleSummaryStatistics();
        try {
            f9497a.set(doubleSummaryStatistics, Long.valueOf(c0232j$f.c()));
            f9498b.set(doubleSummaryStatistics, Double.valueOf(c0232j$f.g()));
            f9499c.set(doubleSummaryStatistics, Double.valueOf(c0232j$f.f()));
            f9500d.set(doubleSummaryStatistics, Double.valueOf(c0232j$f.e()));
            return doubleSummaryStatistics;
        } catch (IllegalAccessException e6) {
            throw new Error("Failed summary statistics conversion.", e6);
        }
    }

    private static Field b(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e6) {
            throw new Error("Failed summary statistics set-up.", e6);
        }
    }
}
