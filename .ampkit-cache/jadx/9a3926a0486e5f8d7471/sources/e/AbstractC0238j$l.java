package e;

import java.lang.reflect.Field;
import java.util.LongSummaryStatistics;

/* JADX INFO: renamed from: e.j$l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0238j$l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Field f9505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Field f9506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Field f9507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Field f9508d;

    static {
        b(C0237j$k.class, "count").setAccessible(true);
        b(C0237j$k.class, "sum").setAccessible(true);
        b(C0237j$k.class, "min").setAccessible(true);
        b(C0237j$k.class, "max").setAccessible(true);
        Field fieldB = b(LongSummaryStatistics.class, "count");
        f9505a = fieldB;
        fieldB.setAccessible(true);
        Field fieldB2 = b(LongSummaryStatistics.class, "sum");
        f9506b = fieldB2;
        fieldB2.setAccessible(true);
        Field fieldB3 = b(LongSummaryStatistics.class, "min");
        f9507c = fieldB3;
        fieldB3.setAccessible(true);
        Field fieldB4 = b(LongSummaryStatistics.class, "max");
        f9508d = fieldB4;
        fieldB4.setAccessible(true);
    }

    public static LongSummaryStatistics a(C0237j$k c0237j$k) {
        if (c0237j$k == null) {
            return null;
        }
        LongSummaryStatistics longSummaryStatistics = new LongSummaryStatistics();
        try {
            f9505a.set(longSummaryStatistics, Long.valueOf(c0237j$k.c()));
            f9506b.set(longSummaryStatistics, Long.valueOf(c0237j$k.h()));
            f9507c.set(longSummaryStatistics, Long.valueOf(c0237j$k.g()));
            f9508d.set(longSummaryStatistics, Long.valueOf(c0237j$k.d()));
            return longSummaryStatistics;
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
