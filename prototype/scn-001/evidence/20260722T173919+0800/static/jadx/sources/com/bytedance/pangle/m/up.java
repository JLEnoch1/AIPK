package com.bytedance.pangle.m;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.m.m;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import java.io.File;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class up implements m.j {
    private static volatile IBinder j;
    private static volatile Object xt;

    public interface j {
    }

    private static class xt extends ResultReceiver {
        private j j;

        public xt(j jVar) {
            super(null);
            this.j = jVar;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            super.onReceiveResult(i, bundle);
        }
    }

    private static void cw(String str, String str2, String str3) {
        if (xt == null || str == null || str2 == null || str3 == null) {
            return;
        }
        j(xt, "notifyDexLoad", new Object[]{str, Collections.singletonList("dalvik.system.DexClassLoader"), Collections.singletonList(str2), str3}, new Class[]{String.class, List.class, List.class, String.class});
    }

    private static String[] j(String... strArr) {
        return strArr;
    }

    private static void xt(String str, int i) {
        if (str == null) {
            return;
        }
        String strXt = com.bytedance.pangle.up.cw.xt(str, i);
        String strUp = com.bytedance.pangle.up.cw.up(str, i);
        j(strXt, strUp);
        j(Zeus.getAppApplication().getPackageName(), strUp, com.bytedance.pangle.m.xt.j());
    }

    @Override // com.bytedance.pangle.m.m.j
    public boolean j(String str, int i) {
        j();
        xt(str, i);
        boolean zJ = j("speed", str, i);
        cw(str, i);
        return zJ;
    }

    private static void cw(String str, int i) {
        if (str == null) {
            return;
        }
        xt(com.bytedance.pangle.up.cw.ae(str, i), com.bytedance.pangle.up.cw.m(str, i));
        xt(com.bytedance.pangle.up.cw.up(str, i));
        xt();
    }

    private static void j() {
        PackageManager packageManager;
        Field fieldJ;
        IBinder iBinderAsBinder;
        if (j == null && (fieldJ = j((packageManager = Zeus.getAppApplication().getPackageManager()), "mPM")) != null) {
            Object objJ = j(fieldJ, packageManager);
            xt = objJ;
            if ((objJ instanceof IInterface) && (iBinderAsBinder = ((IInterface) xt).asBinder()) != null) {
                j = iBinderAsBinder;
            }
        }
    }

    private static void xt(String str, String str2, String str3) {
        if (xt == null || str == null || str2 == null || str3 == null) {
            return;
        }
        j(xt, "notifyDexLoad", new Object[]{str, Collections.singletonMap(str2, "PCL[]"), str3}, new Class[]{String.class, Map.class, String.class});
    }

    private static void xt() {
        j(cw(), (j) null);
    }

    private static String[] cw() {
        return j("reconcile-secondary-dex-files", Zeus.getAppApplication().getPackageName());
    }

    private static void xt(String str, String str2) {
        try {
            com.bytedance.pangle.util.ae.j(str, str2);
        } catch (Exception unused) {
        }
    }

    private static void xt(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    private static boolean j(String str, String str2, int i) {
        String strUp = com.bytedance.pangle.up.cw.up(str2, i);
        String str3 = com.bytedance.pangle.up.cw.tl(str2, i) + File.separator + com.bytedance.pangle.m.xt.j(strUp);
        for (int i2 = 1; i2 <= 3; i2++) {
            j(j(str), (j) null);
            if (com.bytedance.pangle.m.xt.j(str3)) {
                return true;
            }
        }
        return false;
    }

    private static void j(String str, String str2, String str3) {
        int i = Build.VERSION.SDK_INT;
        if (i == 30) {
            xt(str, str2, str3);
        } else if (i == 29) {
            cw(str, str2, str3);
        }
    }

    private static void j(String[] strArr, j jVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        parcelObtain.writeFileDescriptor(FileDescriptor.in);
        parcelObtain.writeFileDescriptor(FileDescriptor.out);
        parcelObtain.writeFileDescriptor(FileDescriptor.err);
        parcelObtain.writeStringArray(strArr);
        parcelObtain.writeStrongBinder(null);
        new xt(jVar).writeToParcel(parcelObtain, 0);
        try {
            j.transact(1598246212, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (Exception unused) {
        } catch (Throwable th) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            throw th;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
    }

    private static String[] j(String str) {
        return j("compile", "-m", str, "-f", "--secondary-dex", Zeus.getAppApplication().getPackageName());
    }

    private static void j(String str, String str2) {
        try {
            com.bytedance.pangle.util.tl.j(str, str2);
        } catch (Exception unused) {
        }
    }

    public static Field j(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        return j(obj.getClass(), str);
    }

    public static Field j(Class<?> cls, String str) {
        return FieldUtils.getField(cls, str);
    }

    public static Object j(Field field, Object obj) {
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            Object obj2 = field.get(obj);
            field.setAccessible(false);
            return obj2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object j(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
        try {
            return MethodUtils.invokeMethod(obj, str, objArr, clsArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
