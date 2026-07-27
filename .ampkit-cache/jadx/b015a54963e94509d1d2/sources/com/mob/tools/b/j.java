package com.mob.tools.b;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mob.MobSDK;
import com.mob.commons.C0759r;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile IBinder f13888a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f13889b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f13890c = Integer.MIN_VALUE;

    public static Set<String> a(Context context, int i) {
        Set<String> setA;
        HandlerThread handlerThread = new HandlerThread(z.f13533a + "XPL-1");
        handlerThread.start();
        Set<String> set = null;
        try {
            try {
            } catch (Throwable th) {
                try {
                    MobLog.getInstance().d(th);
                    handlerThread.quitSafely();
                } catch (Throwable th2) {
                    try {
                        handlerThread.quitSafely();
                    } catch (Throwable th3) {
                        MobLog.getInstance().d(th3);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            MobLog.getInstance().d(th4);
        }
        if (i != 1) {
            if (i == 4 && !C0759r.b("005_ce4eDchfccf").equalsIgnoreCase(c.a(context).d().m()) && a()) {
                setA = a(context, handlerThread);
            }
            handlerThread.quitSafely();
            return set;
        }
        setA = a(context, true, handlerThread);
        set = setA;
        handlerThread.quitSafely();
        return set;
    }

    private static Parcelable.Creator<?> b() throws Throwable {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(C0759r.b("030cdKcbcicjchcbckSbLcjQdhedhEck2iIceckfkTcbFdg%cOdiLeQdd>dJdecj")), C0759r.b("007Idcfifhecebfgfi"));
    }

    private static int c() {
        if (f13890c != Integer.MIN_VALUE) {
            return f13890c;
        }
        try {
            int iIntValue = ((Integer) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C0759r.b("021cdBcbcicjchcbckcjehckdjehAe9ciej0cd:cb;fe")), C0759r.b("009Ndi%eh*djehMeZciddcb"), new Object[]{Integer.valueOf(Process.myUid())}, new Class[]{Integer.TYPE})).intValue();
            f13890c = iIntValue;
            return iIntValue;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return 0;
        }
    }

    public static Set<String> a(Context context, HandlerThread handlerThread) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader = null;
        if (com.mob.commons.d.b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C0759r.b("002Dch d") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, NotificationCompat.CATEGORY_ERROR + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                a(context, C0759r.b("007icb:dg.c.di>e"), new String[]{C0759r.b("004fXchehUh"), "packages"}, file2, file3, file4, handlerThread);
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                            try {
                                String strB = C0759r.b("008icb7dgJcYdiOej");
                                for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                                    String strTrim = line.trim();
                                    if (strTrim.length() > strB.length() && strTrim.substring(0, strB.length()).equalsIgnoreCase(strB)) {
                                        String strTrim2 = strTrim.substring(strB.length()).trim();
                                        if (!TextUtils.isEmpty(strTrim2)) {
                                            hashSet.add(strTrim2);
                                        }
                                    }
                                }
                                v.a(bufferedReader2, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                return hashSet;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                } else {
                    v.a(null, null, null);
                    file2.delete();
                    file3.delete();
                    file4.delete();
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
            v.a(bufferedReader, inputStreamReader, fileInputStream);
            file2.delete();
            file3.delete();
            file4.delete();
            throw th;
        }
        return null;
    }

    public static Set<String> a(Context context, boolean z, HandlerThread handlerThread) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader = null;
        if (com.mob.commons.d.b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C0759r.b("002'ch:d") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, NotificationCompat.CATEGORY_ERROR + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                if (z) {
                    a(context, C0759r.b("007icbAdg_c7di@e"), new String[]{C0759r.b("016Qcdcf4e>cidbgjLcbhWchccchBhPchPe eh"), "-a", C0759r.b("026cdDcbcicjchcbckch$dhedhAckGcbhJchcjEd(ckgbecdddf"), "--user", "0"}, file2, file3, file4, handlerThread);
                } else {
                    a(context, C0759r.b("007icbXdg_cDdi2e"), new String[]{C0759r.b("016$cdcfFe%cidbgj[cbh_chccch7h=chBe%eh"), "-a", C0759r.b("026cd5cbcicjchcbckchJdhedh5ckPcbhOchcjSd@ckgbecdddf"), "-c", C0759r.b("032cd4cbcicjchcbckch;dhedhOck0bche>dicjcidbckedecdjdfdcejfhfi"), "--user", "0"}, file2, file3, file4, handlerThread);
                }
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                            try {
                                String strB = C0759r.b("012icb(dg>c)diFeJdf:c)ceWe1hh");
                                for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                                    String strTrim = line.trim();
                                    if (strTrim.length() > strB.length() && strTrim.substring(0, strB.length()).equalsIgnoreCase(strB)) {
                                        String strTrim2 = strTrim.substring(strB.length()).trim();
                                        if (!TextUtils.isEmpty(strTrim2)) {
                                            hashSet.add(strTrim2);
                                        }
                                    }
                                }
                                v.a(bufferedReader2, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                return hashSet;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                } else {
                    v.a(null, null, null);
                    file2.delete();
                    file3.delete();
                    file4.delete();
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
            v.a(bufferedReader, inputStreamReader, fileInputStream);
            file2.delete();
            file3.delete();
            file4.delete();
            throw th;
        }
        return null;
    }

    private static int a(Context context, String str, String[] strArr, File file, File file2, File file3, HandlerThread handlerThread) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Object objA;
        FileOutputStream fileOutputStream3 = null;
        try {
            IBinder iBinder = (IBinder) com.mob.tools.a.d.a(context).a(C0759r.b("025cdXcbcicjchcbckcjehckdk.e,ciccch_beTgb)cdc+diRe ci"), (Object) null, C0759r.b("0101diMeh@dkDeCciccch[be"), new Class[]{String.class}, new Object[]{str}, (Object) null);
            if (iBinder == null || (objA = com.mob.tools.a.d.a(context).a(C0759r.b("024cd5cbcicjchcbckcjehckdkIgeff^dc6cff2ee$cb3dg"))) == null) {
                v.a(null, null, null);
                return -1;
            }
            FileOutputStream fileOutputStream4 = new FileOutputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream2 = new FileOutputStream(file3);
                    try {
                        com.mob.tools.a.d.a(context).a(IBinder.class, iBinder, C0759r.b("0126ehFgeff'dccjceceAcd]cb"), new Class[]{FileDescriptor.class, FileDescriptor.class, FileDescriptor.class, String[].class, Class.forName(C0759r.b("024cdHcbcicjchcbckcjehckdk9geffBdcHcffGeeZcb7dg")), ResultReceiver.class}, new Object[]{fileOutputStream4.getFD(), fileOutputStream.getFD(), fileOutputStream2.getFD(), strArr, objA, new ResultReceiver(new Handler(handlerThread.getLooper()))}, (Object) null);
                        v.a(fileOutputStream4, fileOutputStream, fileOutputStream2);
                        return 0;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream3 = fileOutputStream4;
                        v.a(fileOutputStream3, fileOutputStream, fileOutputStream2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                fileOutputStream2 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            fileOutputStream2 = null;
        }
        v.a(fileOutputStream3, fileOutputStream, fileOutputStream2);
        throw th;
    }

    public static Object a(Context context, String str, int i) throws Throwable {
        return a(context, str, i, c(), a(context));
    }

    private static Object a(Context context, String str, int i, int i2, int i3) throws Throwable {
        if (Build.VERSION.SDK_INT < 23) {
            return null;
        }
        if (f13888a == null) {
            f13888a = (IBinder) com.mob.tools.a.d.a(context).a(C0759r.b("025cd5cbcicjchcbckcjehckdk,e.ciccchRbe;gbKcdcZdiRe8ci"), (Object) null, C0759r.b("010KdiWeh[dk?e@ciccchAbe"), new Class[]{String.class}, new Object[]{C0759r.b("007icb5dg>cAdi0e")}, (Object) null);
        }
        if (f13888a == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C0759r.b("034cd6cbcicjchcbck]bVcj]dhedh?ck7i@ceckddfk>cb6dg]c)di*e4gbAcdcFdi3e+ci"));
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            f13888a.transact(i3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readTypedObject(b());
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            com.mob.tools.a.d.a(context).b(context);
        }
    }

    private static int a(Context context) throws Throwable {
        int i = f13889b;
        if (i != 0) {
            return i;
        }
        int iIntValue = ((Integer) com.mob.tools.a.d.a(context).a(C0759r.b("034cd=cbcicjchcbckMb2cjSdhedhUck'i1ceckddfkRcbMdg(c4di3eKgb9cdc]di[eSci") + "$" + C0759r.b("004:dkTh3cfee"), C0759r.b("026;ebfiecdfdkecdcebddfgdfcgdi(eh'fkCcb3dg<c1di$e8dd0d)decj"), null, 0)).intValue();
        f13889b = iIntValue;
        return iIntValue;
    }

    public static boolean a() {
        try {
            if (!C0759r.b("006g2cf4cNef_eHch").equalsIgnoreCase(DH.SyncMtd.getManufacturer())) {
                return true;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final int[] iArr = new int[1];
            DH.requester(MobSDK.getContext()).getHmOsDetailedVer().request(new DH.DHResponder() { // from class: com.mob.tools.b.j.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    String hmOsDetailedVer = dHResponse.getHmOsDetailedVer();
                    if (hmOsDetailedVer == null) {
                        hmOsDetailedVer = "";
                    }
                    iArr[0] = "3.0.0.200".compareTo(hmOsDetailedVer);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
            return iArr[0] > 0;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }
}
