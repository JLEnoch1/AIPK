package com.baidu.platform.comapi.b;

import com.baidu.mapapi.map.MapLanguage;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f5736a;

    private b() {
        super("map_language");
    }

    public static b c() {
        if (f5736a != null) {
            return f5736a;
        }
        synchronized (b.class) {
            if (f5736a != null) {
                return f5736a;
            }
            f5736a = new b();
            return f5736a;
        }
    }

    public void a(MapLanguage mapLanguage) {
        if (mapLanguage == null) {
            return;
        }
        writeInt(mapLanguage.ordinal());
    }

    public MapLanguage b() {
        MapLanguage mapLanguage = MapLanguage.CHINESE;
        int i = readInt(mapLanguage.ordinal());
        if (mapLanguage.ordinal() == i) {
            return mapLanguage;
        }
        MapLanguage mapLanguage2 = MapLanguage.ENGLISH;
        if (mapLanguage2.ordinal() == i) {
            return mapLanguage2;
        }
        throw new IllegalArgumentException();
    }

    public void a() {
        remove();
    }
}
