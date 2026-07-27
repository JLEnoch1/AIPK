package com.secret.prettyhezi.Upload;

import com.secret.prettyhezi.Server.w;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a[][] f7619a;

    public static class a implements Serializable {
        long enable_at;
        long id;
        String name;
    }

    public static class b extends w {
        a[] data;
    }

    public static int a(int i6) {
        if (i6 == 1) {
            return 4;
        }
        if (i6 == 2) {
            return 2;
        }
        if (i6 == 5) {
            return 3;
        }
        if (i6 != 6) {
            return i6 != 7 ? 0 : 6;
        }
        return 5;
    }

    public static a[] b(int i6) {
        if (f7619a == null) {
            f7619a = new a[8][];
        }
        return f7619a[i6];
    }

    public static void c(int i6, a[] aVarArr) {
        if (f7619a == null) {
            f7619a = new a[8][];
        }
        f7619a[i6] = aVarArr;
    }
}
