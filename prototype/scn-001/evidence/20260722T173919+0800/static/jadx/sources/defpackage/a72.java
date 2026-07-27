package defpackage;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class a72 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f1197c;
    private final int d;

    public static final class a {
        static final int i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f1198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f1199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f1200c;
        float e;
        float d = 2.0f;
        float f = 0.4f;
        float g = 0.33f;
        int h = 4194304;

        static {
            i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.e = i;
            this.f1198a = context;
            this.f1199b = (ActivityManager) context.getSystemService("activity");
            this.f1200c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !a72.e(this.f1199b)) {
                return;
            }
            this.e = 0.0f;
        }

        public a72 a() {
            return new a72(this);
        }
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f1201a;

        b(DisplayMetrics displayMetrics) {
            this.f1201a = displayMetrics;
        }

        @Override // a72.c
        public int a() {
            return this.f1201a.heightPixels;
        }

        @Override // a72.c
        public int b() {
            return this.f1201a.widthPixels;
        }
    }

    interface c {
        int a();

        int b();
    }

    a72(a aVar) {
        this.f1197c = aVar.f1198a;
        int i = e(aVar.f1199b) ? aVar.h / 2 : aVar.h;
        this.d = i;
        int iC = c(aVar.f1199b, aVar.f, aVar.g);
        float fB = aVar.f1200c.b() * aVar.f1200c.a() * 4;
        int iRound = Math.round(aVar.e * fB);
        int iRound2 = Math.round(fB * aVar.d);
        int i2 = iC - i;
        int i3 = iRound2 + iRound;
        if (i3 <= i2) {
            this.f1196b = iRound2;
            this.f1195a = iRound;
        } else {
            float f = i2;
            float f2 = aVar.e;
            float f3 = aVar.d;
            float f4 = f / (f2 + f3);
            this.f1196b = Math.round(f3 * f4);
            this.f1195a = Math.round(f4 * aVar.e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(f(this.f1196b));
            sb.append(", pool size: ");
            sb.append(f(this.f1195a));
            sb.append(", byte array size: ");
            sb.append(f(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > iC);
            sb.append(", max size: ");
            sb.append(f(iC));
            sb.append(", memoryClass: ");
            sb.append(aVar.f1199b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(e(aVar.f1199b));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f, float f2) {
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (e(activityManager)) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i) {
        return Formatter.formatFileSize(this.f1197c, i);
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.f1195a;
    }

    public int d() {
        return this.f1196b;
    }
}
