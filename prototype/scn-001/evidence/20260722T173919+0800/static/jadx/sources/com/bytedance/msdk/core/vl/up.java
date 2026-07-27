package com.bytedance.msdk.core.vl;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.msdk.tl.a;
import com.bytedance.sdk.component.utils.vl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static up r;
    private final Set<String> j = new HashSet(1);
    private final List<m> xt = new ArrayList(1);
    private final List<WeakReference<m>> cw = new ArrayList(1);

    private up() {
        xt();
    }

    @NonNull
    private List<String> cw(@NonNull Activity activity, @NonNull String[] strArr, @Nullable m mVar) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (this.j.contains(str)) {
                if (!j(activity, str)) {
                    arrayList.add(str);
                } else if (mVar != null) {
                    mVar.j(str, r.GRANTED);
                }
            } else if (mVar != null) {
                mVar.j(str, r.NOT_FOUND);
            }
        }
        return arrayList;
    }

    public static up j() {
        if (r == null) {
            r = new up();
        }
        return r;
    }

    private void xt() {
        PackageInfo packageInfo;
        String[] strArr;
        Context context = com.bytedance.msdk.core.xt.getContext();
        if (context == null) {
            return;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(packageName, 4096)) != null && (strArr = packageInfo.requestedPermissions) != null && strArr.length != 0) {
                for (int i = 0; i < strArr.length; i++) {
                    if (!TextUtils.isEmpty(strArr[i])) {
                        this.j.add(strArr[i]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private synchronized void j(@NonNull String[] strArr, @Nullable m mVar) {
        if (mVar != null) {
            mVar.j(strArr);
            this.xt.add(mVar);
            this.cw.add(new WeakReference<>(mVar));
        }
    }

    private synchronized void j(@Nullable m mVar) {
        Iterator<WeakReference<m>> it = this.cw.iterator();
        while (it.hasNext()) {
            WeakReference<m> next = it.next();
            if (next.get() == mVar || next.get() == null) {
                it.remove();
            }
        }
        Iterator<m> it2 = this.xt.iterator();
        while (it2.hasNext()) {
            if (it2.next() == mVar) {
                it2.remove();
            }
        }
    }

    private void xt(@NonNull Activity activity, @NonNull String[] strArr, @Nullable m mVar) {
        boolean zJ;
        for (String str : strArr) {
            if (mVar != null) {
                try {
                    if (!this.j.contains(str)) {
                        zJ = mVar.j(str, r.NOT_FOUND);
                    } else if (cw.j(activity, str) != 0) {
                        zJ = mVar.j(str, r.DENIED);
                    } else {
                        zJ = mVar.j(str, r.GRANTED);
                    }
                    if (zJ) {
                        break;
                    }
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        }
        j(mVar);
    }

    public synchronized boolean j(@Nullable Context context, @NonNull String str) {
        if (context != null) {
            return a.up() ? xt.j(context, str) && (cw.j(context, str) == 0 || !this.j.contains(str)) : cw.j(context, str) == 0 || !this.j.contains(str);
        }
        return false;
    }

    public synchronized void j(@Nullable Activity activity, @NonNull String[] strArr, @Nullable m mVar) {
        if (activity != null) {
            try {
                j(strArr, mVar);
                if (Build.VERSION.SDK_INT < 23) {
                    xt(activity, strArr, mVar);
                    return;
                }
                List<String> listCw = cw(activity, strArr, mVar);
                if (listCw.isEmpty()) {
                    j(mVar);
                } else {
                    cw.requestPermissions(activity, (String[]) listCw.toArray(new String[listCw.size()]), 1);
                }
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }

    public synchronized void j(@NonNull Activity activity, @NonNull String[] strArr, @NonNull int[] iArr) {
        try {
            new ArrayList(3);
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                String str = strArr[i];
                if ((iArr[i] == -1 || (a.up() && !xt.j(activity, str))) && iArr[i] != -1) {
                    iArr[i] = -1;
                }
            }
            j(strArr, iArr);
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    private void j(@NonNull String[] strArr, @NonNull int[] iArr) {
        int i;
        try {
            int length = strArr.length;
            if (iArr.length < length) {
                length = iArr.length;
            }
            Iterator<WeakReference<m>> it = this.cw.iterator();
            while (it.hasNext()) {
                m mVar = it.next().get();
                while (i < length) {
                    i = (mVar == null || mVar.j(strArr[i], iArr[i])) ? 0 : i + 1;
                    it.remove();
                    break;
                }
            }
            Iterator<m> it2 = this.xt.iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }
}
