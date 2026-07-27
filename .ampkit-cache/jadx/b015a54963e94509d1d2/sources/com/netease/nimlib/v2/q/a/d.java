package com.netease.nimlib.v2.q.a;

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
import com.netease.nimlib.net.a.b.c.e;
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
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile HttpURLConnection f17534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile HttpURLConnection f17535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile boolean f17536c = false;
    protected volatile boolean d = false;
    protected Context e;
    protected String f;
    protected String g;
    protected String h;
    protected File i;
    protected Object j;
    protected String k;
    protected e l;
    protected long m;
    private com.netease.nimlib.net.a.b.c.b n;
    private final b o;

    public d(b bVar, Context context, String str, String str2, String str3, File file, Object obj, String str4, e eVar) {
        this.o = bVar;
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
        if (this.f17535b != null) {
            this.f17535b.disconnect();
        }
        if (this.f17534a != null) {
            this.f17534a.disconnect();
        }
    }

    public void a(com.netease.nimlib.net.a.b.c.b bVar) {
        this.n = bVar;
    }

    public boolean b() {
        return this.f17536c;
    }

    public com.netease.nimlib.net.a.b.c.a c() throws Throwable {
        com.netease.nimlib.log.c.b.a.d("V2NosUploader", "uploading is starting");
        this.d = true;
        if (this.f17536c) {
            com.netease.nimlib.log.c.b.a.d("V2NosUploader", "uploading is canceled");
            return null;
        }
        try {
            if (TextUtils.isEmpty(this.l.a())) {
                this.l.a(m.b(this.i.getPath()));
            }
            String str = this.k;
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
            if ((this.m >= this.i.length() && this.i.length() != 0) || this.m < 0) {
                com.netease.nimlib.net.a.b.c.a aVar = new com.netease.nimlib.net.a.b.c.a(this.j, this.k, 699, "", "", null, new com.netease.nimlib.net.a.b.b.a("offset is invalid in server side, with offset: " + this.m + ", file length: " + this.i.length()));
                a(aVar);
                return aVar;
            }
            com.netease.nimlib.log.c.b.a.d("V2NosUploader", "uploading file: " + this.i.getPath() + ", offset: " + this.m + ", length: " + this.i.length());
            com.netease.nimlib.net.a.b.c.c cVarA2 = a(this.e, this.i, this.m, this.o.c().c(), this.g, this.h, this.f, this.k);
            if (cVarA2 == null) {
                cVarA2 = new com.netease.nimlib.net.a.b.c.c(500, new JSONObject(), null);
            }
            com.netease.nimlib.log.c.b.a.d("V2NosUploader", "upload result = " + cVarA2);
            return a(new com.netease.nimlib.net.a.b.c.a(this.j, this.k, cVarA2.a(), com.netease.nimlib.net.a.b.e.b.a(cVarA2, "requestID"), com.netease.nimlib.net.a.b.e.b.a(cVarA2, "callbackRetMsg"), cVarA2.b() == null ? "" : cVarA2.b().toString(), null));
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("V2NosUploader", "offset result exception", e);
            com.netease.nimlib.net.a.b.c.a aVar2 = new com.netease.nimlib.net.a.b.c.a(this.j, this.k, 799, "", "", null, e);
            a(aVar2);
            return aVar2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private com.netease.nimlib.net.a.b.c.c b(String str, byte[] bArr) throws Throwable {
        String str2;
        InputStream inputStream;
        String str3;
        int responseCode;
        int i;
        com.netease.nimlib.net.a.b.c.c cVar;
        String str4;
        com.netease.nimlib.net.a.b.c.c cVar2;
        String string;
        com.netease.nimlib.log.c.b.a.c("V2NosUploader", "http post task is executing");
        String strB = w.b();
        com.netease.nimlib.n.e.a(strB, g.NOS);
        try {
            try {
                try {
                    this.f17534a = com.netease.nimlib.net.a.c.b.a(str, "POST");
                    String strC = this.o.d().c();
                    com.netease.nimlib.net.a.c.b.a(this.f17534a, "NIM-Android-NOS-Upload-V10.2.6-beta", this.o.c().a(), this.o.c().b(), strC);
                    com.netease.nimlib.net.a.c.b.a(this.f17534a, bArr.length);
                    if (com.netease.nimlib.net.a.c.b.a(this.f17534a) && !TextUtils.isEmpty(strC)) {
                        com.netease.nimlib.net.a.c.b.a(this.f17534a, "Host", strC);
                    }
                    com.netease.nimlib.net.a.c.b.a(this.f17534a, "x-nos-token", this.f);
                    e eVar = this.l;
                    if (eVar != null) {
                        if (TextUtils.isEmpty(eVar.b())) {
                            com.netease.nimlib.net.a.c.b.a(this.f17534a, "Content-Type", "application/octet-stream");
                        } else {
                            com.netease.nimlib.net.a.c.b.a(this.f17534a, "Content-Type", this.l.b());
                        }
                        if (!TextUtils.isEmpty(this.l.a())) {
                            com.netease.nimlib.net.a.c.b.a(this.f17534a, "Content-MD5", this.l.a());
                        }
                        if (this.l.c() != null && this.l.c().size() > 0) {
                            for (Map.Entry<String, String> entry : this.l.c().entrySet()) {
                                com.netease.nimlib.net.a.c.b.a(this.f17534a, "x-nos-meta-" + entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    try {
                        Map<String, List<String>> requestProperties = this.f17534a.getRequestProperties();
                        if (requestProperties != null) {
                            Set<String> setKeySet = requestProperties.keySet();
                            JSONObject jSONObject = new JSONObject();
                            for (String str5 : setKeySet) {
                                String requestProperty = this.f17534a.getRequestProperty(str5);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                jSONObject.put(str5, requestProperty);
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
                        com.netease.nimlib.net.a.c.b.a(this.f17534a, bArr);
                        responseCode = this.f17534a.getResponseCode();
                        try {
                            inputStream = this.f17534a.getInputStream();
                        } catch (SSLPeerUnverifiedException e) {
                            e = e;
                            i = responseCode;
                            inputStream = null;
                        } catch (Exception e2) {
                            e = e2;
                            inputStream = null;
                        }
                    } catch (SSLPeerUnverifiedException e3) {
                        e = e3;
                        inputStream = null;
                        str3 = str4;
                        i = 799;
                        com.netease.nimlib.n.e.a(strB, j.kPost, str, i, str3, null, "NosUploader#post exception = " + e);
                        com.netease.nimlib.log.c.b.a.f("V2NosUploader", "http post exception, e=SSL_PEER_UNVERIFIED_EXCEPTION," + e.getMessage());
                        cVar = new com.netease.nimlib.net.a.b.c.c(1099, new JSONObject(), e);
                        com.netease.nimlib.net.a.c.b.b(inputStream);
                        this.f17534a.disconnect();
                        this.f17534a = null;
                        return cVar;
                    } catch (Exception e4) {
                        e = e4;
                        inputStream = null;
                        str2 = str4;
                        responseCode = 799;
                        com.netease.nimlib.n.e.a(strB, j.kPost, str, responseCode, str2, null, "NosUploader#post exception = " + e);
                        com.netease.nimlib.log.c.b.a.d("V2NosUploader", "http post exception, status code=" + responseCode, e);
                        cVar = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(), e);
                        com.netease.nimlib.net.a.c.b.b(inputStream);
                        this.f17534a.disconnect();
                        this.f17534a = null;
                        return cVar;
                    }
                    try {
                        if (inputStream != null) {
                            String strA = com.netease.nimlib.net.a.c.b.a(inputStream);
                            if (responseCode == 200) {
                                com.netease.nimlib.log.c.b.a.c("V2NosUploader", "http post response is correct, response: " + strA);
                            } else {
                                com.netease.nimlib.log.c.b.a.c("V2NosUploader", "http post response is failed, status code: " + responseCode);
                            }
                            com.netease.nimlib.net.a.b.c.c cVar3 = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(strA), null);
                            if (responseCode == 200) {
                                cVar2 = cVar3;
                                com.netease.nimlib.n.e.a(strB);
                            } else {
                                cVar2 = cVar3;
                                com.netease.nimlib.n.e.a(strB, j.kPost, str, responseCode, str4, null, "NosUploader#post failed");
                            }
                            cVar = cVar2;
                        } else {
                            com.netease.nimlib.net.a.b.c.c cVar4 = new com.netease.nimlib.net.a.b.c.c(899, null, null);
                            com.netease.nimlib.n.e.a(strB, j.kPost, str, responseCode, str4, null, "NosUploader#post http no response");
                            cVar = cVar4;
                        }
                    } catch (SSLPeerUnverifiedException e5) {
                        e = e5;
                        i = responseCode;
                        str3 = str4;
                        com.netease.nimlib.n.e.a(strB, j.kPost, str, i, str3, null, "NosUploader#post exception = " + e);
                        com.netease.nimlib.log.c.b.a.f("V2NosUploader", "http post exception, e=SSL_PEER_UNVERIFIED_EXCEPTION," + e.getMessage());
                        cVar = new com.netease.nimlib.net.a.b.c.c(1099, new JSONObject(), e);
                    } catch (Exception e6) {
                        e = e6;
                        str2 = str4;
                        com.netease.nimlib.n.e.a(strB, j.kPost, str, responseCode, str2, null, "NosUploader#post exception = " + e);
                        com.netease.nimlib.log.c.b.a.d("V2NosUploader", "http post exception, status code=" + responseCode, e);
                        cVar = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(), e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    com.netease.nimlib.net.a.c.b.b((InputStream) null);
                    this.f17534a.disconnect();
                    this.f17534a = null;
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
            this.f17534a.disconnect();
            this.f17534a = null;
            return cVar;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void a() {
        com.netease.nimlib.log.c.b.a.c("V2NosUploader", "uploading is canceling");
        this.f17536c = true;
        d();
        if (this.d) {
            return;
        }
        a((com.netease.nimlib.net.a.b.c.a) null);
        this.d = true;
    }

    private com.netease.nimlib.net.a.b.c.a a(@Nullable com.netease.nimlib.net.a.b.c.a aVar) {
        if (!this.f17536c && aVar != null) {
            if (aVar.b() == 200 && aVar.d() == null) {
                this.n.a(aVar);
                return aVar;
            }
            this.n.b(aVar);
            int iB = aVar.b();
            if (iB == 799 || iB == 899 || iB == 500) {
                this.o.b();
            }
            com.netease.nimlib.log.c.b.a.e("V2NosUploader", "upload error with code: " + aVar.b());
            return aVar;
        }
        com.netease.nimlib.net.a.b.c.a aVar2 = new com.netease.nimlib.net.a.b.c.a(this.j, this.k, 600, "", "", "uploading is cancelled", null);
        this.n.c(aVar2);
        return aVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0113, code lost:
    
        r12 = r25.b().getInt("offset");
        com.netease.nimlib.n.o.a().a(r1.l.a(), r12);
        r2 = r25.b().getString(com.umeng.analytics.pro.f.X);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x013b, code lost:
    
        if (r2.equals(r1.k) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x013d, code lost:
    
        r1.n.a(r1.j, r1.k, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0146, code lost:
    
        r1.k = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014c, code lost:
    
        r14 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x014f, code lost:
    
        r1.n.a(r1.j, r12, r9);
        r2 = r20 + 1;
        com.netease.nimlib.log.c.b.a.c("V2NosUploader", "http post success, offset: " + r12 + ", len: " + r9 + ", this is " + r2 + " block uploaded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x017f, code lost:
    
        if (r12 != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0183, code lost:
    
        if (r9 != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0185, code lost:
    
        r23 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0187, code lost:
    
        if (r26 != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0189, code lost:
    
        r20 = r2;
        r5 = java.lang.Math.min(r24 * 2, 1048576);
        r2 = r12;
        r4 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x019a, code lost:
    
        r20 = r2;
        r2 = r12;
        r4 = r23;
        r5 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01a3, code lost:
    
        r12 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0217, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0252, code lost:
    
        r1 = r33;
        r7 = r14;
        r13 = r26;
     */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0286 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.netease.nimlib.net.a.b.c.c a(Context context, File file, long j, int i, String str, String str2, String str3, String str4) {
        com.netease.nimlib.net.a.b.e.a aVar;
        com.netease.nimlib.net.a.b.c.c cVarA;
        com.netease.nimlib.net.a.b.e.a aVar2;
        boolean z;
        d dVar = this;
        long length = file.length();
        com.netease.nimlib.log.c.b.a.c("V2NosUploader", "file length is: " + length);
        o.a().a(dVar.l.a(), n.kResourceUploadWayNOS.a(), length, j);
        dVar.k = str4;
        try {
            com.netease.nimlib.net.a.b.e.a aVarA = com.netease.nimlib.net.a.b.e.b.a(context, file, str2);
            long j2 = j;
            int iMin = i;
            boolean z2 = true;
            com.netease.nimlib.net.a.b.c.c cVar = null;
            boolean z3 = false;
            int i2 = 0;
            while (z2 && (j2 < length || (j2 == 0 && length == 0))) {
                try {
                    if (dVar.f17536c) {
                        break;
                    }
                    long j3 = length - j2;
                    int iMin2 = (int) Math.min(iMin, j3);
                    byte[] bArrA = aVarA.a(j2, iMin2);
                    com.netease.nimlib.log.c.b.a.c("V2NosUploader", "upload block size is: " + iMin2);
                    d dVar2 = this;
                    int i3 = iMin;
                    boolean z4 = z2;
                    String[] strArrA = dVar2.o.a();
                    if (strArrA != null && strArrA.length != 0) {
                        int length2 = strArrA.length;
                        boolean z5 = z4;
                        int i4 = i3;
                        cVarA = cVar;
                        boolean z6 = z3;
                        boolean z7 = false;
                        int i5 = 0;
                        int i6 = 0;
                        byte[] bArrA2 = bArrA;
                        int i7 = iMin2;
                        while (true) {
                            if (i5 >= length2) {
                                aVar2 = aVarA;
                                z2 = z5;
                                iMin = i4;
                                cVar = cVarA;
                                break;
                            }
                            int i8 = length2;
                            try {
                                String str5 = strArrA[i5];
                                boolean z8 = z7;
                                int i9 = i5;
                                if (((long) i7) + j2 >= length) {
                                    try {
                                        com.netease.nimlib.log.c.b.a.c("V2NosUploader", "upload block is the last block");
                                        z = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        aVar = aVarA;
                                        try {
                                            com.netease.nimlib.log.c.b.a.d("V2NosUploader", "upload block exception", th);
                                            return cVarA;
                                        } finally {
                                            if (aVar != null) {
                                                aVar.b();
                                            }
                                        }
                                    }
                                } else {
                                    z = z8;
                                }
                                int i10 = i7;
                                byte[] bArr = bArrA2;
                                String strA = com.netease.nimlib.net.a.b.d.b.a(str5, str, str2, dVar2.k, j2, z);
                                com.netease.nimlib.log.c.b.a.c("V2NosUploader", "upload file to: " + str5 + HXBridgeUtil.SPLIT_MARK + str);
                                cVarA = dVar2.a(strA, bArr);
                                if (dVar2.f17536c) {
                                    aVarA.b();
                                    return cVarA;
                                }
                                int iA = cVarA.a();
                                if (iA == 200) {
                                    break;
                                }
                                com.netease.nimlib.net.a.b.e.a aVar3 = aVarA;
                                if (iA == 403) {
                                    com.netease.nimlib.log.c.b.a.e("V2NosUploader", "token is expired, token: " + str3 + ", offset: " + j2);
                                    aVar3.b();
                                    return cVarA;
                                }
                                if (iA != 520) {
                                    int i11 = i6 + 1;
                                    if (i11 >= strArrA.length) {
                                        com.netease.nimlib.log.c.b.a.e("V2NosUploader", "upload block failed with all tries, offset: " + j2);
                                        z5 = false;
                                    }
                                    com.netease.nimlib.log.c.b.a.e("V2NosUploader", "http post failed: " + i11);
                                    if (iA == 1099 || z6) {
                                        bArrA2 = bArr;
                                    } else {
                                        int iMax = Math.max(i4 / 2, i);
                                        int iMin3 = (int) Math.min(iMax, j3);
                                        bArrA2 = aVar3.a(j2, iMin3);
                                        i10 = iMin3;
                                        i4 = iMax;
                                        z6 = true;
                                    }
                                    dVar2 = this;
                                    i5 = i9 + 1;
                                    i6 = i11;
                                    aVarA = aVar3;
                                    z7 = z;
                                    i7 = i10;
                                    length2 = i8;
                                } else {
                                    com.netease.nimlib.log.c.b.a.e("V2NosUploader", "callback error.");
                                    aVar3.b();
                                    return cVarA;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                aVar2 = aVarA;
                            }
                        }
                    }
                    aVar2 = aVarA;
                    try {
                        com.netease.nimlib.log.c.b.a.f("V2NosUploader", "nos uploader putFile get nos upload ip null!");
                        cVar = new com.netease.nimlib.net.a.b.c.c(10000, null, null);
                        break;
                    } catch (Throwable th3) {
                        th = th3;
                        cVarA = cVar;
                        aVar = aVar2;
                        com.netease.nimlib.log.c.b.a.d("V2NosUploader", "upload block exception", th);
                        return cVarA;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    aVar2 = aVarA;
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
            cVarA = null;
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
                    this.f17535b = com.netease.nimlib.net.a.c.b.a(str, "GET");
                    com.netease.nimlib.net.a.c.b.a(this.f17535b, "NIM-Android-NOS-QUERY-V10.2.6-beta", this.o.c().a(), this.o.c().b(), null);
                    com.netease.nimlib.net.a.c.b.a(this.f17535b, map);
                    try {
                        requestProperties = this.f17535b.getRequestProperties();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (requestProperties != null) {
                        Set<String> setKeySet = requestProperties.keySet();
                        JSONObject jSONObject = new JSONObject();
                        for (String str3 : setKeySet) {
                            String requestProperty = this.f17535b.getRequestProperty(str3);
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
                        responseCode = this.f17535b.getResponseCode();
                        try {
                            inputStream = this.f17535b.getInputStream();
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
                        com.netease.nimlib.log.c.b.a.d("V2NosUploader", "http get task exception, error code=" + responseCode, e);
                        com.netease.nimlib.n.e.a(strB, j.kGet, str, responseCode, str2, null, "NosUploader#executeQueryTask exception = " + e);
                        com.netease.nimlib.net.a.b.c.c cVar2 = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(), e);
                        com.netease.nimlib.net.a.c.b.b(inputStream);
                        this.f17535b.disconnect();
                        this.f17535b = null;
                        return cVar2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    com.netease.nimlib.net.a.c.b.b((InputStream) null);
                    this.f17535b.disconnect();
                    this.f17535b = null;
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
                    com.netease.nimlib.log.c.b.a.c("V2NosUploader", "code: " + responseCode + ", result: " + strA);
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
                this.f17535b.disconnect();
                this.f17535b = null;
                return cVar;
            } catch (Exception e4) {
                str2 = string;
                e = e4;
                com.netease.nimlib.log.c.b.a.d("V2NosUploader", "http get task exception, error code=" + responseCode, e);
                com.netease.nimlib.n.e.a(strB, j.kGet, str, responseCode, str2, null, "NosUploader#executeQueryTask exception = " + e);
                com.netease.nimlib.net.a.b.c.c cVar22 = new com.netease.nimlib.net.a.b.c.c(responseCode, new JSONObject(), e);
                com.netease.nimlib.net.a.c.b.b(inputStream);
                this.f17535b.disconnect();
                this.f17535b = null;
                return cVar22;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @NonNull
    private com.netease.nimlib.net.a.b.c.c a(Context context, String str, String str2, String str3, String str4) throws Throwable {
        com.netease.nimlib.net.a.b.c.c cVarA;
        String[] strArrA = this.o.a();
        if (strArrA != null && strArrA.length != 0) {
            com.netease.nimlib.log.c.b.a.c("V2NosUploader", "upload servers: " + Arrays.toString(strArrA));
            HashMap map = new HashMap();
            map.put("x-nos-token", str4);
            try {
                cVarA = null;
                for (String str5 : strArrA) {
                    try {
                        String strA = com.netease.nimlib.net.a.b.d.b.a(str5, str, str2, str3);
                        com.netease.nimlib.log.c.b.a.c("V2NosUploader", "break query upload server url: " + strA);
                        cVarA = a(strA, context, map);
                        if (this.f17536c || cVarA.a() == 200 || cVarA.a() == 404) {
                            return cVarA;
                        }
                    } catch (Exception e) {
                        e = e;
                        com.netease.nimlib.log.c.b.a.d("V2NosUploader", "get break offset exception", e);
                        return cVarA == null ? new com.netease.nimlib.net.a.b.c.c(500, new JSONObject(), null) : cVarA;
                    }
                }
                return cVarA;
            } catch (Exception e2) {
                e = e2;
                cVarA = null;
            }
        } else {
            com.netease.nimlib.log.c.b.a.f("V2NosUploader", "nos uploader getBreakOffset get nos upload ip null!");
            return new com.netease.nimlib.net.a.b.c.c(10000, null, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006c, code lost:
    
        return r1;
     */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.netease.nimlib.net.a.b.c.c a(String str, Context context, Map<String, String> map) throws Throwable {
        int iE = this.o.c().e();
        int i = 0;
        com.netease.nimlib.net.a.b.c.c cVar = null;
        while (true) {
            int i2 = i + 1;
            if (i >= iE || this.f17536c) {
                break;
            }
            com.netease.nimlib.log.c.b.a.c("V2NosUploader", "query offset with url: " + str + ", retry times: " + i2);
            com.netease.nimlib.net.a.b.c.c cVarA = a(str, map);
            if (cVarA.a() == 200) {
                com.netease.nimlib.log.c.b.a.c("V2NosUploader", "get break offset result:" + cVarA.b().toString());
                return cVarA;
            }
            if (cVarA.a() == 404) {
                com.netease.nimlib.log.c.b.a.c("V2NosUploader", "upload file is expired in server side.");
                return cVarA;
            }
            cVar = cVarA;
            i = i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009f, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.netease.nimlib.net.a.b.c.c a(String str, byte[] bArr) throws Throwable {
        int iD = this.o.c().d();
        com.netease.nimlib.log.c.b.a.c("V2NosUploader", "user set the retry times is : " + iD);
        int i = 0;
        int i2 = -1;
        com.netease.nimlib.net.a.b.c.c cVarB = null;
        while (true) {
            int i3 = i + 1;
            if (i >= iD) {
                break;
            }
            try {
                if (this.f17536c) {
                    break;
                }
                com.netease.nimlib.log.c.b.a.c("V2NosUploader", "put block to server side with url: " + str + ", length: " + bArr.length + ", retryTime: " + i3);
                i.a().b(this.l.a());
                cVarB = b(str, bArr);
                if (this.f17536c) {
                    return cVarB;
                }
                int iA = cVarB.a();
                if (iA != 200) {
                    i.a().a(this.l.a(), str, iA);
                }
                if (iA == 200) {
                    com.netease.nimlib.log.c.b.a.c("V2NosUploader", "http post result is back, result:" + cVarB.toString() + ", retryTime: " + i3);
                    JSONObject jSONObjectB = cVarB.b();
                    if (jSONObjectB != null && jSONObjectB.has(f.X) && jSONObjectB.has("offset")) {
                        int i4 = cVarB.b().getInt("offset");
                        com.netease.nimlib.log.c.b.a.c("V2NosUploader", "http post result success with context: " + this.e + ", offset: " + i4);
                        i2 = i4;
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
                    com.netease.nimlib.log.c.b.a.c("V2NosUploader", "retryPutFile with success result: " + i2);
                    return cVarB;
                }
                i = i3;
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.d("V2NosUploader", "put file exception", e);
            }
        }
        return cVarB;
    }
}
