package com.netease.nimlib.biz.b;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.netease.nim.highavailable.FCSChannelResponseCallback;
import com.netease.nim.highavailable.FCSCustomAuthTokenCallback;
import com.netease.nim.highavailable.FCSDownloadCallback;
import com.netease.nim.highavailable.FCSUploadCallback;
import com.netease.nim.highavailable.HighAvailableFCSCallback;
import com.netease.nim.highavailable.HighAvailableFCSService;
import com.netease.nim.highavailable.HighAvailableObject;
import com.netease.nim.highavailable.enums.HAvailableDownloadAuthType;
import com.netease.nim.highavailable.enums.HAvailableFCSChannelFunID;
import com.netease.nim.highavailable.enums.HAvailableFCSDownloadType;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nim.highavailable.enums.HAvailableFCSUploadPluginTag;
import com.netease.nimlib.biz.b.b;
import com.netease.nimlib.biz.d.d.f;
import com.netease.nimlib.biz.e.d.h;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.m.d;
import com.netease.nimlib.n.b.m;
import com.netease.nimlib.n.n;
import com.netease.nimlib.n.o;
import com.netease.nimlib.sdk.FcsDownloadAuthStrategy;
import defpackage.fs4;
import defpackage.os4;
import defpackage.ws4;
import defpackage.ys4;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"DefaultLocale"})
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f14349c = new Handler(Looper.getMainLooper());
    private final Handler d = com.netease.nimlib.c.b.a.c().a("fcs_handler");
    private HighAvailableFCSService e = null;
    private final List<a> g = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f14348b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.netease.nimlib.biz.g.a f14347a = new com.netease.nimlib.biz.g.a(2, 30);
    private static Semaphore f = new Semaphore(1);

    /* JADX INFO: renamed from: com.netease.nimlib.biz.b.b$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14385a;

        static {
            int[] iArr = new int[HAvailableFCSChannelFunID.values().length];
            f14385a = iArr;
            try {
                iArr[HAvailableFCSChannelFunID.kInvalidFunID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14385a[HAvailableFCSChannelFunID.kFILE_QUICK_TRANSFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14385a[HAvailableFCSChannelFunID.kGET_SAFE_URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14385a[HAvailableFCSChannelFunID.kGET_SERVER_TIME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14385a[HAvailableFCSChannelFunID.kFCS_POLICY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14385a[HAvailableFCSChannelFunID.kFCS_AUTHORIZATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14385a[HAvailableFCSChannelFunID.kFCS_BACK_SOURCE_TOKEN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "start unInit");
        com.netease.nimlib.h.b.a().f();
        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "unInit success");
    }

    public void d() {
        this.d.post(new Runnable() { // from class: com.netease.nimlib.biz.b.b.2
            @Override // java.lang.Runnable
            public void run() {
                b.this.h();
            }
        });
    }

    public boolean e() {
        boolean z = com.netease.nimlib.h.b.a().e() && this.e != null;
        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_INIT isInit  " + z);
        return z;
    }

    public void f() {
        if (this.g.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD cancelAllDownload downloadInfoList is empty");
            return;
        }
        if (e()) {
            for (a aVar : this.g) {
                long jA = aVar.a();
                com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD cancelAllDownload stopDownload downloadTaskId = " + jA);
                this.e.stopDownload(jA);
                aVar.f();
            }
        } else {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD cancelAllDownload highavailable is not init ");
            for (a aVar2 : this.g) {
                com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD cancelAllDownload stopDownload downloadTaskId = " + aVar2.a());
                aVar2.f();
            }
        }
        this.g.clear();
    }

    public boolean b() {
        boolean zF = l.f();
        boolean zR = com.netease.nimlib.e.r();
        boolean z = zF && zR;
        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "current mix store enable = " + zF + ",enableFcs option = " + zR);
        return z;
    }

    public void c() {
        if (e()) {
            this.e.setAppInfo(com.netease.nimlib.c.d(), com.netease.nimlib.e.b());
            FcsDownloadAuthStrategy fcsDownloadAuthStrategyS = com.netease.nimlib.e.s();
            if (fcsDownloadAuthStrategyS != null) {
                HAvailableDownloadAuthType downloadAuthType = fcsDownloadAuthStrategyS.getDownloadAuthType();
                if (downloadAuthType != null) {
                    com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "FCS_INIT refreshConfig download auth type = " + downloadAuthType.getValue());
                } else {
                    com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "FCS_INIT refreshConfig download auth type = null");
                }
                this.e.setAuthType(downloadAuthType);
                Pair<String, String> authRefer = fcsDownloadAuthStrategyS.getAuthRefer();
                if (authRefer == null) {
                    com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "FCS_INIT refreshConfig refer = null ,ua = null ");
                    return;
                }
                com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "FCS_INIT refreshConfig refer = " + ((String) authRefer.first) + " ,ua = " + ((String) authRefer.second));
                this.e.setUA((String) authRefer.first, (String) authRefer.second);
            }
        }
    }

    public static b a() {
        return f14348b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final com.netease.nimlib.c.a<Boolean> aVar) {
        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "start initPri");
        try {
            f.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.e = com.netease.nimlib.h.b.a().g();
        if (com.netease.nimlib.h.b.a().e() && this.e != null) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "initPri already init");
            f.release();
            this.f14349c.post(new Runnable() { // from class: com.netease.nimlib.biz.b.b.3
                @Override // java.lang.Runnable
                public void run() {
                    com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "already init, post callback");
                    com.netease.nimlib.c.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.onCallback(Boolean.TRUE);
                    }
                }
            });
        } else {
            if (!HighAvailableObject.isLoadLibSuccess()) {
                com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "init load lib failed,retry");
                HighAvailableObject.loadLibrary();
            }
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "start initFCSService");
            com.netease.nimlib.h.b.a().a(new HighAvailableFCSCallback() { // from class: com.netease.nimlib.biz.b.b.4
                @Override // com.netease.nim.highavailable.HighAvailableFCSCallback
                public void fcsChannelRequest(final HAvailableFCSChannelFunID hAvailableFCSChannelFunID, int i, final long j, byte[] bArr, final FCSChannelResponseCallback fCSChannelResponseCallback) {
                    final int value = hAvailableFCSChannelFunID.getValue();
                    com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "fcsChannelRequest: fun_id = " + value + ", code = " + i + ", sn = " + j);
                    switch (AnonymousClass8.f14385a[hAvailableFCSChannelFunID.ordinal()]) {
                        case 2:
                            if (bArr != null) {
                                i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.b(bArr)) { // from class: com.netease.nimlib.biz.b.b.4.2
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "[SID 6,CID 18] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
                                            fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), aVar2.r(), j, null);
                                            return;
                                        }
                                        byte[] bArrC = ((com.netease.nimlib.biz.e.d.a) aVar2).c();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[SID 6,CID 18] response: fun_id = ");
                                        sb.append(value);
                                        sb.append(", code = ");
                                        sb.append(aVar2.r());
                                        sb.append(", sn = ");
                                        sb.append(j);
                                        sb.append(", body.length = ");
                                        sb.append(bArrC == null ? null : Integer.valueOf(bArrC.length));
                                        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrC);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "[SID 6,CID 18] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                        case 3:
                            if (bArr != null) {
                                i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.i(bArr)) { // from class: com.netease.nimlib.biz.b.b.4.3
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "[SID 6,CID 22] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
                                            fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), aVar2.r(), j, null);
                                            return;
                                        }
                                        byte[] bArrB = ((h) aVar2).b();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[SID 6,CID 22] response: fun_id = ");
                                        sb.append(value);
                                        sb.append(", code = ");
                                        sb.append(aVar2.r());
                                        sb.append(", sn = ");
                                        sb.append(j);
                                        sb.append(", body.length = ");
                                        sb.append(bArrB == null ? null : Integer.valueOf(bArrB.length));
                                        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrB);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "[SID 6,CID 22] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                        case 4:
                            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "[SID 6 , CID 23] request kGET_SERVER_TIME");
                            i.a().b().a(new d.a() { // from class: com.netease.nimlib.biz.b.b.4.4
                                @Override // com.netease.nimlib.m.d.a
                                public void a(long j2) {
                                    com.netease.nimlib.log.c.b.a.d("HighAvailableManager", String.format("[SID 6 , CID 23] kGET_SERVER_TIME onSuccess %s", Long.valueOf(j2)));
                                    com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
                                    bVar.a(j2);
                                    byte[] bArrArray = bVar.b().array();
                                    fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, Arrays.copyOf(bArrArray, bArrArray.length));
                                }

                                @Override // com.netease.nimlib.m.d.a
                                public void a(int i2, String str) {
                                    com.netease.nimlib.log.c.b.a.d("HighAvailableManager", String.format("[SID 6 , CID 23] kGET_SERVER_TIME onFailed %s %s", Integer.valueOf(i2), str));
                                    fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), i2, j, null);
                                }
                            }, false);
                            break;
                        case 5:
                            if (bArr != null) {
                                i.a().a(new com.netease.nimlib.biz.g.c(new f(bArr)) { // from class: com.netease.nimlib.biz.b.b.4.5
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "[SID 6,CID 28] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
                                            fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), aVar2.r(), j, null);
                                            return;
                                        }
                                        byte[] bArrA = ((com.netease.nimlib.biz.e.d.e) aVar2).a();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[SID 6,CID 28] response: fun_id = ");
                                        sb.append(value);
                                        sb.append(", code = ");
                                        sb.append(aVar2.r());
                                        sb.append(", sn = ");
                                        sb.append(j);
                                        sb.append(", body.length = ");
                                        sb.append(bArrA == null ? null : Integer.valueOf(bArrA.length));
                                        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrA);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "[SID 6,CID 28] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                        case 6:
                            if (bArr != null) {
                                i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.e(bArr)) { // from class: com.netease.nimlib.biz.b.b.4.6
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "[SID 6,CID 29] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
                                            fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), aVar2.r(), j, null);
                                            return;
                                        }
                                        byte[] bArrA = ((com.netease.nimlib.biz.e.d.d) aVar2).a();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[SID 6,CID 29] response: fun_id = ");
                                        sb.append(value);
                                        sb.append(", code = ");
                                        sb.append(aVar2.r());
                                        sb.append(", sn = ");
                                        sb.append(j);
                                        sb.append(", body.length = ");
                                        sb.append(bArrA == null ? null : Integer.valueOf(bArrA.length));
                                        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrA);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "[SID 6,CID 29] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                        case 7:
                            if (bArr != null) {
                                i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.d(bArr)) { // from class: com.netease.nimlib.biz.b.b.4.7
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "[SID 6,CID 30] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
                                            fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), aVar2.r(), j, null);
                                            return;
                                        }
                                        byte[] bArrA = ((com.netease.nimlib.biz.e.d.c) aVar2).a();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[SID 6,CID 30] response: fun_id = ");
                                        sb.append(value);
                                        sb.append(", code = ");
                                        sb.append(aVar2.r());
                                        sb.append(", sn = ");
                                        sb.append(j);
                                        sb.append(", body.length = ");
                                        sb.append(bArrA == null ? null : Integer.valueOf(bArrA.length));
                                        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrA);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "[SID 6,CID 30] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                    }
                }

                @Override // com.netease.nim.highavailable.HighAvailableFCSCallback
                public void getCustomAuthToken(String str, FCSCustomAuthTokenCallback fCSCustomAuthTokenCallback) {
                    com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "getCustomAuthToken: url = " + str);
                    FcsDownloadAuthStrategy fcsDownloadAuthStrategyS = com.netease.nimlib.e.s();
                    if (fcsDownloadAuthStrategyS == null) {
                        fCSCustomAuthTokenCallback.onToken(null);
                    } else {
                        fCSCustomAuthTokenCallback.onToken(fcsDownloadAuthStrategyS.getCustomAuthToken(str));
                    }
                }

                @Override // com.netease.nim.highavailable.HighAvailableFCSCallback
                public void onInitCallback(final boolean z) {
                    com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "onInitCallback: result = " + z);
                    b.this.e = com.netease.nimlib.h.b.a().g();
                    b.this.c();
                    b.f.release();
                    b.this.f14349c.post(new Runnable() { // from class: com.netease.nimlib.biz.b.b.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "onInitCallback post callback");
                            com.netease.nimlib.c.a aVar2 = aVar;
                            if (aVar2 != null) {
                                aVar2.onCallback(Boolean.valueOf(z));
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.netease.nimlib.biz.b.b$5, reason: invalid class name */
    class AnonymousClass5 implements FCSDownloadCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f14377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.netease.nimlib.net.a.a.f f14378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f14379c;

        AnonymousClass5(a aVar, com.netease.nimlib.net.a.a.f fVar, String str) {
            this.f14377a = aVar;
            this.f14378b = fVar;
            this.f14379c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(HAvailableFCSErrorCode hAvailableFCSErrorCode, com.netease.nimlib.net.a.a.f fVar, a aVar, String str, int i) {
            if (hAvailableFCSErrorCode == HAvailableFCSErrorCode.kOK) {
                if (fVar != null) {
                    fVar.onOK(aVar);
                }
                n.a().b(str, com.netease.nimlib.n.b.h.kSucceed.a());
            } else if (hAvailableFCSErrorCode == HAvailableFCSErrorCode.kError || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kErrorMoveFile) {
                if (fVar != null) {
                    fVar.onFail(aVar, "" + i);
                }
                n.a().b(str, com.netease.nimlib.n.b.h.kFailed.a());
            }
        }

        @Override // com.netease.nim.highavailable.FCSDownloadCallback
        public void onDownloadProgress(final long j, final long j2) {
            com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "FCS_DOWNLOAD onDownloadProgress downloadSize = " + j + ",fileSize = " + j2);
            b bVar = b.this;
            final a aVar = this.f14377a;
            final com.netease.nimlib.net.a.a.f fVar = this.f14378b;
            bVar.a(new Runnable() { // from class: com.netease.nimlib.biz.b.d
                @Override // java.lang.Runnable
                public final void run() {
                    b.AnonymousClass5.a(aVar, j2, fVar, j);
                }
            });
            n.a().a(this.f14379c, j, j2);
        }

        @Override // com.netease.nim.highavailable.FCSDownloadCallback
        public void onDownloadResult(final HAvailableFCSErrorCode hAvailableFCSErrorCode, final int i, String str) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD onDownloadResult resultCode = " + hAvailableFCSErrorCode.getValue() + ",httpCode = " + i + ",filePath = " + str);
            b.this.g.remove(this.f14377a);
            b bVar = b.this;
            final com.netease.nimlib.net.a.a.f fVar = this.f14378b;
            final a aVar = this.f14377a;
            final String str2 = this.f14379c;
            bVar.a(new Runnable() { // from class: com.netease.nimlib.biz.b.e
                @Override // java.lang.Runnable
                public final void run() {
                    b.AnonymousClass5.a(hAvailableFCSErrorCode, fVar, aVar, str2, i);
                }
            });
        }

        @Override // com.netease.nim.highavailable.FCSDownloadCallback
        public void onDownloadSpeed(long j) {
            com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "FCS_DOWNLOAD onDownloadSpeed speed = " + j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(a aVar, long j, com.netease.nimlib.net.a.a.f fVar, long j2) {
            if (aVar.e() != 0) {
                if (fVar != null) {
                    fVar.onProgress(aVar, j2);
                    return;
                }
                return;
            }
            aVar.b(j);
            if (fVar == null || j <= 0) {
                return;
            }
            fVar.onGetLength(aVar, j);
            fVar.onStart(aVar);
            fVar.onProgress(aVar, j2);
        }
    }

    public void a(final com.netease.nimlib.c.a<Boolean> aVar) {
        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "start init");
        if (!com.netease.nimlib.e.r()) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "enableFcs not open");
            if (aVar != null) {
                aVar.onCallback(Boolean.FALSE);
                return;
            }
            return;
        }
        this.e = com.netease.nimlib.h.b.a().g();
        if (com.netease.nimlib.h.b.a().e() && this.e != null) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "already init");
            if (aVar != null) {
                aVar.onCallback(Boolean.TRUE);
                return;
            }
            return;
        }
        this.d.post(new Runnable() { // from class: com.netease.nimlib.biz.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.b((com.netease.nimlib.c.a<Boolean>) aVar);
            }
        });
    }

    public com.netease.nimlib.net.a.a.e a(String str, String str2, int i, int i2, com.netease.nimlib.net.a.a.f fVar) {
        a aVar = new a(str, str2, fVar);
        HAvailableFCSDownloadType hAvailableFCSDownloadType = HAvailableFCSDownloadType.kThumbnail;
        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD downloadThumbnail");
        if (!e()) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD downloadThumbnail highavailable is not init ");
            a(new ys4(this, str, str2, hAvailableFCSDownloadType, i, i2, aVar));
        } else {
            a(str, str2, hAvailableFCSDownloadType, i, i2, aVar);
        }
        this.g.add(aVar);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, String str2, HAvailableFCSDownloadType hAvailableFCSDownloadType, int i, int i2, a aVar, Boolean bool) {
        a(str, str2, hAvailableFCSDownloadType, i, i2, aVar);
    }

    public com.netease.nimlib.net.a.a.e b(String str, String str2, int i, int i2, com.netease.nimlib.net.a.a.f fVar) {
        a aVar = new a(str, str2, fVar);
        HAvailableFCSDownloadType hAvailableFCSDownloadType = HAvailableFCSDownloadType.kVideoCover;
        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD downloadVideoCover");
        if (!e()) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD downloadVideoCover highavailable is not init ");
            a(new ws4(this, str, str2, hAvailableFCSDownloadType, i, i2, aVar));
        } else {
            a(str, str2, hAvailableFCSDownloadType, i, i2, aVar);
        }
        this.g.add(aVar);
        return aVar;
    }

    public com.netease.nimlib.net.a.a.e a(String str, String str2, com.netease.nimlib.net.a.a.f fVar) {
        a aVar = new a(str, str2, fVar);
        HAvailableFCSDownloadType hAvailableFCSDownloadType = HAvailableFCSDownloadType.kSource;
        com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD downloadSource");
        if (!e()) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD downloadSource highavailable is not init ");
            a(new fs4(this, str, str2, hAvailableFCSDownloadType, aVar));
        } else {
            a(str, str2, hAvailableFCSDownloadType, 0, 0, aVar);
        }
        this.g.add(aVar);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, HAvailableFCSDownloadType hAvailableFCSDownloadType, a aVar, Boolean bool) {
        a(str, str2, hAvailableFCSDownloadType, 0, 0, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, HAvailableFCSDownloadType hAvailableFCSDownloadType, int i, int i2, a aVar, Boolean bool) {
        a(str, str2, hAvailableFCSDownloadType, i, i2, aVar);
    }

    public void a(com.netease.nimlib.net.a.a.e eVar) {
        if (!e()) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD cancelDownload highavailable is not init ");
            if (eVar instanceof a) {
                com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD cancelDownload stopDownload downloadTaskId = " + ((a) eVar).a());
                eVar.f();
                this.g.remove(eVar);
                return;
            }
            return;
        }
        if (eVar instanceof a) {
            long jA = ((a) eVar).a();
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD cancelDownload stopDownload downloadTaskId = " + jA);
            this.e.stopDownload(jA);
            eVar.f();
            this.g.remove(eVar);
        }
    }

    @NonNull
    private void a(String str, String str2, HAvailableFCSDownloadType hAvailableFCSDownloadType, int i, int i2, a aVar) {
        if (aVar.g()) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_DOWNLOAD download canceled");
            return;
        }
        com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "FCS_DOWNLOAD download url = " + com.netease.nimlib.log.b.a.a(str, com.netease.nimlib.c.f().logDesensitizationConfig) + ",filePath = " + str2 + ",type = " + hAvailableFCSDownloadType + ",thumbnailSizeWidth = " + i + ",thumbnailSizeHeigth = " + i2);
        com.netease.nimlib.net.a.a.f fVarH = aVar.h();
        n.a().a(str, m.kResourceDownlaodWayFCS.a());
        long jDownload = this.e.download(str, str2, 30, hAvailableFCSDownloadType, i, i2, new AnonymousClass5(aVar, fVarH, str));
        StringBuilder sb = new StringBuilder();
        sb.append("FCS_DOWNLOAD downloadTaskId =  ");
        sb.append(jDownload);
        com.netease.nimlib.log.c.b.a.c("HighAvailableManager", sb.toString());
        aVar.a(jDownload);
    }

    public com.netease.nimlib.net.a.b.f.b a(String str, String str2, String str3, String str4, Object obj, boolean z, com.netease.nimlib.net.a.b.c<Object> cVar) {
        c cVar2 = new c(obj, cVar);
        if (!e()) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_UPLOAD upload  highavailable is not init ");
            a(new os4(this, cVar2, str, str2, str3, str4, obj, z, cVar));
        } else {
            a(str, str2, str3, str4, obj, z, cVar, cVar2);
        }
        return cVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c cVar, String str, String str2, String str3, String str4, Object obj, boolean z, com.netease.nimlib.net.a.b.c cVar2, Boolean bool) {
        if (cVar.c()) {
            return;
        }
        a(str, str2, str3, str4, obj, z, (com.netease.nimlib.net.a.b.c<Object>) cVar2, cVar);
    }

    private com.netease.nimlib.net.a.b.f.b a(String str, String str2, String str3, final String str4, final Object obj, boolean z, final com.netease.nimlib.net.a.b.c<Object> cVar, c cVar2) {
        com.netease.nimlib.log.c.b.a.c("HighAvailableManager", "FCS_UPLOAD upload filePath = " + str + ",sceneKey = " + str3 + ",forceUpload = " + z + ",mimeType = " + str2);
        long jUpload = this.e.upload(str, str2, str3, 30, str4, z, new FCSUploadCallback() { // from class: com.netease.nimlib.biz.b.b.6
            @Override // com.netease.nim.highavailable.FCSUploadCallback
            public void onUploadProgress(long j, long j2) {
                o.a().a(str4, j);
                com.netease.nimlib.net.a.b.c cVar3 = cVar;
                if (cVar3 == null || j2 <= 0) {
                    return;
                }
                cVar3.a(obj, j, j2);
            }

            @Override // com.netease.nim.highavailable.FCSUploadCallback
            public void onUploadResult(HAvailableFCSErrorCode hAvailableFCSErrorCode, int i, String str5) {
                com.netease.nimlib.net.a.b.c cVar3;
                com.netease.nimlib.log.c.b.a.d("HighAvailableManager", String.format("%s onUploadResult resultCode = %s,httpCode = %s,url = %s", "FCS_UPLOAD", Integer.valueOf(hAvailableFCSErrorCode.getValue()), Integer.valueOf(i), com.netease.nimlib.log.b.a.a(str5, com.netease.nimlib.c.f().logDesensitizationConfig)));
                o.a().a(str4, com.netease.nimlib.n.b.h.a(hAvailableFCSErrorCode).a(), str5);
                if (hAvailableFCSErrorCode == HAvailableFCSErrorCode.kOK) {
                    com.netease.nimlib.net.a.b.c cVar4 = cVar;
                    if (cVar4 != null) {
                        cVar4.a(obj, str5);
                        return;
                    }
                    return;
                }
                if ((hAvailableFCSErrorCode == HAvailableFCSErrorCode.kError || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kErrorMoveFile || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kInvalidTag) && (cVar3 = cVar) != null) {
                    cVar3.a(obj, i, hAvailableFCSErrorCode, "");
                }
            }

            @Override // com.netease.nim.highavailable.FCSUploadCallback
            public void onUploadResume(long j, long j2, HAvailableFCSUploadPluginTag hAvailableFCSUploadPluginTag) {
                com.netease.nimlib.log.c.b.a.d("HighAvailableManager", String.format("%s onUploadResume transferred = %s, fileSize = %s, uploadPluginTag = %s", "HighAvailableManager", Long.valueOf(j), Long.valueOf(j2), hAvailableFCSUploadPluginTag));
                o.a().a(str4, com.netease.nimlib.n.b.n.a(hAvailableFCSUploadPluginTag).a(), j2, j);
            }

            @Override // com.netease.nim.highavailable.FCSUploadCallback
            public void onUploadSpeed(long j) {
            }
        });
        StringBuilder sb = new StringBuilder();
        sb.append("FCS_UPLOAD uploadTaskId =  ");
        sb.append(jUpload);
        com.netease.nimlib.log.c.b.a.c("HighAvailableManager", sb.toString());
        cVar2.a(jUpload);
        return cVar2;
    }

    public void a(com.netease.nimlib.net.a.b.f.b bVar) {
        if (!e()) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_UPLOAD cancelUpload  highavailable is not init ");
        } else if (bVar instanceof c) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "FCS_UPLOAD cancelUpload stopUpload");
            this.e.stopUpload(((c) bVar).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Runnable runnable) {
        this.f14349c.post(new Runnable() { // from class: com.netease.nimlib.biz.b.b.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    com.netease.nimlib.log.c.b.a.d("HighAvailableManager", "runOnUIThread exception: " + th.getMessage());
                }
            }
        });
    }
}
