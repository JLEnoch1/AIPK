package com.mob.commons;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.a;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.MobRSA;
import com.mob.tools.utils.ReflectHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f13480a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q f13481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f13482c;
    private BigInteger d = new BigInteger("f53c224aefb38daa0825c1b8ea691b16d2e16db10880548afddd780c6670a091a11dafa954ea4a9483797fda1045d2693a08daa48cf9cedce1e8733b857304cb", 16);
    private BigInteger e = new BigInteger("27749621e6ca022469645faed16e8261acf6af822467382d55c24bb9bc02356ab16e76ddc799dc8ba6b4f110411996eeb63505c9dcf969d3fc085d712f0f1a9713b67aa1128d7cc41bda363afb0ec7ade60e542a4e22869395331cc0096de412034551e98bb2629ae1b7168b8bc82006d064ab335d8567283e70beb6a49e9423", 16);

    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f13486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f13487c;
        private String d;

        private a() {
        }

        private void b(final int i, final int i2, final String str, final String str2) {
            MobLog.getInstance().d("[LGSM] SLR: onL", new Object[0]);
            if (q.a().a(new com.mob.tools.utils.i() { // from class: com.mob.commons.q.a.1
                @Override // com.mob.tools.utils.i
                protected void a() throws Throwable {
                    MobLog.getInstance().d("[LGSM] SLR: Ins", new Object[0]);
                    HashMap map = new HashMap();
                    map.put(l.a("010,hkfegjim0h5flhkfkfm<g"), Integer.valueOf(i));
                    map.put(l.a("006)hkfegjhe3f;gl"), str);
                    map.put(l.a("004kSgeHlh"), Integer.valueOf(i2));
                    map.put(l.a("005hCflfl;fk"), Long.valueOf(System.currentTimeMillis()));
                    String strEncode = URLEncoder.encode(str2);
                    if (TextUtils.isEmpty(strEncode)) {
                        strEncode = str2;
                    }
                    map.put(l.a("003Mfhhkgl"), Base64.encodeToString(strEncode.getBytes("utf-8"), 2));
                    map.put(l.a("005kQfkfh0hYhk"), 1);
                    MobLog.getInstance().d("[LGSM] W l " + map, new Object[0]);
                    q.b(i2).a(HashonHelper.fromHashMap(map));
                }
            }) && x.b()) {
                MobLog.getInstance().d("[LGSM] SLR: U", new Object[0]);
                z.f13535c.execute(new c());
            }
        }

        public a a(int i, int i2, String str, String str2) {
            this.f13485a = i;
            this.f13486b = i2;
            this.f13487c = str;
            this.d = str2;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b(this.f13485a, this.f13486b, this.f13487c, this.d);
            } catch (Throwable th) {
                MobLog.getInstance().w(th);
            }
        }
    }

    private static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Runnable f13494a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (com.mob.commons.b.c()) {
                    DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: com.mob.commons.q.c.2
                        @Override // com.mob.tools.utils.DH.DHResponder
                        public void onResponse(DH.DHResponse dHResponse) {
                            if (l.a("004gIfm8gh").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                return;
                            }
                            int iIntValue = ((Integer) com.mob.commons.b.a(l.a("004ehCflfl"), 0)).intValue();
                            MobLog.getInstance().d("[LGSM] ULR Ck cerr: " + iIntValue, new Object[0]);
                            if (iIntValue == 1) {
                                q.a().a(c.this.f13494a);
                            } else {
                                q.b(1).a(((Long) com.mob.commons.b.a("cerr_max", 104857600L)).longValue());
                            }
                        }
                    });
                } else {
                    MobLog.getInstance().d("[LGSM] ULR Ck nt: FBDN", new Object[0]);
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }

        private c() {
            this.f13494a = new com.mob.tools.utils.i() { // from class: com.mob.commons.q.c.1
                @Override // com.mob.tools.utils.i
                protected void a() {
                    MobLog.getInstance().d("[LGSM] UCLR", new Object[0]);
                    q.b(1).a(new b());
                }
            };
        }
    }

    private q() {
    }

    public void b() {
        MobLog.getInstance().d("[LGSM] Sd last", new Object[0]);
        z.f13535c.execute(new c());
    }

    public static synchronized q a() {
        if (f13481b == null) {
            f13481b = new q();
        }
        return f13481b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.mob.tools.a b(int i) {
        return new com.mob.tools.a(l.a("005(fnfh_eiOgl"), l.a("005(fnfh_eiOgl") + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i, 50);
    }

    private static class b implements a.InterfaceC0514a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<HashMap<String, Object>> f13491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f13493c;

        private b() {
            this.f13491a = new ArrayList<>();
            this.f13492b = -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private String b(String str) throws Throwable {
            ByteArrayInputStream byteArrayInputStream;
            Throwable th;
            byte[] bytes;
            GZIPOutputStream gZIPOutputStream;
            Throwable th2;
            try {
                bytes = str.getBytes();
                byteArrayInputStream = new ByteArrayInputStream(bytes);
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = byteArrayInputStream.read(bArr, 0, 1024);
                                    if (i == -1) {
                                        gZIPOutputStream.flush();
                                        v.a(gZIPOutputStream);
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.flush();
                                        String strEncodeToString = Base64.encodeToString(byteArray, 2);
                                        v.a(byteArrayOutputStream, byteArrayInputStream);
                                        return strEncodeToString;
                                    }
                                    gZIPOutputStream.write(bArr, 0, i);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                v.a(gZIPOutputStream);
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            gZIPOutputStream = null;
                            th2 = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        v.a(bytes, byteArrayInputStream);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    bytes = null;
                    v.a(bytes, byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th7) {
                byteArrayInputStream = null;
                th = th7;
                bytes = null;
            }
        }

        @Override // com.mob.tools.a.InterfaceC0514a
        public void a(String str) {
            MobLog.getInstance().d("[LGSM] ULL onRd " + str, new Object[0]);
            HashMap<String, Object> mapFromJson = HashonHelper.fromJson(str);
            try {
                this.f13492b = Integer.parseInt(String.valueOf(mapFromJson.get(l.a("010%hkfegjimSh9flhkfkfmVg"))));
            } catch (Throwable unused) {
            }
            this.f13493c = (String) mapFromJson.get(l.a("006)hkfegjheFfCgl"));
            this.f13491a.add(mapFromJson);
        }

        @Override // com.mob.tools.a.InterfaceC0514a
        public boolean a(DH.DHResponse dHResponse) {
            String strB;
            MobLog.getInstance().d("[LGSM] ULL onUd", new Object[0]);
            HashMap<String, Object> mapA = a(dHResponse, this.f13492b, this.f13493c);
            mapA.put(l.a("006h7flflfhhkgl"), this.f13491a);
            try {
                String strFromHashMap = HashonHelper.fromHashMap(mapA);
                this.f13491a.clear();
                strB = b(strFromHashMap);
            } catch (Throwable th) {
                MobLog.getInstance().d("[LGSM] ULL onUd: E", new Object[0]);
                MobLog.getInstance().d(th);
            }
            if (!l.a("004g%fm!gh").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                HashMap<String, Object> map = new HashMap<>();
                map.put("m", strB);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 10000;
                networkTimeOut.connectionTimeout = 10000;
                HashMap<String, String> map2 = new HashMap<>();
                map2.put(l.a("013EgmhkRh@fljmggfe2hgkDfk kUge"), aa.c());
                map2.put(l.a("004.fhfmfkfe"), dHResponse.getODH());
                String str = i.a().a("el") + "/errlog";
                MobLog.getInstance().d("[LGSM] ULL onUd: Req", new Object[0]);
                String strHttpPostNew = new NetworkHelper().httpPostNew(str, map, map2, networkTimeOut);
                MobLog.getInstance().d("[LGSM] ULL onUd: " + String.format("Resp(%s): %s", str, strHttpPostNew), new Object[0]);
                Object obj = HashonHelper.fromJson(strHttpPostNew).get(l.a("006Khk2kfk3fihk"));
                return (obj != null ? ((Integer) obj).intValue() : 0) == 200;
            }
            throw new IllegalStateException("network is disconnected!");
        }

        private HashMap<String, Object> a(DH.DHResponse dHResponse, int i, String str) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(l.a("0035gj8hOge"), u.a());
            map.put(l.a("0041fefifkfe"), e.a((MobProduct) null));
            map.put(l.a("004lifk"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
            map.put(l.a("0037hkfegj"), str);
            map.put(l.a("006!hkfegjff]hCfl"), Integer.valueOf(i));
            map.put(l.a("007fllgf>fh7h"), dHResponse.getAppName());
            map.put(l.a("006flll)gjgl"), DH.SyncMtd.getPackageName());
            map.put(l.a("006fll$ff!h?fl"), String.valueOf(DH.SyncMtd.getAppVersion()));
            map.put(l.a("005+fhfmfe-hi"), DH.SyncMtd.getModel());
            if (com.mob.commons.b.b()) {
                map.put(l.a("0087feBhIfffkTeh5fkfe"), dHResponse.getDeviceKey());
            }
            map.put(l.a("006%hkgehkff4hUfl"), String.valueOf(DH.SyncMtd.getOSVersionInt()));
            map.put(l.a("011ghk]hifmflgj2kYge[lh"), dHResponse.getDetailNetworkTypeForStatic());
            return map;
        }
    }

    public void a(int i, String str, int i2, String str2) {
        MobLog.getInstance().d("[LGSM] Sd curr", new Object[0]);
        if (i == 1) {
            new a().a(i2, i, str, str2).run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(final Runnable runnable) {
        if (this.f13482c == null) {
            File file = new File(MobSDK.getContext().getFilesDir(), l.a("005_fn-iLfm1e.gj"));
            this.f13482c = file;
            if (!file.exists()) {
                try {
                    this.f13482c.createNewFile();
                } catch (Throwable unused) {
                }
            }
        }
        return p.a(this.f13482c, new o() { // from class: com.mob.commons.q.1
            @Override // com.mob.commons.o
            public boolean a(FileLocker fileLocker) {
                runnable.run();
                return false;
            }
        });
    }

    public int a(int i, String str) {
        if (MobSDK.getContextSafely() != null && f13480a) {
            Intent intent = new Intent();
            intent.setPackage(l.a("015eg3fnhk:jfDfl:hShkfegjfn3i fmgl"));
            intent.putExtra(l.a("007lfeEgj(fYglGh"), MobSDK.getContext().getPackageName());
            intent.putExtra(l.a("008l$flfkfmflfk-k<ge"), i);
            intent.putExtra("ver", MobSDK.SDK_VERSION_CODE);
            intent.putExtra(l.a("003Ifhhkgl"), a(str));
            ReflectHelper.invokeInstanceMethod(MobSDK.getContextSafely(), l.a("013@hkThg fehlflfmPfMfeDefNhk;k"), new Object[]{intent}, new Class[]{Intent.class}, 0);
        }
        return 0;
    }

    private String a(String str) {
        DataOutputStream dataOutputStream;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrC = v.c();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    byte[] bArrEncode = new MobRSA(1024).encode(bArrC, this.d, this.e);
                    dataOutputStream.writeInt(bArrEncode.length);
                    dataOutputStream.write(bArrEncode);
                    byte[] bArrAES128Encode = Data.AES128Encode(bArrC, str.getBytes("utf-8"));
                    dataOutputStream.writeInt(bArrAES128Encode.length);
                    dataOutputStream.write(bArrAES128Encode);
                    dataOutputStream.flush();
                    v.a(dataOutputStream, byteArrayOutputStream);
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                } catch (Throwable th) {
                    th = th;
                    v.a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = null;
            }
        } catch (Throwable th3) {
            MobLog.getInstance().d(th3);
            return null;
        }
    }
}
