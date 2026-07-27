package com.mob.commons;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.MobRSA;
import com.mob.tools.utils.ResHelper;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f13311a = s.a("002Sfcgc");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f13312b = s.a("0056dldkOjie");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f13313c = s.a("005'dldkUjZdc!e");
    private static final String d = s.a("016Bhfhejfhlhihhikhdhjfh8d5ffXcKdcefdi");
    private static ac e;
    private String f;
    private Context g = MobSDK.getContext();
    private TreeMap<String, Object> h;

    private ac() {
    }

    public static ac a() {
        if (e == null) {
            synchronized (ac.class) {
                if (e == null) {
                    e = new ac();
                }
            }
        }
        return e;
    }

    private String d() {
        this.h = new TreeMap<>();
        String strA = null;
        try {
            String strE = e();
            boolean zA = a(f());
            if (TextUtils.isEmpty(strE)) {
                strA = a(this.h);
            } else {
                MobLog.getInstance().d("[%s] %s", f13311a, "tk status: " + zA);
                strA = !zA ? strE : a(this.h);
            }
            e.f = strA;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        return strA;
    }

    private String e() throws IOException {
        DataInputStream dataInputStream;
        FileInputStream fileInputStream;
        String utf;
        DataInputStream dataInputStream2 = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.g, f13312b);
            if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
                utf = null;
                fileInputStream = null;
            } else {
                fileInputStream = new FileInputStream(dataCacheFile);
                try {
                    dataInputStream = new DataInputStream(fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = null;
                }
                try {
                    utf = dataInputStream.readUTF();
                    dataInputStream2 = dataInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        MobLog.getInstance().d(th);
                        v.a(dataInputStream, fileInputStream);
                        return null;
                    } catch (Throwable th3) {
                        v.a(dataInputStream, fileInputStream);
                        throw th3;
                    }
                }
            }
            v.a(dataInputStream2, fileInputStream);
            return utf;
        } catch (Throwable th4) {
            th = th4;
            dataInputStream = null;
            fileInputStream = null;
        }
    }

    private HashMap<String, Object> f() {
        return a(d, ResHelper.readFromFileNoCompress(ResHelper.getDataCacheFile(this.g, f13313c)));
    }

    public String b() {
        if (TextUtils.isEmpty(this.f)) {
            synchronized (ac.class) {
                if (TextUtils.isEmpty(this.f)) {
                    return d();
                }
            }
        }
        return this.f;
    }

    public String c() {
        String str = this.f;
        return TextUtils.isEmpty(str) ? e() : str;
    }

    private boolean a(HashMap<String, Object> map) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final String[] strArr = new String[1];
        DH.requester(MobSDK.getContext()).getDeviceKey().request(new DH.DHResponder() { // from class: com.mob.commons.ac.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                strArr[0] = dHResponse.getDeviceKey();
                countDownLatch.countDown();
            }
        });
        try {
            this.h.put(s.a("007CefZdciOdkdjec"), DH.SyncMtd.getManufacturer());
            this.h.put(s.a("005$dfdkdcNfg"), DH.SyncMtd.getModel());
            this.h.put(s.a("006MfiecfiddMf,dj"), Integer.valueOf(DH.SyncMtd.getOSVersionInt()));
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
            String str = strArr[0];
            if (!TextUtils.isEmpty(str)) {
                this.h.put(s.a("0086dc5fCdddiFcfFeedc"), str);
            }
            this.h.put(s.a("004Gdcdgdidc"), e.a((MobProduct) null));
            String strMD5 = Data.MD5(new JSONObject(this.h).toString());
            TreeMap<String, Object> treeMap = new TreeMap<>();
            treeMap.put(s.a("010Vej!fefHdjYdg1hcdchi"), strMD5);
            b(treeMap);
            if (map == null || map.isEmpty() || !strMD5.equals((String) map.get(s.a("010JejRfef djLdg)hcdchi")))) {
                return true;
            }
            MobLog.getInstance().d("[%s] %s", f13311a, "No changes");
            return false;
        } catch (Throwable th) {
            MobLog.getInstance().e(th);
            return false;
        }
    }

    private void b(String str) {
        FileOutputStream fileOutputStream;
        DataOutputStream dataOutputStream = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.g, f13312b);
            if (dataCacheFile != null) {
                fileOutputStream = new FileOutputStream(dataCacheFile);
                try {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(fileOutputStream);
                    try {
                        dataOutputStream2.writeUTF(str);
                        dataOutputStream2.flush();
                        dataOutputStream = dataOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        dataOutputStream = dataOutputStream2;
                        try {
                            MobLog.getInstance().d(th);
                            v.a(dataOutputStream, fileOutputStream);
                            return;
                        } catch (Throwable th2) {
                            v.a(dataOutputStream, fileOutputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                fileOutputStream = null;
            }
            v.a(dataOutputStream, fileOutputStream);
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    private void b(TreeMap<String, Object> treeMap) {
        ResHelper.writeToFileNoCompress(ResHelper.getDataCacheFile(this.g, f13313c), a(d, treeMap));
    }

    private String a(TreeMap<String, Object> treeMap) {
        HashMap map;
        String str = null;
        if (!b.c() || treeMap == null || treeMap.isEmpty()) {
            return null;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put(s.a("007+ef%dciPdkdjec"), treeMap.get(s.a("007+ef%dciPdkdjec")));
            map2.put(s.a("005!dfdkdcAfg"), treeMap.get(s.a("005!dfdkdcAfg")));
            map2.put(s.a("006:fiecfidd=f?dj"), treeMap.get(s.a("006:fiecfidd=f?dj")));
            map2.put(s.a("008;dc1f7dddiPcf-eedc"), treeMap.get(s.a("008;dc1f7dddiPcf-eedc")));
            map2.put(s.a("0040dcdgdidc"), treeMap.get(s.a("0040dcdgdidc")));
            HashMap<String, Object> map3 = new HashMap<>();
            map3.put(s.a("006djj;ehBfFec"), u.a());
            map3.put("m", a(HashonHelper.fromHashMap(map2)));
            HashMap<String, String> map4 = new HashMap<>();
            map4.put(s.a("013=ekfi?f djhkeedc:feiLdi9i0ec"), aa.c());
            map4.put(s.a("004=dfdkdidc"), com.mob.tools.b.c.a(MobSDK.getContext()).d().ai());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 30000;
            HashMap mapFromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(i.a().a("gclg") + s.a("007lKdk(jfeGdidc"), map3, map4, networkTimeOut));
            if (!"200".equals(String.valueOf(mapFromJson.get(s.a("004cHdkdcLf")))) || (map = (HashMap) mapFromJson.get(s.a("004,dcQdid"))) == null) {
                return null;
            }
            String str2 = (String) map.get(s.a("005i>dkeh3fe"));
            try {
                e.f = str2;
                b(str2);
                return str2;
            } catch (Throwable th) {
                th = th;
                str = str2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        MobLog.getInstance().e(th);
        return str;
    }

    private String a(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        DataOutputStream dataOutputStream;
        byte[] bArrC = v.c();
        Closeable closeable = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(gZIPOutputStream);
                    try {
                        bufferedOutputStream.write(str.getBytes("utf-8"));
                        bufferedOutputStream.flush();
                        v.a(bufferedOutputStream, gZIPOutputStream, byteArrayOutputStream);
                        byte[] bArrAES128Encode = Data.AES128Encode(bArrC, byteArrayOutputStream.toByteArray());
                        byte[] bArrEncode = new MobRSA(1024).encode(bArrC, new BigInteger("ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", 16), new BigInteger("191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", 16));
                        try {
                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                dataOutputStream = new DataOutputStream(byteArrayOutputStream2);
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream2 = null;
                        }
                        try {
                            dataOutputStream.writeInt(bArrEncode.length);
                            dataOutputStream.write(bArrEncode);
                            dataOutputStream.writeInt(bArrAES128Encode.length);
                            dataOutputStream.write(bArrAES128Encode);
                            dataOutputStream.flush();
                            v.a(dataOutputStream, byteArrayOutputStream2);
                            return Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2);
                        } catch (Throwable th3) {
                            th = th3;
                            closeable = dataOutputStream;
                            v.a(closeable, byteArrayOutputStream2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        closeable = bufferedOutputStream;
                        v.a(closeable, gZIPOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                gZIPOutputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
    }

    private byte[] a(String str, TreeMap<String, Object> treeMap) {
        try {
            return Data.EncodeNoPadding(str, new JSONObject(treeMap).toString());
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private HashMap<String, Object> a(String str, byte[] bArr) {
        try {
            return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return new HashMap<>();
        }
    }
}
