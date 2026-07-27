package e;

import java.lang.reflect.Field;
import java.util.IntSummaryStatistics;

/* JADX INFO: renamed from: e.j$i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0235j$i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Field f9501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Field f9502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Field f9503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Field f9504d;

    static {
        b(C0234j$h.class, "count").setAccessible(true);
        b(C0234j$h.class, "sum").setAccessible(true);
        b(C0234j$h.class, "min").setAccessible(true);
        b(C0234j$h.class, "max").setAccessible(true);
        Field fieldB = b(IntSummaryStatistics.class, "count");
        f9501a = fieldB;
        fieldB.setAccessible(true);
        Field fieldB2 = b(IntSummaryStatistics.class, "sum");
        f9502b = fieldB2;
        fieldB2.setAccessible(true);
        Field fieldB3 = b(IntSummaryStatistics.class, "min");
        f9503c = fieldB3;
        fieldB3.setAccessible(true);
        Field fieldB4 = b(IntSummaryStatistics.class, "max");
        f9504d = fieldB4;
        fieldB4.setAccessible(true);
    }

    public static IntSummaryStatistics a(C0234j$h c0234j$h) {
        if (c0234j$h == null) {
            return null;
        }
        IntSummaryStatistics intSummaryStatistics = new IntSummaryStatistics();
        try {
            f9501a.set(intSummaryStatistics, Long.valueOf(c0234j$h.c()));
            f9502b.set(intSummaryStatistics, Long.valueOf(c0234j$h.g()));
            f9503c.set(intSummaryStatistics, Integer.valueOf(c0234j$h.f()));
            f9504d.set(intSummaryStatistics, Integer.valueOf(c0234j$h.d()));
            return intSummaryStatistics;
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
