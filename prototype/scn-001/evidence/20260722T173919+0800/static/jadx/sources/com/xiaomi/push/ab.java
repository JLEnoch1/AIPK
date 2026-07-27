package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f19262a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final String f246a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final boolean f247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f19263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f19264c;
    public static final boolean d;
    public static boolean e;
    public static final boolean f;
    public static final boolean g;

    static {
        int i;
        String str = ae.f248a ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f246a = str;
        boolean zContains = str.contains("2A2FE0D7");
        f247a = zContains;
        f19263b = zContains || "DEBUG".equalsIgnoreCase(str);
        f19264c = "LOGABLE".equalsIgnoreCase(str);
        d = str.contains("YY");
        e = str.equalsIgnoreCase("TEST");
        f = "BETA".equalsIgnoreCase(str);
        g = str.startsWith("RC");
        f19262a = 1;
        if (str.equalsIgnoreCase("SANDBOX")) {
            i = 2;
        } else {
            if (!str.equalsIgnoreCase("ONEBOX")) {
                f19262a = 1;
                return;
            }
            i = 3;
        }
        f19262a = i;
    }

    public static int a() {
        return f19262a;
    }

    public static void a(int i) {
        f19262a = i;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m217a() {
        return f19262a == 2;
    }

    public static boolean b() {
        return f19262a == 3;
    }
}
