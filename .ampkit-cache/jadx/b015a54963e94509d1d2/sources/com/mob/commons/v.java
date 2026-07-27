package com.mob.commons;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.UIHandler;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f13504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f13505b = new byte[0];

    /* JADX INFO: renamed from: com.mob.commons.v$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13510a;

        static {
            int[] iArr = new int[InternationalDomain.values().length];
            f13510a = iArr;
            try {
                iArr[InternationalDomain.JP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13510a[InternationalDomain.US.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static Context a() {
        try {
            Object objB = b();
            if (objB != null) {
                return (Context) ReflectHelper.invokeInstanceMethod(objB, com.mob.commons.a.l.a("014Vfk(gjJge0kkhYejPdejEejelXf"), new Object[0]);
            }
            return null;
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return null;
        }
    }

    public static Object b() {
        final ReflectHelper.a<Void, Object> aVar = new ReflectHelper.a<Void, Object>() { // from class: com.mob.commons.v.1
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Void r4) {
                return ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(com.mob.commons.a.l.a("026efGedekelejedem=ekk2emgeKdjDejeeej)j+fdgdKiTekWgeZed"), null), com.mob.commons.a.l.a("021dHehekek3gfj6geWdj.ejeeej;jAfdgd5iNek1ge<ed"), null, new Object[0]);
            }
        };
        int i = (Thread.currentThread().getId() > Looper.getMainLooper().getThread().getId() ? 1 : (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId() ? 0 : -1));
        Object objA = aVar.a(null);
        if (objA != null) {
            return objA;
        }
        final Object obj = new Object();
        final Object[] objArr = new Object[1];
        synchronized (obj) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.commons.v.2
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    Object obj2;
                    synchronized (obj) {
                        try {
                            objArr[0] = aVar.a(null);
                            obj2 = obj;
                        } catch (Throwable th) {
                            try {
                                MobLog.getInstance().w(th);
                                obj2 = obj;
                            } catch (Throwable th2) {
                                obj.notify();
                                throw th2;
                            }
                        }
                        obj2.notify();
                    }
                    return false;
                }
            });
            try {
                obj.wait();
            } catch (Throwable th) {
                MobLog.getInstance().w(th);
            }
        }
        return objArr[0];
    }

    public static Object c(String str) throws Throwable {
        return ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(com.mob.commons.a.l.a("017Fih^eJeeQe-emHhef?fkemhkehIfj*ejegMg")), com.mob.commons.a.l.a("010[fk7gj6hkeh=fj=ejegGg"), new Object[0]), com.mob.commons.a.l.a("004gWfj'gd"), new Object[]{str}, new Class[]{String.class});
    }

    public static Object d(String str) {
        try {
            return MobSDK.getContext().getSystemService(str);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return null;
        }
    }

    public static String d() {
        if (TextUtils.isEmpty(f13504a)) {
            synchronized (f13505b) {
                try {
                    if (TextUtils.isEmpty(f13504a)) {
                        f13504a = new com.mob.tools.utils.d(MobSDK.getContext()).a();
                    }
                } finally {
                }
            }
        }
        return f13504a;
    }

    public static void a(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
        }
    }

    public static byte[] c() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        Throwable th;
        try {
            SecureRandom secureRandom = new SecureRandom();
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeLong(secureRandom.nextLong());
                    dataOutputStream.writeLong(secureRandom.nextLong());
                    dataOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    a(dataOutputStream, byteArrayOutputStream);
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
                th = th;
                a(dataOutputStream, byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        }
    }

    public static void a(final com.mob.tools.utils.e<ArrayList<HashMap<String, Object>>> eVar) {
        DH.requester(MobSDK.getContext()).getMwlfo().getMbcdi().request(new DH.DHResponder() { // from class: com.mob.commons.v.3
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                ArrayList arrayList = new ArrayList();
                try {
                    ArrayList<HashMap<String, Object>> mwlfo = dHResponse.getMwlfo();
                    if (mwlfo != null && !mwlfo.isEmpty()) {
                        ArrayList<String> arrayListG = b.g();
                        if (arrayListG != null && !arrayListG.isEmpty()) {
                            String mbcdi = dHResponse.getMbcdi();
                            for (HashMap<String, Object> map : mwlfo) {
                                Object obj = map.get(com.mob.commons.a.l.a("005Sgkfmfmffgm"));
                                if (obj != null && String.valueOf(obj).equals(mbcdi)) {
                                    map.put(com.mob.commons.a.l.a("010Keieiei%d6ehekfeelWff"), Boolean.TRUE);
                                    mbcdi = null;
                                }
                                HashMap map2 = new HashMap();
                                for (String str : arrayListG) {
                                    Object obj2 = map.get(str);
                                    if (obj2 != null) {
                                        map2.put(str, obj2);
                                    }
                                }
                                arrayList.add(map2);
                            }
                        }
                        eVar.a(null);
                        return;
                    }
                } catch (Throwable th) {
                    MobLog.getInstance().w(th);
                }
                com.mob.tools.utils.e eVar2 = eVar;
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                eVar2.a(arrayList);
            }
        });
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = "";
        if (str.startsWith(com.mob.commons.a.l.a("007ijjklmm"))) {
            str = str.replace(com.mob.commons.a.l.a("007ijjklmm"), "");
        }
        if (str.startsWith("https://")) {
            str = str.replace("https://", "");
        }
        if (MobSDK.checkV6()) {
            strA = com.mob.commons.a.l.a("002Deeii");
        } else {
            int i = AnonymousClass4.f13510a[MobSDK.getDomain().ordinal()];
            if (i == 1) {
                strA = "jp";
            } else if (i == 2) {
                strA = com.mob.commons.a.l.a("002Eehgj");
            }
        }
        if (TextUtils.isEmpty(strA)) {
            return b(com.mob.commons.a.l.a("007ijjklmm") + str);
        }
        if (str.startsWith(strA + ".")) {
            return b(com.mob.commons.a.l.a("007ijjklmm") + str);
        }
        return b(com.mob.commons.a.l.a("007ijjklmm") + strA + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str);
    }

    public static String b(String str) {
        Uri uri;
        String scheme;
        String str2;
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            boolean zCheckForceHttps = MobSDK.checkForceHttps();
            if (zCheckForceHttps || (Build.VERSION.SDK_INT >= 23 && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted())) {
                str = str.trim();
                if (str.startsWith(com.mob.commons.a.l.a("007ijjklmm")) && (uri = Uri.parse(str.trim())) != null && (scheme = uri.getScheme()) != null && scheme.equals(com.mob.commons.a.l.a("004ijjk"))) {
                    String host = uri.getHost();
                    String path = uri.getPath();
                    String query = uri.getQuery();
                    String str3 = "";
                    if (host != null) {
                        int port = uri.getPort();
                        StringBuilder sb = new StringBuilder();
                        sb.append(host);
                        if (port <= 0 || port == 80) {
                            str2 = "";
                        } else {
                            str2 = Constants.COLON_SEPARATOR + port;
                        }
                        sb.append(str2);
                        host = sb.toString();
                        if (!zCheckForceHttps && Build.VERSION.SDK_INT >= 24 && ((Boolean) ReflectHelper.invokeInstanceMethod(NetworkSecurityPolicy.getInstance(), com.mob.commons.a.l.a("027Nejgjfe.hge;ekPjg]fjMjEgdekFeFfgfgejPd^hm.gAekegej8jjg-ed"), host)).booleanValue()) {
                            return str;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("https://");
                    sb2.append(host);
                    if (path == null) {
                        path = "";
                    }
                    sb2.append(path);
                    if (query != null) {
                        str3 = "?" + query;
                    }
                    sb2.append(str3);
                    return sb2.toString();
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        return str;
    }

    public static void a(File file) throws Throwable {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            b(file);
            return;
        }
        String[] list = file.list();
        if (list != null && list.length != 0) {
            for (String str : list) {
                File file2 = new File(file, str);
                if (file2.isDirectory()) {
                    a(file2);
                } else {
                    b(file2);
                }
            }
            b(file);
            return;
        }
        b(file);
    }

    public static void b(View view) {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).toggleSoftInputFromWindow(view.getWindowToken(), 2, 0);
    }

    private static void b(File file) {
        ReflectHelper.invokeInstanceMethod(file, com.mob.commons.a.l.a("006>ed.ghgjg"), null, null, null);
    }

    public static void a(View view) {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static Intent a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return Build.VERSION.SDK_INT < 33 ? (Intent) ReflectHelper.invokeInstanceMethod(MobSDK.getContext(), com.mob.commons.a.l.a("016GekOg.fkejgj(jgGekhkFgdg!ejee6gIek"), new Object[]{broadcastReceiver, intentFilter}, new Class[]{BroadcastReceiver.class, IntentFilter.class}, null) : (Intent) ReflectHelper.invokeInstanceMethod(MobSDK.getContext(), com.mob.commons.a.l.a("016=ek=gCfkejgjAjg%ekhk,gdg?ejeeMg)ek"), new Object[]{broadcastReceiver, intentFilter, 4}, new Class[]{BroadcastReceiver.class, IntentFilter.class, Integer.TYPE}, null);
    }

    public static void a(BroadcastReceiver broadcastReceiver) {
        ReflectHelper.invokeInstanceMethod(MobSDK.getContext(), com.mob.commons.a.l.a("018FehCf_ek[g!fkejgj9jgNekhkSgdg,ejee^g0ek"), new Object[]{broadcastReceiver}, new Class[]{BroadcastReceiver.class}, null);
    }

    public static boolean a(long j, long j2) {
        if (j <= 0 || j2 <= 0) {
            return false;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            return simpleDateFormat.format(new Date(j)).equals(simpleDateFormat.format(new Date(j2)));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return false;
        }
    }

    public static String a(String str, int i) {
        int i2;
        int i3 = 0;
        int i4 = 3;
        if (str.startsWith(RobotMsgType.WELCOME)) {
            i2 = Integer.parseInt(str.substring(2, 3));
        } else if (str.startsWith("0")) {
            i2 = Integer.parseInt(str.substring(1, 3));
        } else {
            i2 = Integer.parseInt(str.substring(0, 3));
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[i2];
        boolean z = true;
        while (i4 < charArray.length) {
            char c2 = charArray[i4];
            if (c2 < 'a') {
                z = !z;
            } else {
                if (z) {
                    iArr[i3] = c2 - i;
                } else {
                    int i5 = (c2 - i) * 10;
                    iArr[i3] = i5;
                    i4++;
                    iArr[i3] = i5 + (charArray[i4] - i);
                }
                int i6 = iArr[i3];
                i3++;
            }
            i4++;
        }
        return c.a(iArr);
    }
}
