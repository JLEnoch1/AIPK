package defpackage;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.utils.vl;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public class ag5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile ag5 f1272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f1273c = {"com", "android", "ss"};
    private static final int[] d = {3101, 3102, 3103, 3201, 3202, 3203};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList<b> f1274a = new LinkedList<>();

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1277c;
        public final String d;
        public final long e;

        private b(String str, int i, String str2, String str3, long j) {
            this.f1275a = str;
            this.f1276b = i;
            this.f1277c = str2 != null ? str2.toLowerCase() : null;
            this.d = str3 != null ? str3.toLowerCase() : null;
            this.e = j;
        }
    }

    private ag5() {
    }

    private b a(String str) {
        try {
            PackageManager packageManager = ij5.getContext().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return new b(str, packageInfo.versionCode, packageInfo.versionName, (String) packageManager.getApplicationLabel(packageInfo.applicationInfo), System.currentTimeMillis());
            }
            return null;
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    public static ag5 c() {
        if (f1272b == null) {
            synchronized (ag5.class) {
                if (f1272b == null) {
                    f1272b = new ag5();
                }
            }
        }
        return f1272b;
    }

    private static boolean e(String str, String str2) {
        String[] strArrSplit;
        String[] strArrSplit2;
        boolean z;
        try {
            strArrSplit = str.split("\\.");
            strArrSplit2 = str2.split("\\.");
        } catch (Throwable th) {
            vl.j(th);
        }
        if (strArrSplit.length != 0 && strArrSplit2.length != 0) {
            int i = 0;
            int i2 = 0;
            for (String str3 : strArrSplit) {
                String[] strArr = f1273c;
                int length = strArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z = false;
                        break;
                    }
                    String str4 = strArr[i3];
                    if (str4.equals(str3)) {
                        if (i < strArrSplit2.length && str4.equals(strArrSplit2[i])) {
                            i++;
                        }
                        z = true;
                    } else {
                        i3++;
                    }
                }
                if (!z) {
                    int i4 = i2;
                    int i5 = i;
                    while (i < strArrSplit2.length) {
                        if (str3.equals(strArrSplit2[i])) {
                            if (i == i5) {
                                i5++;
                            }
                            i4++;
                            if (i4 >= 2) {
                                return true;
                            }
                        }
                        i++;
                    }
                    i = i5;
                    i2 = i4;
                }
            }
            return false;
        }
        return false;
    }

    private void g() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f1274a) {
            Iterator<b> it = this.f1274a.iterator();
            while (it.hasNext() && jCurrentTimeMillis - it.next().e > 1800000) {
                it.remove();
            }
        }
    }

    public b b(ml5 ml5Var) {
        if (ml5Var == null) {
            return null;
        }
        g();
        synchronized (this.f1274a) {
            for (b bVar : this.f1274a) {
                if (bVar.e > ml5Var.g0()) {
                    return bVar;
                }
            }
            return null;
        }
    }

    public void d(String str) {
        b bVarA;
        g();
        if (TextUtils.isEmpty(str) || (bVarA = a(str)) == null) {
            return;
        }
        synchronized (this.f1274a) {
            this.f1274a.add(bVarA);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
    
        r7[1] = r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<b, Integer> f(ml5 ml5Var) {
        int i;
        b next;
        if (ml5Var == null) {
            return null;
        }
        try {
            g();
            if (this.f1274a.isEmpty()) {
                return null;
            }
            String strA0 = ml5Var.a0();
            String strUp = ml5Var.up();
            String strT = ml5Var.t();
            int iF0 = ml5Var.F0();
            int length = d.length;
            b[] bVarArr = new b[length];
            synchronized (this.f1274a) {
                Iterator<b> it = this.f1274a.iterator();
                PackageInfo packageInfoK = null;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                    if (next.e >= ml5Var.g0()) {
                        if (TextUtils.isEmpty(strA0)) {
                            if (packageInfoK == null) {
                                packageInfoK = wa5.k(ml5Var);
                            }
                            if (packageInfoK != null) {
                                try {
                                    strA0 = (String) ij5.getContext().getPackageManager().getApplicationLabel(packageInfoK.applicationInfo);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(strA0) && !TextUtils.isEmpty(next.d)) {
                            strA0 = strA0.toLowerCase();
                            if (strA0.equals(next.d)) {
                                bVarArr[0] = next;
                                break;
                            }
                            if (strA0.contains(next.d) || next.d.contains(strA0)) {
                                break;
                            }
                        }
                        if (TextUtils.isEmpty(strUp)) {
                            if (packageInfoK == null) {
                                packageInfoK = wa5.k(ml5Var);
                            }
                            if (packageInfoK != null) {
                                strUp = packageInfoK.packageName;
                            }
                        }
                        if (!TextUtils.isEmpty(strUp) && !TextUtils.isEmpty(next.f1275a)) {
                            strUp = strUp.toLowerCase();
                            if (strUp.contains(next.f1275a) || next.f1275a.contains(strUp)) {
                                break;
                            }
                            if (bVarArr[3] == null) {
                                if (e(strUp, next.f1275a)) {
                                    bVarArr[3] = next;
                                }
                            }
                        }
                        if (bVarArr[4] == null) {
                            if (TextUtils.isEmpty(strT)) {
                                if (packageInfoK == null) {
                                    packageInfoK = wa5.k(ml5Var);
                                }
                                if (packageInfoK != null) {
                                    strT = packageInfoK.versionName;
                                }
                            }
                            if (!TextUtils.isEmpty(strT) && !TextUtils.isEmpty(next.f1277c)) {
                                strT = strT.toLowerCase();
                                if (strT.equals(next.f1277c)) {
                                    bVarArr[4] = next;
                                }
                            }
                            if (bVarArr[5] == null) {
                                if (iF0 <= 0) {
                                    if (packageInfoK == null) {
                                        packageInfoK = wa5.k(ml5Var);
                                    }
                                    if (packageInfoK != null) {
                                        iF0 = packageInfoK.versionCode;
                                    }
                                }
                                if (iF0 == next.f1276b) {
                                    bVarArr[5] = next;
                                }
                            }
                        }
                    }
                }
                bVarArr[2] = next;
            }
            for (i = 0; i < length; i++) {
                if (bVarArr[i] != null) {
                    return new Pair<>(bVarArr[i], Integer.valueOf(d[i]));
                }
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return null;
    }

    public void h(String str) {
        g();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f1274a) {
            Iterator<b> it = this.f1274a.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().f1275a)) {
                    it.remove();
                    return;
                }
            }
        }
    }
}
