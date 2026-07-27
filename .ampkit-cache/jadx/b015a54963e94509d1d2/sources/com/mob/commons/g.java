package com.mob.commons;

import android.os.Message;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobCommunicator;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetCommunicator;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f13433a = com.mob.commons.a.l.a("004IemedgjOh");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f13434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NetCommunicator f13435c;
    private String f;
    private SimpleDateFormat d = new SimpleDateFormat(com.mob.commons.a.l.a("0259fdfdfdfdilididilededjgglgl1l>egeg1l9gjgjemfmfmfmjghe"));
    private HashMap<String, Object> e = new HashMap<>();
    private String g = com.mob.commons.a.l.a("0088gjggekeiOfe[egFg");
    private Runnable h = new com.mob.tools.utils.i() { // from class: com.mob.commons.g.1
        @Override // com.mob.tools.utils.i
        protected void a() {
            if (b.c()) {
                g.this.b();
            }
        }
    };

    private g() {
        this.f = null;
        this.f = UUID.randomUUID().toString();
    }

    private void c() {
        if (this.f13435c == null) {
            this.f13435c = new NetCommunicator(1024, "ab0a0a6473d1891d388773574764b239d4ad80cb2fd3a83d81d03901c1548c13fee7c9692c326e6682b239d4c5d0021d1b607642c47ec29f10b0602908c3e6c9", "23c3c8cb41c47dd288cc7f4c218fbc7c839a34e0a0d1b2130e87b7914936b120a2d6570ee7ac66282328d50f2acfd82f2259957c89baea32547758db05de9cd7c6822304c8e45742f24bbbe41c1e12f09e18c6fab4d078065f2e5aaed94c900c66e8bbf8a120eefa7bd1fb52114d529250084f5f6f369ed4ce9645978dd30c51");
        }
    }

    private File d() {
        return new File(ResHelper.getDataCache(MobSDK.getContext()), f13433a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        boolean zA;
        File[] fileArrListFiles;
        if (this.e.size() > 0) {
            zA = a(this.e);
            if (!zA) {
                c(this.e);
            }
            this.e.clear();
        } else {
            zA = true;
        }
        if (zA) {
            File fileD = d();
            if (!fileD.exists() || !fileD.isDirectory() || (fileArrListFiles = fileD.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (a((HashMap<String, Object>) ResHelper.readObjectFromFile(file.getAbsolutePath())) && !file.delete()) {
                    file.delete();
                }
            }
        }
    }

    public static synchronized g a() {
        if (f13434b == null) {
            f13434b = new g();
        }
        return f13434b;
    }

    private void c(HashMap<String, Object> map) {
        File[] fileArrListFiles;
        try {
            File fileD = d();
            if (!fileD.exists() || !fileD.isDirectory()) {
                fileD.delete();
                fileD.mkdirs();
            }
            StringBuilder sb = new StringBuilder();
            String str = f13433a;
            sb.append(str);
            sb.append(HXBridgeUtil.UNDERLINE_STR);
            int i = 0;
            sb.append(0);
            File file = new File(fileD, sb.toString());
            if (file.exists() && (fileArrListFiles = fileD.listFiles()) != null && fileArrListFiles.length > 0) {
                file = new File(fileD, str + HXBridgeUtil.UNDERLINE_STR + 0);
                while (file.exists()) {
                    i++;
                    file = new File(fileD, f13433a + HXBridgeUtil.UNDERLINE_STR + i);
                }
            }
            ResHelper.saveObjectToFile(file.getPath(), map);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    public synchronized void a(int i, int i2, Throwable th, String str) {
        a(i, i2, th, null, str);
    }

    public synchronized void a(int i, int i2, String str, String str2) {
        a(i, i2, null, str, str2);
    }

    private synchronized void a(int i, int i2, Throwable th, String str, String str2) {
        if (th == null) {
            MobLog.getInstance().d(str, new Object[0]);
        } else {
            MobLog.getInstance().d(th);
        }
        if (e.a()) {
            return;
        }
        final Message message = new Message();
        message.what = 1;
        message.arg1 = 1;
        Object[] objArr = new Object[5];
        objArr[0] = Long.valueOf(System.currentTimeMillis());
        Object obj = th;
        if (th == null) {
            obj = str;
        }
        objArr[1] = obj;
        objArr[2] = Integer.valueOf(i);
        objArr[3] = Integer.valueOf(i2);
        objArr[4] = str2;
        message.obj = objArr;
        z.d.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.g.2
            @Override // com.mob.tools.utils.i
            protected void a() {
                g.this.a(message);
            }
        });
    }

    private boolean b(HashMap<String, Object> map) throws Throwable {
        if (map == null || map.isEmpty()) {
            return true;
        }
        HashMap<String, Object> mapE = u.e();
        mapE.put(com.mob.commons.a.l.a("006gFekekelekgj"), map);
        c();
        HashMap map2 = (HashMap) this.f13435c.requestWithoutEncode(false, MobCommunicator.getCommonDefaultHeaders(), mapE, i.a().a("dtc") + "/v2/sdrl", true);
        return map2 == null || map2.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        String strValueOf;
        if (this.e.size() > 10) {
            c(this.e);
            this.e.clear();
        }
        Object[] objArr = (Object[]) message.obj;
        this.e.put(com.mob.commons.a.l.a("002 gjed"), this.f);
        ArrayList arrayList = (ArrayList) this.e.get(com.mob.commons.a.l.a("004h'ejgjCj"));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put(com.mob.commons.a.l.a("002dj"), objArr[0]);
        Object obj = objArr[1];
        if (obj instanceof Throwable) {
            strValueOf = a((Throwable) obj);
        } else {
            strValueOf = String.valueOf(obj);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            strValueOf = strValueOf.replaceAll("\r\n\t", " ").replaceAll("\n\t", " ").replaceAll("\n", " ");
        }
        map.put(com.mob.commons.a.l.a("002<egfk"), "[" + this.d.format(objArr[0]) + "][" + objArr[2] + "][" + objArr[3] + "][" + objArr[4] + "] " + strValueOf);
        map.put(com.mob.commons.a.l.a("002gj"), objArr[2]);
        map.put(com.mob.commons.a.l.a("002k)el"), objArr[3]);
        map.put(this.g, objArr[4]);
        arrayList.add(map);
        this.e.put(com.mob.commons.a.l.a("004hJejgj!j"), arrayList);
        if (e.a()) {
            return;
        }
        DH.requester(MobSDK.getContext()).request(new DH.DHResponder() { // from class: com.mob.commons.g.3
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                com.mob.commons.a.l.a().c(10L, g.this.h);
            }
        });
    }

    private boolean a(HashMap<String, Object> map) {
        try {
            return b(map);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            try {
                return b(map);
            } catch (Throwable th2) {
                MobLog.getInstance().d(th2);
                return false;
            }
        }
    }

    private String a(Throwable th) {
        if (th == null) {
            return "";
        }
        Throwable cause = th;
        while (true) {
            StringWriter stringWriter = null;
            if (cause != null) {
                try {
                    if (cause instanceof UnknownHostException) {
                        v.a(null);
                        return "";
                    }
                    cause = cause.getCause();
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                StringWriter stringWriter2 = new StringWriter();
                try {
                    PrintWriter printWriter = new PrintWriter(stringWriter2);
                    th.printStackTrace(printWriter);
                    printWriter.flush();
                    String string = stringWriter2.toString();
                    v.a(stringWriter2);
                    return string;
                } catch (Throwable th3) {
                    th = th3;
                    stringWriter = stringWriter2;
                }
            }
            th = th2;
            try {
                if (th instanceof OutOfMemoryError) {
                    String strA = com.mob.commons.a.l.a("023NfkVgjZfmAjed0figdek7edgXfm^j?ekejUf^fkjgeleleg");
                    v.a(stringWriter);
                    return strA;
                }
                String message = th.getMessage();
                v.a(stringWriter);
                return message;
            } catch (Throwable th4) {
                v.a(stringWriter);
                throw th4;
            }
        }
    }
}
