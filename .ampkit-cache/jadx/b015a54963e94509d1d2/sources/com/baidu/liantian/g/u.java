package com.baidu.liantian.g;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f3975a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static u f3976c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3977b;
    private com.baidu.liantian.g d;

    private u(Context context) {
        this.f3977b = context;
        this.d = new com.baidu.liantian.g(context);
        f3975a = a();
    }

    public static u a(Context context) {
        synchronized (u.class) {
            if (f3976c == null) {
                f3976c = new u(context);
            }
        }
        return f3976c;
    }

    private t d() {
        synchronized (u.class) {
            try {
                t tVarF = f();
                t tVarG = g();
                t tVarE = e();
                t tVarA = a(new File(this.f3977b.getFilesDir() + File.separator + "libtdidv2.so"));
                if (tVarF != null && !TextUtils.isEmpty(tVarF.f3973a)) {
                    return tVarF;
                }
                if (tVarG != null && !TextUtils.isEmpty(tVarG.f3973a)) {
                    return tVarG;
                }
                if (tVarE != null && !TextUtils.isEmpty(tVarE.f3973a)) {
                    return tVarE;
                }
                if (tVarA != null) {
                    if (!TextUtils.isEmpty(tVarA.f3973a)) {
                        return tVarA;
                    }
                }
            } catch (Throwable unused) {
                e.a();
            }
            return null;
        }
    }

    private t e() {
        try {
            String string = this.d.f3942a.getString("t_d_i_dv2", "");
            long j = this.d.f3942a.getLong("t_d_i_d_tv2", 0L);
            t tVar = new t();
            tVar.f3973a = string;
            tVar.f3974b = j;
            return tVar;
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    private t f() {
        try {
            String string = Settings.System.getString(this.f3977b.getContentResolver(), "setting_tdidv2");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(string, 0);
            byte[] bArr = new byte[bArrDecode.length];
            for (int i = 0; i < bArrDecode.length; i++) {
                bArr[i] = (byte) (bArrDecode[i] ^ 2);
            }
            return b(new String(bArr));
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    private static t g() {
        String string;
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                FileReader fileReader = new FileReader(new File(Environment.getExternalStorageDirectory(), "backups/.tdidv2"));
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                bufferedReader.close();
                fileReader.close();
                string = sb.toString();
            } else {
                string = null;
            }
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(string, 0);
            byte[] bArr = new byte[bArrDecode.length];
            for (int i = 0; i < bArrDecode.length; i++) {
                bArr[i] = (byte) (bArrDecode[i] ^ 2);
            }
            return b(new String(bArr));
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    public final synchronized String b() {
        ByteBuffer byteBufferAllocate;
        try {
            com.baidu.liantian.j.a.a().a(this.f3977b, null);
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(78);
            byte[] bArrA = v.a(this.f3977b);
            byteBufferAllocate2.put(bArrA);
            String[] strArrG = e.g(this.f3977b);
            String str = (strArrG == null || strArrG.length != 2 || TextUtils.isEmpty(strArrG[0]) || TextUtils.isEmpty(strArrG[1])) ? "0" : strArrG[0];
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            byte[] bArrA2 = v.a(Integer.toHexString((int) f.a(str)));
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(4);
            try {
                String hexString = Integer.toHexString(iCurrentTimeMillis);
                if (hexString.length() < 8) {
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i = 0; i < 8 - hexString.length(); i++) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(hexString);
                    hexString = stringBuffer.toString();
                }
                byteBufferAllocate3.put(v.a(hexString));
            } catch (Throwable unused) {
                e.a();
            }
            byte[] bArrArray = byteBufferAllocate3.array();
            byteBufferAllocate2.put(bArrA2);
            byteBufferAllocate2.put(bArrArray);
            byteBufferAllocate2.put(bArrA2);
            byteBufferAllocate2.put(bArrArray);
            byteBufferAllocate2.put(new byte[]{1});
            byteBufferAllocate2.put(new byte[]{1});
            byteBufferAllocate2.put(v.a(0));
            byte[] bArrA3 = v.a(Integer.MAX_VALUE);
            byteBufferAllocate2.put(bArrA3);
            byteBufferAllocate2.put(bArrArray);
            ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(44);
            byteBufferAllocate4.put(bArrA).put(bArrA3).put(bArrA2).put(bArrArray);
            byte[] bArr = new byte[16];
            System.arraycopy(q.a(byteBufferAllocate4.array()).getBytes(), 0, bArr, 0, 16);
            byteBufferAllocate2.put(bArr);
            byte[] bArrB = a.b(f3975a.getBytes(), byteBufferAllocate2.array());
            int length = bArrB.length - 4;
            byte[] bArr2 = new byte[length];
            int iB = this.d.b();
            byte[] bArrA4 = v.a(iB);
            bArr2[0] = (byte) (iB % 128);
            for (int i2 = 1; i2 < length; i2++) {
                bArr2[i2] = (byte) (((bArr2[i2 - 1] * 5) + 7) % 128);
            }
            ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate(length + 4);
            byteBufferAllocate5.put(bArr2).put(bArrA4);
            byte[] bArrArray2 = byteBufferAllocate5.array();
            int length2 = bArrB.length;
            byte[] bArr3 = new byte[length2];
            for (int i3 = 0; i3 < bArrB.length; i3++) {
                bArr3[i3] = (byte) (bArrB[i3] ^ bArrArray2[i3]);
            }
            byteBufferAllocate = ByteBuffer.allocate(length2 + 4 + 4);
            byteBufferAllocate.put(bArr3);
            byteBufferAllocate.put(bArrA4);
            byte[] bArrA5 = new byte[4];
            try {
                bArrA5 = v.a(Integer.parseInt(str));
            } catch (Throwable unused2) {
                e.a();
            }
            byteBufferAllocate.put(bArrA5);
        } catch (Throwable unused3) {
            e.a();
            return "";
        }
        return new String(Base64.encode(byteBufferAllocate.array(), 11));
    }

    public final synchronized String c() {
        String str;
        ApplicationInfo applicationInfo;
        t tVarA;
        str = "";
        try {
            t tVarD = d();
            if (tVarD == null || TextUtils.isEmpty(tVarD.f3973a)) {
                Iterator<ResolveInfo> it = this.f3977b.getPackageManager().queryIntentServices(new Intent("com.baidu.action.SOFIRE.VIEW"), 0).iterator();
                while (true) {
                    if (it.hasNext()) {
                        ServiceInfo serviceInfo = it.next().serviceInfo;
                        if (serviceInfo != null && (applicationInfo = serviceInfo.applicationInfo) != null) {
                            File file = new File(new File(applicationInfo.dataDir + File.separator + "files"), "libtdidv2.so");
                            if (file.exists() && (tVarA = a(file)) != null) {
                                str = tVarA.f3973a;
                                if (!TextUtils.isEmpty(str)) {
                                    a(str);
                                    break;
                                }
                            }
                        }
                    }
                }
            } else {
                str = tVarD.f3973a;
            }
            break;
        } catch (Throwable unused) {
            e.a();
        }
        return str;
    }

    public static String a() {
        try {
            byte[] bytes = "Pnu1RZ`M22vl6bg0".getBytes();
            byte[] bArr = new byte[bytes.length];
            int i = 0;
            for (byte b2 : bytes) {
                bArr[i] = (byte) (b2 ^ 3);
                i++;
            }
            return new String(bArr);
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ca, code lost:
    
        if (r8 != null) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str) {
        FileChannel channel;
        FileOutputStream fileOutputStream;
        synchronized (u.class) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strA = a(str, "", 1);
                try {
                    if (!TextUtils.isEmpty(strA)) {
                        com.baidu.liantian.g gVar = this.d;
                        gVar.f3943b.putString("t_d_i_dv2", strA);
                        gVar.f3943b.commit();
                        com.baidu.liantian.g gVar2 = this.d;
                        gVar2.f3943b.putLong("t_d_i_d_tv2", jCurrentTimeMillis);
                        gVar2.f3943b.commit();
                    }
                } catch (Throwable unused) {
                    e.a();
                }
                String strA2 = a(strA, "", 2);
                if (!TextUtils.isEmpty(strA2)) {
                    byte[] bytes = b(strA2, jCurrentTimeMillis).getBytes();
                    byte[] bArr = new byte[bytes.length];
                    for (int i = 0; i < bytes.length; i++) {
                        bArr[i] = (byte) (bytes[i] ^ 2);
                    }
                    byte[] bArrEncode = Base64.encode(bArr, 0);
                    if (Build.VERSION.SDK_INT <= 28 && bArrEncode != null) {
                        FileLock fileLockTryLock = null;
                        try {
                            try {
                                File file = new File(Environment.getExternalStorageDirectory(), "backups/.tdidv2");
                                File parentFile = file.getParentFile();
                                if (!parentFile.exists()) {
                                    parentFile.mkdir();
                                }
                                if (!file.exists()) {
                                    file.createNewFile();
                                }
                                fileOutputStream = new FileOutputStream(file);
                                try {
                                    channel = fileOutputStream.getChannel();
                                } catch (Throwable unused2) {
                                    channel = null;
                                }
                            } catch (Throwable unused3) {
                                e.a();
                            }
                        } catch (Throwable unused4) {
                            channel = null;
                            fileOutputStream = null;
                        }
                        try {
                            fileLockTryLock = channel.tryLock();
                            if (fileLockTryLock != null && fileLockTryLock.isValid()) {
                                fileOutputStream.write(bArrEncode);
                            }
                            if (fileLockTryLock != null) {
                                fileLockTryLock.release();
                            }
                            channel.close();
                        } catch (Throwable unused5) {
                            try {
                                e.a();
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.release();
                                }
                                if (channel != null) {
                                    channel.close();
                                }
                            } finally {
                                if (fileLockTryLock != null) {
                                    try {
                                    } catch (Throwable unused6) {
                                    }
                                }
                            }
                        }
                        fileOutputStream.close();
                    }
                }
                String strA3 = a(strA2, "", 3);
                try {
                    if (!TextUtils.isEmpty(strA3)) {
                        byte[] bytes2 = b(strA3, jCurrentTimeMillis).getBytes();
                        byte[] bArr2 = new byte[bytes2.length];
                        for (int i2 = 0; i2 < bytes2.length; i2++) {
                            bArr2[i2] = (byte) (bytes2[i2] ^ 2);
                        }
                        byte[] bArrEncode2 = Base64.encode(bArr2, 0);
                        if (s.a(this.f3977b, new String[]{"android.permission.WRITE_SETTINGS"})) {
                            Settings.System.putString(this.f3977b.getContentResolver(), "setting_tdidv2", new String(bArrEncode2));
                        }
                    }
                } catch (Throwable unused7) {
                    e.a();
                }
                a(a(strA3, "", 7), jCurrentTimeMillis);
            } catch (Throwable unused8) {
                e.a();
            }
        }
    }

    private static byte[] c(String str) {
        try {
            byte[] bArrDecode = Base64.decode(str, 8);
            byte[] bArr = new byte[4];
            int length = (bArrDecode.length - 4) - 4;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArrDecode, (bArrDecode.length - 4) - 4, bArr, 0, 4);
            System.arraycopy(bArrDecode, 0, bArr2, 0, (bArrDecode.length - 4) - 4);
            int length2 = (bArrDecode.length - 8) - 4;
            byte[] bArr3 = new byte[length2];
            int i = 0;
            for (int i2 = 0; i2 < 4; i2++) {
                i += (bArr[i2] & 255) << ((3 - i2) * 8);
            }
            bArr3[0] = (byte) (i % 128);
            for (int i3 = 1; i3 < length2; i3++) {
                bArr3[i3] = (byte) (((bArr3[i3 - 1] * 5) + 7) % 128);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2 + 4);
            byteBufferAllocate.put(bArr3).put(bArr);
            byte[] bArrArray = byteBufferAllocate.array();
            byte[] bArr4 = new byte[length];
            for (int i4 = 0; i4 < length; i4++) {
                bArr4[i4] = (byte) (bArr2[i4] ^ bArrArray[i4]);
            }
            return a.a(f3975a.getBytes(), bArr4, false);
        } catch (Throwable unused) {
            e.a();
            return new byte[0];
        }
    }

    private static t b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("tdid");
            long jOptLong = jSONObject.optLong("time");
            t tVar = new t();
            tVar.f3973a = strOptString;
            tVar.f3974b = jOptLong;
            return tVar;
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    private static String b(String str, long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tdid", str);
            jSONObject.put("time", j);
            return jSONObject.toString();
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    private static t a(File file) {
        try {
            if (!file.exists()) {
                return null;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
            bufferedReader.close();
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(string, 0);
            byte[] bArr = new byte[bArrDecode.length];
            for (int i = 0; i < bArrDecode.length; i++) {
                bArr[i] = (byte) (bArrDecode[i] ^ 2);
            }
            return b(new String(bArr));
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    private void a(String str, long j) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            byte[] bytes = b(str, j).getBytes();
            byte[] bArr = new byte[bytes.length];
            for (int i = 0; i < bytes.length; i++) {
                bArr[i] = (byte) (bytes[i] ^ 2);
            }
            byte[] bArrEncode = Base64.encode(bArr, 0);
            FileOutputStream fileOutputStreamOpenFileOutput = this.f3977b.openFileOutput("libtdidv2.so", 1);
            fileOutputStreamOpenFileOutput.write(bArrEncode);
            fileOutputStreamOpenFileOutput.close();
        } catch (Throwable unused) {
            e.a();
        }
    }

    private String a(String str, String str2, int i) {
        try {
            byte[] bArrC = c(str);
            TextUtils.isEmpty(str2);
            if (i > 0) {
                System.arraycopy(new byte[]{(byte) i}, 0, bArrC, 48, 1);
            }
            byte[] bArrB = a.b(f3975a.getBytes(), bArrC);
            int length = bArrB.length - 4;
            byte[] bArr = new byte[length];
            int iB = this.d.b();
            byte[] bArrA = v.a(iB);
            bArr[0] = (byte) (iB % 128);
            for (int i2 = 1; i2 < length; i2++) {
                bArr[i2] = (byte) (((bArr[i2 - 1] * 5) + 7) % 128);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 4);
            byteBufferAllocate.put(bArr).put(bArrA);
            byte[] bArrArray = byteBufferAllocate.array();
            int length2 = bArrB.length;
            byte[] bArr2 = new byte[length2];
            for (int i3 = 0; i3 < bArrB.length; i3++) {
                bArr2[i3] = (byte) (bArrB[i3] ^ bArrArray[i3]);
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(length2 + 4 + 4);
            byteBufferAllocate2.put(bArr2);
            byteBufferAllocate2.put(bArrA);
            byte[] bArrA2 = new byte[4];
            try {
                String[] strArrG = e.g(this.f3977b);
                bArrA2 = v.a(Integer.parseInt((strArrG == null || strArrG.length != 2 || TextUtils.isEmpty(strArrG[0]) || TextUtils.isEmpty(strArrG[1])) ? "0" : strArrG[0]));
            } catch (Throwable unused) {
                e.a();
            }
            byteBufferAllocate2.put(bArrA2);
            return new String(Base64.encode(byteBufferAllocate2.array(), 11));
        } catch (Throwable unused2) {
            e.a();
            return str;
        }
    }
}
