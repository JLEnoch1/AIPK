package com.netease.nimlib.net.a.b.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.n.b.g;
import com.netease.nimlib.n.b.j;
import com.netease.nimlib.n.b.n;
import com.netease.nimlib.n.i;
import com.netease.nimlib.n.o;
import com.netease.nimlib.o.m;
import com.netease.nimlib.o.w;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static final String n = com.netease.nimlib.net.a.b.e.b.a(e.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile HttpURLConnection f15721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile HttpURLConnection f15722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile boolean f15723c = false;
    protected volatile boolean d = false;
    protected Context e;
    protected String f;
    protected String g;
    protected String h;
    protected File i;
    protected Object j;
    protected String k;
    protected com.netease.nimlib.net.a.b.c.e l;
    protected long m;
    private com.netease.nimlib.net.a.b.c.b o;

    public e(Context context, String str, String str2, String str3, File file, Object obj, String str4, com.netease.nimlib.net.a.b.c.e eVar) {
        this.e = context;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = file;
        this.j = obj;
        this.k = str4;
        this.l = eVar;
    }

    private void d() {
        if (this.f15722b != null) {
            this.f15722b.disconnect();
        }
        if (this.f15721a != null) {
            this.f15721a.disconnect();
        }
    }

    public void a(com.netease.nimlib.net.a.b.c.b bVar) {
        this.o = bVar;
    }

    public boolean b() {
        return this.f15723c;
    }

    public com.netease.nimlib.net.a.b.c.a c() throws Throwable {
        this.d = true;
        if (this.f15723c) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(this.l.a())) {
                this.l.a(m.b(this.i.getPath()));
            }
            String str = this.k;
            String string = "";
            if (str != null && !str.equals("")) {
                com.netease.nimlib.net.a.b.c.c cVarA = a(this.e, this.g, this.h, this.k, this.f);
                if (cVarA.a() == 404 || cVarA.a() == 400) {
                    this.k = null;
                } else {
                    if (cVarA.a() != 200) {
                        return a(new com.netease.nimlib.net.a.b.c.a(this.j, this.k, cVarA.a(), com.netease.nimlib.net.a.b.e.b.a(cVarA, "requestID"), com.netease.nimlib.net.a.b.e.b.a(cVarA, "callbackRetMsg"), cVarA.b().toString(), null));
                    }
                    this.m = cVarA.b().getInt("offset");
                    com.netease.nimlib.log.c.b.a.N("NosUploader query break offset success = " + this.m);
                }
            }
            if (this.m < this.i.length() || this.i.length() == 0) {
                long j = this.m;
                if (j >= 0) {
                    com.netease.nimlib.net.a.b.c.c cVarA2 = a(this.e, this.i, j, com.netease.nimlib.net.a.b.a.d().c(), this.g, this.h, this.f, this.k);
                    if (cVarA2 == null) {
                        cVarA2 = new com.netease.nimlib.net.a.b.c.c(500, new JSONObject(), null);
                    }
                    if (cVarA2.b() != null) {
                        string = cVarA2.b().toString();
                    }
                    return a(new com.netease.nimlib.net.a.b.c.a(this.j, this.k, cVarA2.a(), com.netease.nimlib.net.a.b.e.b.a(cVarA2, "requestID"), com.netease.nimlib.net.a.b.e.b.a(cVarA2, "callbackRetMsg"), string, null));
                }
            }
            com.netease.nimlib.net.a.b.c.a aVar = new com.netease.nimlib.net.a.b.c.a(this.j, this.k, 699, "", "", null, new com.netease.nimlib.net.a.b.b.a("offset is invalid in server side, with offset: " + this.m + ", file length: " + this.i.length()));
            a(aVar);
            return aVar;
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d(n, "offset result exception", e);
            com.netease.nimlib.net.a.b.c.a aVar2 = new com.netease.nimlib.net.a.b.c.a(this.j, this.k, 799, "", "", null, e);
            a(aVar2);
            return aVar2;
        }
    }

    private com.netease.nimlib.net.a.b.c.c b(String str, byte[] bArr) throws Throwable {
        String str2;
        InputStream inputStream;
        String str3;
        int i;
        int i2;
        com.netease.nimlib.net.a.b.c.c cVar;
        String str4;
        int responseCode;
        String string;
        com.netease.nimlib.log.c.b.a.c(n, "http post task is executing");
        String strB = w.b();
        com.netease.nimlib.n.e.a(strB, g.NOS);
        try {
            try {
                try {
                    this.f15721a = com.netease.nimlib.net.a.c.b.a(str, "POST");
                    com.netease.nimlib.net.a.c.b.a(this.f15721a, "NIM-Android-NOS-Upload-V10.2.6-beta", com.netease.nimlib.net.a.b.a.d().a(), com.netease.nimlib.net.a.b.a.d().b(), com.netease.nimlib.d.g.j());
                    com.netease.nimlib.net.a.c.b.a(this.f15721a, bArr.length);
                    if (com.netease.nimlib.net.a.c.b.a(this.f15721a) && !TextUtils.isEmpty(com.netease.nimlib.d.g.j())) {
                        com.netease.nimlib.net.a.c.b.a(this.f15721a, "Host", com.netease.nimlib.d.g.j());
                    }
                    com.netease.nimlib.net.a.c.b.a(this.f15721a, "x-nos-token", this.f);
                    com.netease.nimlib.net.a.b.c.e eVar = this.l;
                    if (eVar != null) {
                        if (TextUtils.isEmpty(eVar.b())) {
                            com.netease.nimlib.net.a.c.b.a(this.f15721a, "Content-Type", "application/octet-stream");
                        } else {
                            com.netease.nimlib.net.a.c.b.a(this.f15721a, "Content-Type", this.l.b());
                        }
                        if (!TextUtils.isEmpty(this.l.a())) {
                            com.netease.nimlib.net.a.c.b.a(this.f15721a, "Content-MD5", this.l.a());
                        }
                        if (this.l.c() != null && this.l.c().size() > 0) {
                            Map<String, String> mapC = this.l.c();
                            for (String str5 : mapC.keySet()) {
                                com.netease.nimlib.net.a.c.b.a(this.f15721a, "x-nos-meta-" + str5, mapC.get(str5));
                            }
                        }
                    }
                    try {
                        Map<String, List<String>> requestProperties = this.f15721a.getRequestProperties();
                        if (requestProperties != null) {
                            Set<String> setKeySet = requestProperties.keySet();
                            JSONObject jSONObject = new JSONObject();
                            for (String str6 : setKeySet) {
                                String requestProperty = this.f15721a.getRequestProperty(str6);
                                if (str6 == null) {
                                    str6 = "";
                                }
                                jSONObject.put(str6, requestProperty);
                            }
                            string = jSONObject.toString();
                        } else {
                            string = null;
                        }
                        str4 = string;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        str4 = null;
                    }
                    try {
                        com.netease.nimlib.net.a.c.b.a(this.f15721a, bArr);
                        responseCode = this.f15721a.getResponseCode();
                        try {
                            inputStream = this.f15721a.getInputStream();
                        } catch (SSLPeerUnverifiedException e) {
                            e = e;
                            i2 = responseCode;
                            inputStream = null;
                        } catch (Exception e2) {
                            e = e2;
                            inputStream = null;
                        }
                    } catch (SSLPeerUnverifiedException e3) {
                        e = e3;
                        inputStream = null;
                        str3 = str4;
                        i2 = 799;
                        com.netease.nimlib.n.e.a(strB, j.kPost, str, i2, str3, null, "NosUploader#post exception = " + e);
                        com.netease.nimlib.log.c.b.a.f(n, "http post exception, e=SSL_PEER_UNVERIFIED_EXCEPTION," + e.getMessage());
                        cVar = new com.netease.nimlib.net.a.b.c.c(1099, new JSONObject(), e);
                        com.netease.nimlib.net.a.c.b.b(inputStream);
                        this.f15721a.disconnect();
                        this.f15721a = null;
                        return cVar;
                    } catch (Exception e4) {
                        e = e4;
                        inputStream = null;
                        str2 = str4;
                        i = 799;
                        com.netease.nimlib.n.e.a(strB, j.kPost, str, i, str2, null, "NosUploader#post exception = " + e);
                        com.netease.nimlib.log.c.b.a.d(n, "http post exception, status code=" + i, e);
                        cVar = new com.netease.nimlib.net.a.b.c.c(i, new JSONObject(), e);
                        com.netease.nimlib.net.a.c.b.b(inputStream);
                        this.f15721a.disconnect();
                        this.f15721a = null;
                        return cVar;
                    }
                    try {
                        if (inputStream != null) {
                            String strA = com.netease.nimlib.net.a.c.b.a(inputStream);
                            if (responseCode == 200) {
                                com.netease.nimlib.log.c.b.a.c(n, "http post response is correct, response: " + strA);
                            } else {
                                com.netease.nimlib.log.c.b.a.c(n, "http post response is failed, status code: " + responseCode);
                            }
                            cVar = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(strA), null);
                            if (responseCode == 200) {
                                com.netease.nimlib.n.e.a(strB);
                            } else {
                                com.netease.nimlib.n.e.a(strB, j.kPost, str, responseCode, str4, null, "NosUploader#post failed");
                            }
                        } else {
                            cVar = new com.netease.nimlib.net.a.b.c.c(899, null, null);
                            com.netease.nimlib.n.e.a(strB, j.kPost, str, responseCode, str4, null, "NosUploader#post http no response");
                        }
                    } catch (SSLPeerUnverifiedException e5) {
                        e = e5;
                        i2 = responseCode;
                        e = e;
                        str3 = str4;
                        com.netease.nimlib.n.e.a(strB, j.kPost, str, i2, str3, null, "NosUploader#post exception = " + e);
                        com.netease.nimlib.log.c.b.a.f(n, "http post exception, e=SSL_PEER_UNVERIFIED_EXCEPTION," + e.getMessage());
                        cVar = new com.netease.nimlib.net.a.b.c.c(1099, new JSONObject(), e);
                    } catch (Exception e6) {
                        e = e6;
                        str2 = str4;
                        i = responseCode;
                        e = e;
                        com.netease.nimlib.n.e.a(strB, j.kPost, str, i, str2, null, "NosUploader#post exception = " + e);
                        com.netease.nimlib.log.c.b.a.d(n, "http post exception, status code=" + i, e);
                        cVar = new com.netease.nimlib.net.a.b.c.c(i, new JSONObject(), e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    com.netease.nimlib.net.a.c.b.b((InputStream) null);
                    this.f15721a.disconnect();
                    this.f15721a = null;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                com.netease.nimlib.net.a.c.b.b((InputStream) null);
                this.f15721a.disconnect();
                this.f15721a = null;
                throw th;
            }
        } catch (SSLPeerUnverifiedException e7) {
            e = e7;
            str3 = null;
            inputStream = null;
        } catch (Exception e8) {
            e = e8;
            str2 = null;
            inputStream = null;
        }
        com.netease.nimlib.net.a.c.b.b(inputStream);
        this.f15721a.disconnect();
        this.f15721a = null;
        return cVar;
    }

    public void a() {
        com.netease.nimlib.log.c.b.a.c(n, "uploading is canceling");
        this.f15723c = true;
        d();
        if (this.d) {
            return;
        }
        a((com.netease.nimlib.net.a.b.c.a) null);
        this.d = true;
    }

    private com.netease.nimlib.net.a.b.c.a a(@Nullable com.netease.nimlib.net.a.b.c.a aVar) {
        if (!this.f15723c && aVar != null) {
            if (aVar.b() == 200 && aVar.d() == null) {
                this.o.a(aVar);
                return aVar;
            }
            this.o.b(aVar);
            int iB = aVar.b();
            if (iB == 799 || iB == 899 || iB == 500) {
                c.a().d();
            }
            com.netease.nimlib.log.c.b.a.e(n, "upload error with code: " + aVar.b());
            return aVar;
        }
        com.netease.nimlib.net.a.b.c.a aVar2 = new com.netease.nimlib.net.a.b.c.a(this.j, this.k, 600, "", "", "uploading is cancelled", null);
        this.o.c(aVar2);
        return aVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0114, code lost:
    
        r4 = r11.b().getInt("offset");
        com.netease.nimlib.n.o.a().a(r1.l.a(), r4);
        r0 = r11.b().getString(com.umeng.analytics.pro.f.X);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x013c, code lost:
    
        if (r0.equals(r1.k) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x013e, code lost:
    
        r1.o.a(r1.j, r1.k, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0148, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014b, code lost:
    
        r1.k = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0151, code lost:
    
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0155, code lost:
    
        r1.o.a(r1.j, r4, r9);
        r0 = r19 + 1;
        com.netease.nimlib.log.c.b.a.c(r12, "http post success, offset: " + r4 + ", len: " + r9 + ", this is " + r0 + " block uploaded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0187, code lost:
    
        if (r4 != 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x018b, code lost:
    
        if (r9 != 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x018d, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x018e, code lost:
    
        if (r23 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0190, code lost:
    
        r19 = r0;
        r5 = java.lang.Math.min(r22 * 2, 1048576);
        r2 = r4;
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01a3, code lost:
    
        r19 = r0;
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0264, code lost:
    
        r4 = r8;
        r5 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0267, code lost:
    
        r1 = r30;
        r7 = r13;
        r12 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0280, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x029a A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.netease.nimlib.net.a.b.c.c a(Context context, File file, long j, int i, String str, String str2, String str3, String str4) {
        com.netease.nimlib.net.a.b.e.a aVar;
        com.netease.nimlib.net.a.b.c.c cVar;
        com.netease.nimlib.net.a.b.e.a aVar2;
        com.netease.nimlib.net.a.b.e.a aVar3;
        com.netease.nimlib.net.a.b.c.c cVar2;
        boolean z;
        e eVar;
        long j2;
        String[] strArr;
        long j3;
        byte[] bArrA;
        e eVar2 = this;
        long length = file.length();
        com.netease.nimlib.log.c.b.a.c(n, "file length is: " + length);
        o.a().a(eVar2.l.a(), n.kResourceUploadWayNOS.a(), length, j);
        eVar2.k = str4;
        try {
            com.netease.nimlib.net.a.b.e.a aVarA = com.netease.nimlib.net.a.b.e.b.a(context, file, str2);
            long j4 = j;
            int iMin = i;
            boolean z2 = true;
            cVar = null;
            boolean z3 = false;
            int i2 = 0;
            while (z2 && (j4 < length || (j4 == 0 && length == 0))) {
                try {
                    if (!eVar2.f15723c) {
                        long j5 = length - j4;
                        int iMin2 = (int) Math.min(iMin, j5);
                        byte[] bArrA2 = aVarA.a(j4, iMin2);
                        String str5 = n;
                        StringBuilder sb = new StringBuilder();
                        long j6 = j5;
                        sb.append("upload block size is: ");
                        sb.append(iMin2);
                        com.netease.nimlib.log.c.b.a.c(str5, sb.toString());
                        String[] strArrC = c.a().c();
                        if (strArrC != null && strArrC.length != 0) {
                            int length2 = strArrC.length;
                            boolean z4 = z2;
                            int i3 = iMin;
                            com.netease.nimlib.net.a.b.c.c cVar3 = cVar;
                            boolean z5 = z3;
                            byte[] bArr = bArrA2;
                            int i4 = iMin2;
                            boolean z6 = false;
                            int i5 = 0;
                            int i6 = 0;
                            while (true) {
                                if (i5 >= length2) {
                                    aVar3 = aVarA;
                                    cVar = cVar3;
                                    break;
                                }
                                try {
                                    String str6 = strArrC[i5];
                                    boolean z7 = z6;
                                    if (((long) i4) + j4 >= length) {
                                        try {
                                            com.netease.nimlib.log.c.b.a.c(n, "upload block is the last block");
                                            z = true;
                                            eVar = this;
                                            j2 = j6;
                                        } catch (Throwable th) {
                                            th = th;
                                            cVar = cVar3;
                                            aVar = aVarA;
                                            try {
                                                com.netease.nimlib.log.c.b.a.d(n, "upload block exception", th);
                                                return cVar;
                                            } finally {
                                                if (aVar != null) {
                                                    aVar.b();
                                                }
                                            }
                                        }
                                    } else {
                                        eVar = this;
                                        j2 = j6;
                                        z = z7;
                                    }
                                    int i7 = length2;
                                    e eVar3 = eVar;
                                    cVar2 = cVar3;
                                    int i8 = i5;
                                    int i9 = i4;
                                    try {
                                        String strA = com.netease.nimlib.net.a.b.d.b.a(str6, str, str2, eVar.k, j4, z);
                                        String str7 = n;
                                        com.netease.nimlib.log.c.b.a.c(str7, "upload file to: " + str6 + HXBridgeUtil.SPLIT_MARK + str);
                                        cVar = eVar3.a(strA, bArr);
                                        if (eVar3.f15723c) {
                                            aVarA.b();
                                            return cVar;
                                        }
                                        int iA = cVar.a();
                                        if (iA == 200) {
                                            break;
                                        }
                                        com.netease.nimlib.net.a.b.e.a aVar4 = aVarA;
                                        if (iA == 403) {
                                            com.netease.nimlib.log.c.b.a.e(str7, "token is expired, token: " + str3 + ", offset: " + j4);
                                            aVar4.b();
                                            return cVar;
                                        }
                                        if (iA != 520) {
                                            int i10 = i6 + 1;
                                            if (i10 >= strArrC.length) {
                                                com.netease.nimlib.log.c.b.a.e(str7, "upload block failed with all tries, offset: " + j4);
                                                z4 = false;
                                            }
                                            com.netease.nimlib.log.c.b.a.e(str7, "http post failed: " + i10);
                                            if (iA == 1099 || z5) {
                                                strArr = strArrC;
                                                bArrA = bArr;
                                                j3 = j2;
                                                i4 = i9;
                                            } else {
                                                int iMax = Math.max(i3 / 2, i);
                                                strArr = strArrC;
                                                long j7 = iMax;
                                                j3 = j2;
                                                int iMin3 = (int) Math.min(j7, j3);
                                                bArrA = aVar4.a(j4, iMin3);
                                                i3 = iMax;
                                                i4 = iMin3;
                                                z5 = true;
                                            }
                                            i5 = i8 + 1;
                                            i6 = i10;
                                            aVarA = aVar4;
                                            length2 = i7;
                                            j6 = j3;
                                            cVar3 = cVar;
                                            z6 = z;
                                            bArr = bArrA;
                                            strArrC = strArr;
                                        } else {
                                            com.netease.nimlib.log.c.b.a.e(str7, "callback error.");
                                            aVar4.b();
                                            return cVar;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        aVar3 = aVarA;
                                        cVar = cVar2;
                                        aVar = aVar3;
                                        com.netease.nimlib.log.c.b.a.d(n, "upload block exception", th);
                                        return cVar;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    cVar2 = cVar3;
                                }
                            }
                        }
                        aVar2 = aVarA;
                        com.netease.nimlib.log.c.b.a.f(str5, "nos uploader putFile get nos upload ip null!");
                        cVar = new com.netease.nimlib.net.a.b.c.c(10000, null, null);
                        break;
                    }
                    break;
                } catch (Throwable th4) {
                    th = th4;
                    aVar3 = aVarA;
                }
            }
            aVar2 = aVarA;
            if (aVar2 != null) {
                aVar2.b();
            }
            return cVar;
        } catch (Throwable th5) {
            th = th5;
            aVar = null;
            cVar = null;
        }
    }

    @NonNull
    private com.netease.nimlib.net.a.b.c.c a(String str, Map<String, String> map) throws Throwable {
        String str2;
        InputStream inputStream;
        int responseCode;
        String string;
        com.netease.nimlib.net.a.b.c.c cVar;
        Map<String, List<String>> requestProperties;
        String strB = w.b();
        com.netease.nimlib.n.e.a(strB, g.NOS);
        try {
            try {
                try {
                    this.f15722b = com.netease.nimlib.net.a.c.b.a(str, "GET");
                    com.netease.nimlib.net.a.c.b.a(this.f15722b, "NIM-Android-NOS-QUERY-V10.2.6-beta", com.netease.nimlib.net.a.b.a.d().a(), com.netease.nimlib.net.a.b.a.d().b(), null);
                    com.netease.nimlib.net.a.c.b.a(this.f15722b, map);
                    try {
                        requestProperties = this.f15722b.getRequestProperties();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (requestProperties != null) {
                        Set<String> setKeySet = requestProperties.keySet();
                        JSONObject jSONObject = new JSONObject();
                        for (String str3 : setKeySet) {
                            String requestProperty = this.f15722b.getRequestProperty(str3);
                            if (str3 == null) {
                                str3 = "";
                            }
                            jSONObject.put(str3, requestProperty);
                        }
                        string = jSONObject.toString();
                    } else {
                        string = null;
                    }
                    try {
                        responseCode = this.f15722b.getResponseCode();
                        try {
                            inputStream = this.f15722b.getInputStream();
                        } catch (Exception e) {
                            str2 = string;
                            e = e;
                            inputStream = null;
                        }
                    } catch (Exception e2) {
                        str2 = string;
                        e = e2;
                        inputStream = null;
                        responseCode = 799;
                        com.netease.nimlib.log.c.b.a.d(n, "http get task exception, error code=" + responseCode, e);
                        com.netease.nimlib.n.e.a(strB, j.kGet, str, responseCode, str2, null, "NosUploader#executeQueryTask exception = " + e);
                        com.netease.nimlib.net.a.b.c.c cVar2 = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(), e);
                        com.netease.nimlib.net.a.c.b.b(inputStream);
                        this.f15722b.disconnect();
                        this.f15722b = null;
                        return cVar2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    com.netease.nimlib.net.a.c.b.b((InputStream) null);
                    this.f15722b.disconnect();
                    this.f15722b = null;
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                str2 = null;
                inputStream = null;
            }
            try {
                if (inputStream != null) {
                    String strA = com.netease.nimlib.net.a.c.b.a(inputStream);
                    com.netease.nimlib.log.c.b.a.c(n, "code: " + responseCode + ", result: " + strA);
                    JSONObject jSONObject2 = new JSONObject(strA);
                    if (!(responseCode == 200)) {
                        com.netease.nimlib.n.e.a(strB, j.kGet, str, responseCode, string, null, "NosUploader#executeQueryTask failed");
                    } else {
                        com.netease.nimlib.n.e.a(strB);
                    }
                    cVar = new com.netease.nimlib.net.a.b.c.c(responseCode, jSONObject2, null);
                } else {
                    com.netease.nimlib.n.e.a(strB, j.kGet, str, responseCode, string, null, "NosUploader#executeQueryTask http no response");
                    cVar = new com.netease.nimlib.net.a.b.c.c(899, new JSONObject(), null);
                }
                com.netease.nimlib.net.a.c.b.b(inputStream);
                this.f15722b.disconnect();
                this.f15722b = null;
                return cVar;
            } catch (Exception e4) {
                str2 = string;
                e = e4;
                com.netease.nimlib.log.c.b.a.d(n, "http get task exception, error code=" + responseCode, e);
                com.netease.nimlib.n.e.a(strB, j.kGet, str, responseCode, str2, null, "NosUploader#executeQueryTask exception = " + e);
                com.netease.nimlib.net.a.b.c.c cVar22 = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(), e);
                com.netease.nimlib.net.a.c.b.b(inputStream);
                this.f15722b.disconnect();
                this.f15722b = null;
                return cVar22;
            }
        } catch (Throwable th3) {
            th = th3;
            com.netease.nimlib.net.a.c.b.b((InputStream) null);
            this.f15722b.disconnect();
            this.f15722b = null;
            throw th;
        }
    }

    @NonNull
    private com.netease.nimlib.net.a.b.c.c a(Context context, String str, String str2, String str3, String str4) throws Throwable {
        com.netease.nimlib.net.a.b.c.c cVarA;
        String[] strArrC = c.a().c();
        if (strArrC != null && strArrC.length != 0) {
            com.netease.nimlib.log.c.b.a.c(n, "upload servers: " + Arrays.toString(strArrC));
            HashMap map = new HashMap();
            map.put("x-nos-token", str4);
            try {
                cVarA = null;
                for (String str5 : strArrC) {
                    try {
                        String strA = com.netease.nimlib.net.a.b.d.b.a(str5, str, str2, str3);
                        com.netease.nimlib.log.c.b.a.c(n, "break query upload server url: " + strA);
                        cVarA = a(strA, context, map);
                        if (this.f15723c || cVarA.a() == 200 || cVarA.a() == 404) {
                            return cVarA;
                        }
                    } catch (Exception e) {
                        e = e;
                        com.netease.nimlib.log.c.b.a.d(n, "get break offset exception", e);
                        return cVarA == null ? new com.netease.nimlib.net.a.b.c.c(500, new JSONObject(), null) : cVarA;
                    }
                }
                return cVarA;
            } catch (Exception e2) {
                e = e2;
                cVarA = null;
            }
        } else {
            com.netease.nimlib.log.c.b.a.f(n, "nos uploader getBreakOffset get nos upload ip null!");
            return new com.netease.nimlib.net.a.b.c.c(10000, null, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        return r1;
     */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.netease.nimlib.net.a.b.c.c a(String str, Context context, Map<String, String> map) throws Throwable {
        int iE = com.netease.nimlib.net.a.b.a.d().e();
        int i = 0;
        com.netease.nimlib.net.a.b.c.c cVarA = null;
        while (true) {
            int i2 = i + 1;
            if (i >= iE || this.f15723c) {
                break;
            }
            String str2 = n;
            com.netease.nimlib.log.c.b.a.c(str2, "query offset with url: " + str + ", retry times: " + i2);
            cVarA = a(str, map);
            if (cVarA.a() == 200) {
                com.netease.nimlib.log.c.b.a.c(str2, "get break offset result:" + cVarA.b().toString());
                return cVarA;
            }
            if (cVarA.a() == 404) {
                com.netease.nimlib.log.c.b.a.c(str2, "upload file is expired in server side.");
                return cVarA;
            }
            i = i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.netease.nimlib.net.a.b.c.c a(String str, byte[] bArr) throws Throwable {
        int iD = com.netease.nimlib.net.a.b.a.d().d();
        com.netease.nimlib.log.c.b.a.c(n, "user set the retry times is : " + iD);
        int i = 0;
        int i2 = -1;
        com.netease.nimlib.net.a.b.c.c cVarB = null;
        while (true) {
            int i3 = i + 1;
            if (i >= iD) {
                break;
            }
            try {
                if (this.f15723c) {
                    break;
                }
                String str2 = n;
                com.netease.nimlib.log.c.b.a.c(str2, "put block to server side with url: " + str + ", length: " + bArr.length + ", retryTime: " + i3);
                i.a().b(this.l.a());
                cVarB = b(str, bArr);
                if (this.f15723c) {
                    return cVarB;
                }
                int iA = cVarB.a();
                if (iA != 200) {
                    i.a().a(this.l.a(), str, iA);
                }
                if (iA == 200) {
                    com.netease.nimlib.log.c.b.a.c(str2, "http post result is back, result:" + cVarB.toString() + ", retryTime: " + i3);
                    JSONObject jSONObjectB = cVarB.b();
                    if (jSONObjectB != null && jSONObjectB.has(f.X) && jSONObjectB.has("offset")) {
                        i2 = cVarB.b().getInt("offset");
                        com.netease.nimlib.log.c.b.a.c(str2, "http post result success with context: " + this.e + ", offset: " + i2);
                    }
                } else {
                    if (iA == 403 || iA == 500 || iA == 520) {
                        break;
                    }
                    if (iA == 799) {
                        i2 = -4;
                    } else if (iA == 899) {
                        i2 = -5;
                    } else if (iA == 1099) {
                        return cVarB;
                    }
                }
                if (i2 > 0) {
                    com.netease.nimlib.log.c.b.a.c(str2, "retryPutFile with success result: " + i2);
                    return cVarB;
                }
                i = i3;
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.d(n, "put file exception", e);
            }
        }
        return cVarB;
    }
}
