package defpackage;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.hihonor.push.sdk.h;
import com.hihonor.push.sdk.l;
import com.hihonor.push.sdk.z;
import com.litepal_n.crud.LitePalSupport;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class i55 {
    public static int a(Context context, vn4 vn4Var) {
        z zVar;
        if (!new File("system/framework/hipush.jar").exists()) {
            Log.i("HonorApiAvailability", "hipush.jar is not exit");
            return 8002008;
        }
        String str = vn4Var.f27164a;
        if (TextUtils.isEmpty(str)) {
            zVar = z.NOT_INSTALLED;
        } else {
            try {
                zVar = context.getPackageManager().getApplicationInfo(str, 0).enabled ? z.ENABLED : z.DISABLED;
            } catch (PackageManager.NameNotFoundException unused) {
                zVar = z.NOT_INSTALLED;
            }
        }
        if (z.NOT_INSTALLED.equals(zVar)) {
            Log.i("HonorApiAvailability", "push service is not installed");
            return 8002008;
        }
        if (z.DISABLED.equals(zVar)) {
            Log.i("HonorApiAvailability", "push service is disabled");
            return 8002007;
        }
        if (!TextUtils.equals(str, "android") || TextUtils.isEmpty(vn4Var.f27165b)) {
            return 8002006;
        }
        l lVar = l.SUCCESS;
        return 0;
    }

    public static r63 b(Context context) throws h {
        String string;
        String strValueOf = null;
        try {
            Object obj = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get("com.hihonor.push.app_id");
            if (obj != null) {
                strValueOf = String.valueOf(obj);
            }
        } catch (PackageManager.NameNotFoundException e) {
            qa5.b("ConfigUtils", "getPushAppId", e);
        }
        if (TextUtils.isEmpty(strValueOf)) {
            qa5.a("checkPushConfig Parameter is missing");
            throw l.ERROR_NO_APPID.a();
        }
        String strE = e(context, context.getPackageName());
        if (TextUtils.isEmpty(strE)) {
            qa5.a("checkPushConfig Parameter is missing.");
            throw l.ERROR_CERT_FINGERPRINT_EMPTY.a();
        }
        r63 r63Var = new r63();
        r63Var.setPackageName(context.getPackageName());
        r63Var.setAppId(strValueOf);
        r63Var.setCertificateFingerprint(strE);
        mb5 mb5Var = mb5.f24159b;
        r63Var.setPushToken(mb5Var.c(context));
        synchronized (mb5Var) {
            mb5Var.a(context);
            SharedPreferences sharedPreferences = mb5.f24158a.f23717a;
            string = sharedPreferences != null ? sharedPreferences.getString("key_aaid", "") : "";
            if (TextUtils.isEmpty(string)) {
                string = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                mb5.f24158a.b("key_aaid", string);
            }
        }
        r63Var.setAAID(string);
        r63Var.setSdkVersion(80012307);
        return r63Var;
    }

    public static Bundle c(ey4 ey4Var, Bundle bundle) {
        if (ey4Var != null) {
            for (Class<?> superclass = ey4Var.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (field.isAnnotationPresent(q65.class)) {
                        try {
                            boolean zIsAccessible = field.isAccessible();
                            field.setAccessible(true);
                            l(field.getName(), field.get(ey4Var), bundle);
                            field.setAccessible(zIsAccessible);
                        } catch (IllegalAccessException | IllegalArgumentException unused) {
                            Log.e("MessageCodec", "encode, get value of the field exception, field name: " + field.getName());
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static ey4 d(Bundle bundle, ey4 ey4Var) {
        if (bundle != null && ey4Var != null) {
            bundle.setClassLoader(ey4Var.getClass().getClassLoader());
            for (Class<?> superclass = ey4Var.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (field.isAnnotationPresent(q65.class)) {
                        try {
                            j(ey4Var, field, bundle);
                        } catch (IllegalAccessException | IllegalArgumentException unused) {
                            Log.e("MessageCodec", "decode, set value of the field exception, field name:" + field.getName());
                        }
                    }
                }
            }
        }
        return ey4Var;
    }

    public static String e(Context context, String str) {
        Signature[] apkContentsSigners;
        String string;
        String str2;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
            if (packageInfo != null) {
                apkContentsSigners = packageInfo.signatures;
            } else {
                Log.e("ConfigUtils", "Package Info is null");
                apkContentsSigners = null;
            }
            if (apkContentsSigners == null) {
                try {
                    if (Build.VERSION.SDK_INT < 30) {
                        apkContentsSigners = null;
                    } else {
                        PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 134217728);
                        if (packageInfo2 != null) {
                            SigningInfo signingInfo = packageInfo2.signingInfo;
                            if (signingInfo != null) {
                                apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                            } else {
                                str2 = "Package signingInfo is null";
                            }
                        } else {
                            str2 = "Package info is null";
                        }
                        Log.e("ConfigUtils", str2);
                        apkContentsSigners = null;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    e = e;
                    qa5.b("ConfigUtils", "getCertFingerprint", e);
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            apkContentsSigners = null;
        }
        if (apkContentsSigners != null && apkContentsSigners.length > 0) {
            int length = apkContentsSigners.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                try {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(apkContentsSigners[i].toByteArray());
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : bArrDigest) {
                        String upperCase = Integer.toHexString(b2 & 255).toUpperCase(Locale.ENGLISH);
                        if (upperCase.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(upperCase);
                    }
                    string = sb.toString();
                } catch (NoSuchAlgorithmException e3) {
                    qa5.b("ConfigUtils", "signatureToString", e3);
                    string = null;
                }
                if (string != null) {
                    arrayList.add(string);
                    break;
                }
                i++;
            }
        } else {
            Log.e("ConfigUtils", "Package no signatures");
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (String) arrayList.get(0);
    }

    public static String f(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, LitePalSupport.AES);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                String strSubstring = str.substring(0, 24);
                String strSubstring2 = str.substring(24);
                if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring2)) {
                    cipher.init(2, secretKeySpec, new GCMParameterSpec(128, n(strSubstring)));
                    return new String(cipher.doFinal(n(strSubstring2)), StandardCharsets.UTF_8);
                }
            } catch (Exception e) {
                Log.e("AesGcm", "GCM decrypt data exception: " + e.getMessage());
            }
        }
        return "";
    }

    public static String g(byte[] bArr) {
        if (bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static List<Object> h(Type type, Bundle bundle) throws InstantiationException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            bundle = bundle.getBundle("_next_item_");
            if (bundle == null) {
                return arrayList;
            }
            Object objD = bundle.get("_value_");
            if (!objD.getClass().isPrimitive() && !(objD instanceof Serializable)) {
                if (objD instanceof Bundle) {
                    Bundle bundle2 = (Bundle) objD;
                    int i = bundle2.getInt("_packed_type_", -1);
                    if (i == 1) {
                        throw new InstantiationException("Nested List can not be supported");
                    }
                    if (i != 0) {
                        throw new InstantiationException("Unknown type can not be supported");
                    }
                    objD = d(bundle2, (ey4) ((Class) ((ParameterizedType) type).getActualTypeArguments()[0]).newInstance());
                } else {
                    continue;
                }
            }
            arrayList.add(objD);
        }
    }

    public static void i(Handler handler) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException("Must be called on the handler thread");
        }
    }

    public static void j(ey4 ey4Var, Field field, Bundle bundle) throws IllegalAccessException {
        String name = field.getName();
        Object objD = bundle.get(name);
        if (objD instanceof Bundle) {
            try {
                Bundle bundle2 = (Bundle) objD;
                int i = bundle2.getInt("_packed_type_", -1);
                if (i == 1) {
                    objD = h(field.getGenericType(), bundle2);
                } else if (i == 0) {
                    objD = d((Bundle) objD, (ey4) field.getType().newInstance());
                }
            } catch (Exception unused) {
                Log.e("MessageCodec", "decode, read value of the field exception, field name: " + name);
                objD = null;
            }
        }
        if (objD != null) {
            boolean zIsAccessible = field.isAccessible();
            field.setAccessible(true);
            field.set(ey4Var, objD);
            field.setAccessible(zIsAccessible);
        }
    }

    public static void k(Closeable closeable) {
        try {
            closeable.close();
        } catch (Exception e) {
            qa5.b("DeflateUtil", "close", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void l(String str, Object obj, Bundle bundle) {
        boolean z;
        if (obj == null) {
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            bundle.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Short) {
            bundle.putShort(str, ((Short) obj).shortValue());
        } else if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Float) {
            bundle.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else {
            if (!(obj instanceof Boolean)) {
                z = false;
                if (z) {
                    if (obj instanceof CharSequence) {
                        bundle.putCharSequence(str, (CharSequence) obj);
                        return;
                    }
                    if (obj instanceof Parcelable) {
                        bundle.putParcelable(str, (Parcelable) obj);
                        return;
                    }
                    if (obj instanceof byte[]) {
                        bundle.putByteArray(str, (byte[]) obj);
                        return;
                    }
                    if (obj instanceof List) {
                        Bundle bundle2 = null;
                        for (Object obj2 : (List) obj) {
                            if (bundle2 == null) {
                                bundle2 = new Bundle();
                                bundle.putBundle(str, bundle2);
                                bundle2.putInt("_packed_type_", 1);
                            }
                            Bundle bundle3 = new Bundle();
                            l("_value_", obj2, bundle3);
                            bundle2.putBundle("_next_item_", bundle3);
                            bundle2 = bundle3;
                        }
                        return;
                    }
                    if (obj instanceof Serializable) {
                        bundle.putSerializable(str, (Serializable) obj);
                        return;
                    }
                    if (!(obj instanceof ey4)) {
                        Log.e("MessageCodec", "cannot support type, " + str);
                        return;
                    }
                    Bundle bundleC = c((ey4) obj, new Bundle());
                    bundleC.putInt("_packed_type_", 0);
                    bundle.putBundle(str, bundleC);
                    return;
                }
                return;
            }
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
        }
        z = true;
        if (z) {
        }
    }

    public static byte[] m(int i) {
        SecureRandom instanceStrong;
        try {
            byte[] bArr = new byte[i];
            synchronized (i55.class) {
                try {
                    instanceStrong = SecureRandom.getInstance("NativePRNGNonBlocking");
                } catch (NoSuchAlgorithmException unused) {
                    Log.w("SecureRandomUtil", "platform not support secure random NativePRNGNonBlocking");
                    if (Build.VERSION.SDK_INT >= 26) {
                        try {
                            instanceStrong = SecureRandom.getInstanceStrong();
                        } catch (NoSuchAlgorithmException unused2) {
                            Log.w("SecureRandomUtil", "platform not support secure random strongAlgorithms");
                            instanceStrong = new SecureRandom();
                        }
                    }
                    instanceStrong = new SecureRandom();
                }
            }
            instanceStrong.nextBytes(bArr);
            return bArr;
        } catch (Exception unused3) {
            return new byte[0];
        }
    }

    public static byte[] n(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        try {
            byte[] bytes = upperCase.getBytes(StandardCharsets.UTF_8);
            for (int i = 0; i < length; i++) {
                StringBuilder sb = new StringBuilder();
                sb.append("0x");
                int i2 = i * 2;
                sb.append(new String(new byte[]{bytes[i2]}, StandardCharsets.UTF_8));
                bArr[i] = (byte) (((byte) (Byte.decode(sb.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i2 + 1]}, StandardCharsets.UTF_8)).byteValue());
            }
        } catch (NumberFormatException e) {
            Log.e("HexUtils", "hex string 2 byte array exception : " + e.getMessage());
        }
        return bArr;
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    public static vn4 o(Context context) {
        vn4 vn4Var = new vn4();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("android", "com.hihonor.android.pushagentproxy.HiPushService"));
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 128);
        if (listQueryIntentServices.size() > 0) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            if (it.hasNext()) {
                ResolveInfo next = it.next();
                String str = next.serviceInfo.applicationInfo.packageName;
                String strE = e(context, str);
                vn4Var.f27164a = str;
                vn4Var.f27166c = next.serviceInfo.name;
                vn4Var.f27165b = strE;
            }
        }
        return vn4Var;
    }

    public static String p(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            try {
                byte[] bArrM = m(12);
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, LitePalSupport.AES);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArrM));
                byte[] bArrDoFinal = cipher.doFinal(bytes);
                if (bArrDoFinal != null && bArrDoFinal.length != 0) {
                    return g(bArrM) + g(bArrDoFinal);
                }
            } catch (GeneralSecurityException e) {
                Log.e("AesGcm", "GCM encrypt data error" + e.getMessage());
            }
        }
        return "";
    }
}
