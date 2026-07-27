package com.baidu.sec.privacy.f;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.facebook.stetho.dumpapp.Framer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.ei;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f6142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PublicKey f6144c;

    public class a implements Comparator<c> {
        public a(d dVar) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            int i = cVar2.f6147c - cVar.f6147c;
            if (i != 0) {
                return i;
            }
            boolean z = cVar.f6146b;
            if (z && cVar2.f6146b) {
                return 0;
            }
            if (z) {
                return -1;
            }
            if (cVar2.f6146b) {
                return 1;
            }
            return i;
        }
    }

    public static class b {
        public static byte[] a(byte[] bArr) {
            return a(bArr, bArr.length);
        }

        public static byte[] a(byte[] bArr, int i) {
            byte b2;
            int i2;
            int i3 = (i / 4) * 3;
            if (i3 == 0) {
                return new byte[0];
            }
            byte[] bArr2 = new byte[i3];
            int i4 = i;
            int i5 = 0;
            while (true) {
                byte b3 = bArr[i4 - 1];
                b2 = 10;
                if (b3 != 10 && b3 != 13 && b3 != 32 && b3 != 9) {
                    if (b3 != 61) {
                        break;
                    }
                    i5++;
                }
                i4--;
            }
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i6 < i4) {
                byte b4 = bArr[i6];
                if (b4 != b2 && b4 != 13 && b4 != 32 && b4 != 9) {
                    if (b4 >= 65 && b4 <= 90) {
                        i2 = b4 - 65;
                    } else if (b4 >= 97 && b4 <= 122) {
                        i2 = b4 - 71;
                    } else if (b4 >= 48 && b4 <= 57) {
                        i2 = b4 + 4;
                    } else if (b4 == 43) {
                        i2 = 62;
                    } else {
                        if (b4 != 47) {
                            return null;
                        }
                        i2 = 63;
                    }
                    i8 = ((byte) i2) | (i8 << 6);
                    if (i9 % 4 == 3) {
                        int i10 = i7 + 1;
                        bArr2[i7] = (byte) ((16711680 & i8) >> 16);
                        int i11 = i10 + 1;
                        bArr2[i10] = (byte) ((65280 & i8) >> 8);
                        bArr2[i11] = (byte) (i8 & 255);
                        i7 = i11 + 1;
                    }
                    i9++;
                }
                i6++;
                b2 = 10;
            }
            if (i5 > 0) {
                int i12 = i8 << (i5 * 6);
                int i13 = i7 + 1;
                bArr2[i7] = (byte) ((i12 & 16711680) >> 16);
                if (i5 == 1) {
                    i7 = i13 + 1;
                    bArr2[i13] = (byte) ((i12 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
                } else {
                    i7 = i13;
                }
            }
            byte[] bArr3 = new byte[i7];
            System.arraycopy(bArr2, 0, bArr3, 0, i7);
            return bArr3;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ApplicationInfo f6145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6147c;
        public boolean d;

        public /* synthetic */ c(a aVar) {
            this();
        }

        public c() {
            this.f6147c = 0;
            this.d = false;
            this.f6146b = false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.f.d$d, reason: collision with other inner class name */
    public static class C0124d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f6148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f6149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6150c = 0;

        public static boolean a(int i) {
            return i >= 14;
        }

        public static boolean b(String str) {
            return TextUtils.isEmpty(str);
        }

        public boolean c() {
            return b(this.f6149b);
        }

        public static C0124d a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                String str2 = "0";
                String strOptString = "0";
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!d.d("ZGV2aWNlaWQ=").equals(next) && !d.d("dmVy").equals(next)) {
                        strOptString = jSONObject.optString(next, "0");
                    }
                }
                String string = jSONObject.getString(d.d("ZGV2aWNlaWQ="));
                jSONObject.getInt(d.d("dmVy"));
                int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
                if (!TextUtils.isEmpty(string)) {
                    C0124d c0124d = new C0124d();
                    c0124d.f6148a = string;
                    c0124d.f6150c = length;
                    if (length >= 14) {
                        return c0124d;
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        str2 = strOptString;
                    }
                    c0124d.f6149b = str2;
                    return c0124d;
                }
            } catch (Exception e) {
                com.baidu.sec.privacy.f.c.a(e);
            }
            return null;
        }

        public boolean b() {
            return a(this.f6150c);
        }

        public static C0124d b(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            C0124d c0124d = new C0124d();
            c0124d.f6148a = str;
            int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
            c0124d.f6150c = length;
            if (length >= 14) {
                return c0124d;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            c0124d.f6149b = str2;
            return c0124d;
        }

        public String a() {
            String str = this.f6149b;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.f6148a + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str;
        }
    }

    public static final class e {
        public static byte[] a() {
            return new byte[]{48, -126, 3, 99, 48, -126, 2, 75, -96, 3, 2, 1, 2, 2, 4, 106, -93, Framer.EXIT_FRAME_PREFIX, 122, 48, ei.k, 6, 9, 42, -122, 72, -122, -9, ei.k, 1, 1, 11, 5, 0, 48, 97, Framer.STDOUT_FRAME_PREFIX, 11, 48, 9, 6, 3, 85, 4, 6, 19, 2, 99, 110, Framer.STDOUT_FRAME_PREFIX, 16, 48, ei.l, 6, 3, 85, 4, 8, 19, 7, 98, 101, 105, 106, 105, 110, 103, Framer.STDOUT_FRAME_PREFIX, 16, 48, ei.l, 6, 3, 85, 4, 7, 19, 7, 104, 97, 105, 100, 105, 97, 110, Framer.STDOUT_FRAME_PREFIX, ei.l, 48, 12, 6, 3, 85, 4, 10, 19, 5, 98, 97, 105, 100, 117, Framer.STDOUT_FRAME_PREFIX, ei.l, 48, 12, 6, 3, 85, 4, 11, 19, 5, 98, 97, 105, 100, 117, Framer.STDOUT_FRAME_PREFIX, ei.l, 48, 12, 6, 3, 85, 4, 3, 19, 5, 98, 97, 105, 100, 117, 48, 32, 23, ei.k, Framer.STDOUT_FRAME_PREFIX, 53, Framer.STDOUT_FRAME_PREFIX, 48, Framer.STDERR_FRAME_PREFIX, Framer.STDOUT_FRAME_PREFIX, 48, 52, 51, 54, 51, 55, 90, 24, ei.m, Framer.STDERR_FRAME_PREFIX, 48, 55, 48, 48, 55, Framer.STDERR_FRAME_PREFIX, 52, 48, 52, 51, 54, 51, 55, 90, 48, 97, Framer.STDOUT_FRAME_PREFIX, 11, 48, 9, 6, 3, 85, 4, 6, 19, 2, 99, 110, Framer.STDOUT_FRAME_PREFIX, 16, 48, ei.l, 6, 3, 85, 4, 8, 19, 7, 98, 101, 105, 106, 105, 110, 103, Framer.STDOUT_FRAME_PREFIX, 16, 48, ei.l, 6, 3, 85, 4, 7, 19, 7, 104, 97, 105, 100, 105, 97, 110, Framer.STDOUT_FRAME_PREFIX, ei.l, 48, 12, 6, 3, 85, 4, 10, 19, 5, 98, 97, 105, 100, 117, Framer.STDOUT_FRAME_PREFIX, ei.l, 48, 12, 6, 3, 85, 4, 11, 19, 5, 98, 97, 105, 100, 117, Framer.STDOUT_FRAME_PREFIX, ei.l, 48, 12, 6, 3, 85, 4, 3, 19, 5, 98, 97, 105, 100, 117, 48, -126, 1, 34, 48, ei.k, 6, 9, 42, -122, 72, -122, -9, ei.k, 1, 1, 1, 5, 0, 3, -126, 1, ei.m, 0, 48, -126, 1, 10, 2, -126, 1, 1, 0, -86, -91, -2, -41, 127, 37, -25, -33, 93, 51, -73, 32, -81, 61, 108, 37, 126, ei.l, -125, 125, -55, -29, 34, -60, 84, -67, -46, 125, -93, -67, -27, 97, 54, 35, 0, -6, 83, 67, -116, 43, -24, 26, 88, -5, Framer.ENTER_FRAME_PREFIX, 27, -105, Framer.STDOUT_FRAME_PREFIX, 76, -70, -32, 105, -48, 67, 69, 102, -111, -81, 93, -103, -18, 17, 55, 81, -34, -80, -76, -13, -84, 6, 91, 10, 48, -56, -1, Framer.STDIN_FRAME_PREFIX, 9, 23, 34, 6, 103, 35, -51, 29, 70, -19, -51, 20, -39, -43, -97, 75, 23, -124, -101, -71, -75, -107, -88, -13, -71, 80, 90, -76, -119, 51, -80, 118, -128, -12, -108, 98, -29, -27, 60, -119, -74, 110, 61, 51, -22, 53, 66, -99, -45, -25, 111, -121, 25, -72, 127, 3, 51, -100, 57, -90, 116, -59, -117, 74, -71, 121, 59, 19, -8, -109, Framer.ENTER_FRAME_PREFIX, -14, 76, -105, -127, -23, 5, 99, -82, 22, -99, 51, 78, -26, 77, -52, -29, 121, 42, -76, 20, 2, 116, 111, -76, 2, -78, -90, -54, 81, 115, 82, Framer.STDERR_FRAME_PREFIX, 124, -83, 96, 20, -40, -118, 105, 90, -70, Framer.EXIT_FRAME_PREFIX, -33, -110, 12, -15, 38, 34, -125, -116, 69, -54, -103, -109, -124, 26, 94, -89, -98, -11, -66, 89, 48, -68, -51, 107, -60, 12, 114, -71, 119, Framer.STDOUT_FRAME_PREFIX, -31, -65, 113, -99, 3, -90, 79, -88, -38, -87, -25, -38, 41, 110, -25, 29, Framer.STDOUT_FRAME_PREFIX, 124, -76, -91, 77, -11, -90, 114, -63, 118, -22, -5, -124, 19, 22, -74, -75, 78, 28, 47, -69, 2, 3, 1, 0, 1, -93, Framer.ENTER_FRAME_PREFIX, 48, 31, 48, 29, 6, 3, 85, 29, ei.l, 4, 22, 4, 20, -41, -108, Framer.ENTER_FRAME_PREFIX, -126, -103, 35, 115, -83, 99, 110, -39, 110, -125, -118, -69, 87, -103, 30, 12, -53, 48, ei.k, 6, 9, 42, -122, 72, -122, -9, ei.k, 1, 1, 11, 5, 0, 3, -126, 1, 1, 0, 0, -117, 0, -28, 51, 26, -4, -15, 86, 127, ei.l, -101, -48, 121, 115, -53, -72, -22, 4, -83, Framer.STDOUT_FRAME_PREFIX, 106, -15, -44, -116, -105, 19, 65, -32, 65, 92, 21, 51, 61, -21, -74, 71, 91, 64, 75, -72, -48, 102, 17, -120, -23, -68, 51, 23, -104, 107, 65, -30, 109, -6, 46, -44, -46, -73, -54, -55, 63, 77, -54, -11, -51, 27, -1, 114, 86, -80, 28, -89, 29, -20, Framer.STDOUT_FRAME_PREFIX, -8, 57, -7, -30, 61, -108, -6, -60, 113, Framer.STDIN_FRAME_PREFIX, -32, -93, 19, -62, -89, 106, 91, 96, -48, 90, -59, 46, 104, 111, -88, 51, -39, 40, -36, -113, 86, -92, 25, 30, 94, -13, -15, -57, 59, -21, -111, 104, -50, -3, -121, -90, -43, 61, 105, -3, 57, 69, 51, -3, -31, 105, -12, 19, 77, -82, -120, 121, 108, -63, -126, 46, -43, ei.l, -56, 21, 47, 63, -104, -7, 113, 57, 100, -9, -12, -101, 107, -77, -64, 91, -104, -61, 0, -7, -72, -19, 75, 12, 111, 127, -115, -46, -99, -111, -93, -67, -42, -66, 32, 81, 70, 109, -57, 10, 19, -49, -44, 59, 21, 31, -61, -59, 83, -14, 43, 73, -88, Framer.EXIT_FRAME_PREFIX, -58, -46, 46, 66, 41, -2, -70, -6, -42, 103, 8, 4, 89, 110, -122, 68, -86, 62, -68, ei.k, -117, 35, -52, -6, 106, -91, 91, -62, -56, -26, -41, -109, 68, -102, -43, -29, 113, 43, -126, -127, 122, -47, -30, -96, -2, 78, 44, -92, -38, -124, -102, 73, -105, -66, 5, -85, -7, 56};
        }
    }

    public static final class f {
        public static byte[] a(byte[] bArr) {
            try {
                return MessageDigest.getInstance("SHA-1").digest(bArr);
            } catch (Exception e) {
                d.b(e);
                return new byte[0];
            }
        }
    }

    static {
        new String(b.a(new byte[]{77, 122, 65, 121, 77, 84, 73, Framer.EXIT_FRAME_PREFIX, 77, 68, 73, 61}));
        new String(b.a(new byte[]{90, 71, 108, 106, 100, 87, 82, 112, 89, 87, 73, 61}));
    }

    public d(Context context) throws Throwable {
        this.f6143b = context.getApplicationContext();
        c();
    }

    public static String b(Context context) {
        C0124d c0124dA = a(context);
        return c0124dA != null ? c0124dA.a() : "";
    }

    public static void b(Throwable th) {
    }

    public static String d(String str) {
        return new String(b.a(str.getBytes()));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            byte[] r2 = com.baidu.sec.privacy.f.d.e.a()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            java.lang.String r0 = "X.509"
            java.security.cert.CertificateFactory r0 = java.security.cert.CertificateFactory.getInstance(r0)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            java.security.cert.Certificate r0 = r0.generateCertificate(r1)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            java.security.PublicKey r0 = r0.getPublicKey()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r4.f6144c = r0     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r1.close()     // Catch: java.lang.Exception -> L31
            goto L35
        L1e:
            r0 = move-exception
            goto L3a
        L20:
            r0 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
            goto L28
        L25:
            r1 = move-exception
            goto L3d
        L27:
            r1 = move-exception
        L28:
            b(r1)     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L35
            r0.close()     // Catch: java.lang.Exception -> L31
            goto L35
        L31:
            r0 = move-exception
            b(r0)
        L35:
            return
        L36:
            r1 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
        L3a:
            r3 = r1
            r1 = r0
            r0 = r3
        L3d:
            if (r0 == 0) goto L47
            r0.close()     // Catch: java.lang.Exception -> L43
            goto L47
        L43:
            r0 = move-exception
            b(r0)
        L47:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.sec.privacy.f.d.c():void");
    }

    public final String e(String str) {
        return "0";
    }

    public final String f(String str) {
        try {
            return Settings.System.getString(this.f6143b.getContentResolver(), str);
        } catch (Exception e2) {
            b(e2);
            return null;
        }
    }

    public static String a(byte[] bArr) {
        if (bArr != null) {
            String str = "";
            for (byte b2 : bArr) {
                String hexString = Integer.toHexString(b2 & 255);
                str = hexString.length() == 1 ? str + "0" + hexString : str + hexString;
            }
            return str.toLowerCase();
        }
        throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
    }

    public final boolean b(String str) {
        return this.f6143b.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public final C0124d b() {
        return C0124d.b(f("com.baidu.deviceid"), f("bd_setting_i"));
    }

    public final String[] a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = a(f.a(signatureArr[i].toByteArray()));
        }
        return strArr;
    }

    public static byte[] a(byte[] bArr, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return "";
    }

    public final List<c> a(Intent intent, boolean z) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.f6143b.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString("galaxy_data");
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrA = b.a(string.getBytes("utf-8"));
                                JSONObject jSONObject = new JSONObject(new String(bArrA));
                                c cVar = new c(null);
                                cVar.f6147c = jSONObject.getInt(RemoteMessageConst.Notification.PRIORITY);
                                cVar.f6145a = resolveInfo.activityInfo.applicationInfo;
                                if (this.f6143b.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    cVar.f6146b = true;
                                }
                                if (z) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i = 0; i < length; i++) {
                                            strArr[i] = jSONArray.getString(i);
                                        }
                                        if (a(strArr, a(packageInfo.signatures))) {
                                            byte[] bArrA2 = a(b.a(string2.getBytes()), this.f6144c);
                                            if (bArrA2 != null && Arrays.equals(bArrA2, f.a(bArrA))) {
                                                cVar.d = true;
                                            }
                                        }
                                    }
                                }
                                arrayList.add(cVar);
                            }
                        }
                    } catch (Exception e2) {
                        b(e2);
                    }
                }
            }
        }
        Collections.sort(arrayList, new a(this));
        return arrayList;
    }

    public final boolean a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    public static String a(File file) throws Throwable {
        FileReader fileReader;
        char[] cArr;
        CharArrayWriter charArrayWriter;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    cArr = new char[8192];
                    charArrayWriter = new CharArrayWriter();
                } catch (Exception e2) {
                    e = e2;
                    b(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e3) {
                            b(e3);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileReader2 = fileReader;
            }
        } catch (Exception e4) {
            e = e4;
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        while (true) {
            int i = fileReader.read(cArr);
            if (i <= 0) {
                break;
            }
            charArrayWriter.write(cArr, 0, i);
            th = th;
            fileReader2 = fileReader;
            if (fileReader2 != null) {
                try {
                    fileReader2.close();
                } catch (Exception e5) {
                    b(e5);
                }
            }
            throw th;
        }
        String string = charArrayWriter.toString();
        try {
            fileReader.close();
        } catch (Exception e6) {
            b(e6);
        }
        return string;
    }

    public static C0124d a(Context context) {
        return new d(context).a();
    }

    public final C0124d a() {
        List<c> listA = a(new Intent("com.baidu.intent.action.GALAXY").setPackage(this.f6143b.getPackageName()), true);
        boolean z = false;
        if (listA == null || listA.size() == 0) {
            for (int i = 0; i < 3; i++) {
            }
        } else {
            boolean z2 = listA.get(0).d;
            if (!z2) {
                for (int i2 = 0; i2 < 3; i2++) {
                }
            }
            z = z2;
        }
        File file = new File(this.f6143b.getFilesDir(), "libcuid.so");
        C0124d c0124dA = file.exists() ? C0124d.a(c(a(file))) : null;
        if (c0124dA == null) {
            f6142a |= 16;
            List<c> listA2 = a(new Intent("com.baidu.intent.action.GALAXY"), z);
            if (listA2 != null) {
                File filesDir = this.f6143b.getFilesDir();
                String name = "files".equals(filesDir.getName()) ? "files" : filesDir.getName();
                for (c cVar : listA2) {
                    if (!cVar.f6146b) {
                        File file2 = new File(new File(cVar.f6145a.dataDir, name), "libcuid.so");
                        if (file2.exists() && (c0124dA = C0124d.a(c(a(file2)))) != null) {
                            break;
                        }
                    }
                }
            }
        }
        if (c0124dA == null) {
            c0124dA = C0124d.a(c(f("com.baidu.deviceid.v2")));
        }
        boolean zB = b("android.permission.READ_EXTERNAL_STORAGE");
        if (c0124dA == null && zB) {
            f6142a |= 2;
        }
        if (c0124dA == null) {
            f6142a |= 8;
            c0124dA = b();
        }
        if (c0124dA == null && zB) {
            f6142a |= 1;
            e("");
        }
        a(c0124dA);
        return c0124dA;
    }

    public final boolean a(C0124d c0124d) {
        if (c0124d == null) {
            return false;
        }
        if (c0124d.b()) {
            c0124d.f6149b = "O";
            return true;
        }
        if (!c0124d.c()) {
            return false;
        }
        c0124d.f6149b = "0";
        return true;
    }
}
