package com.baidu.liantian;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, d> f3880a = new HashMap();

    public static void a(Context context, int i, File file, File file2) {
        if (file != null) {
            try {
                if (com.baidu.liantian.g.e.a(file)) {
                    if (!com.baidu.liantian.g.e.a(file2)) {
                        com.baidu.liantian.g.e.a(file, file2);
                    }
                    file.toString();
                    Objects.toString(file2);
                    b.a();
                    if (f3880a.containsKey(file.getAbsolutePath())) {
                        return;
                    }
                    d dVar = new d(context, i, file.getAbsolutePath(), file2.getAbsolutePath());
                    dVar.startWatching();
                    f3880a.put(file.getAbsolutePath(), dVar);
                }
            } catch (Throwable unused) {
                com.baidu.liantian.g.e.a();
            }
        }
    }

    public static void a(File file) {
        if (file == null) {
            return;
        }
        try {
            file.getAbsolutePath();
            b.a();
            d dVar = f3880a.get(file.getAbsolutePath());
            if (dVar != null) {
                dVar.stopWatching();
                f3880a.remove(file.getAbsolutePath());
                dVar.a();
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }
}
