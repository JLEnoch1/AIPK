package com.netease.nimlib.v2.e;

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
import com.netease.nimlib.biz.d.d.i;
import com.netease.nimlib.biz.e.d.h;
import com.netease.nimlib.biz.e.d.j;
import com.netease.nimlib.l;
import com.netease.nimlib.n.b.m;
import com.netease.nimlib.n.n;
import com.netease.nimlib.n.o;
import com.netease.nimlib.plugin.interact.IV2ChatRoomInteract;
import com.netease.nimlib.sdk.FcsDownloadAuthStrategy;
import com.netease.nimlib.v2.e.b;
import defpackage.bs4;
import defpackage.rs4;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static final Map<String, b> i = new ConcurrentHashMap();
    private c d;
    private int f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f17152a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f17153b = com.netease.nimlib.c.b.a.c().a("v2_fcs_handler");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HighAvailableFCSService f17154c = null;
    private Semaphore e = new Semaphore(1);
    private final Map<Integer, List<a>> g = new ConcurrentHashMap();
    private Map<Integer, Pair<String, String>> h = new LinkedHashMap();

    /* JADX INFO: renamed from: com.netease.nimlib.v2.e.b$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17190a;

        static {
            int[] iArr = new int[HAvailableFCSChannelFunID.values().length];
            f17190a = iArr;
            try {
                iArr[HAvailableFCSChannelFunID.kInvalidFunID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17190a[HAvailableFCSChannelFunID.kFILE_QUICK_TRANSFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17190a[HAvailableFCSChannelFunID.kGET_SAFE_URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17190a[HAvailableFCSChannelFunID.kGET_SERVER_TIME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17190a[HAvailableFCSChannelFunID.kFCS_POLICY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17190a[HAvailableFCSChannelFunID.kFCS_AUTHORIZATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17190a[HAvailableFCSChannelFunID.kFCS_BACK_SOURCE_TOKEN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private b() {
        this.d = null;
        this.d = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "start unInitPri");
        this.d.b();
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "unInitPri success");
    }

    public void b() {
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "start unInit");
        this.f17153b.post(new Runnable() { // from class: com.netease.nimlib.v2.e.b.2
            @Override // java.lang.Runnable
            public void run() {
                b.this.d();
            }
        });
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "unInit success");
    }

    public boolean c() {
        boolean z = this.d.a() && this.f17154c != null;
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_INIT isInit  " + z);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final com.netease.nimlib.c.a<Boolean> aVar) {
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "start initPri");
        try {
            this.e.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.f17154c = this.d.c();
        if (this.d.a() && this.f17154c != null) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "initPri already init");
            this.e.release();
            this.f17152a.post(new Runnable() { // from class: com.netease.nimlib.v2.e.b.3
                @Override // java.lang.Runnable
                public void run() {
                    com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "already init, post callback");
                    com.netease.nimlib.c.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.onCallback(Boolean.TRUE);
                    }
                }
            });
        } else {
            if (!HighAvailableObject.isLoadLibSuccess()) {
                com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "init load lib failed,retry");
                HighAvailableObject.loadLibrary();
            }
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "start initFCSService");
            this.d.a(new HighAvailableFCSCallback() { // from class: com.netease.nimlib.v2.e.b.4
                @Override // com.netease.nim.highavailable.HighAvailableFCSCallback
                public void fcsChannelRequest(final HAvailableFCSChannelFunID hAvailableFCSChannelFunID, final int i2, final long j, byte[] bArr, final FCSChannelResponseCallback fCSChannelResponseCallback) {
                    final int value = hAvailableFCSChannelFunID.getValue();
                    com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "fcsChannelRequest: fun_id = " + value + ", code = " + i2 + ", sn = " + j);
                    switch (AnonymousClass8.f17190a[hAvailableFCSChannelFunID.ordinal()]) {
                        case 2:
                            if (bArr != null) {
                                b.this.a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.b(bArr)) { // from class: com.netease.nimlib.v2.e.b.4.2
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "[SID 6,CID 18] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
                                            fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), aVar2.r(), j, null);
                                            return;
                                        }
                                        byte[] bArrC = ((j) aVar2).c();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[SID 6,CID 18] response: fun_id = ");
                                        sb.append(value);
                                        sb.append(", code = ");
                                        sb.append(aVar2.r());
                                        sb.append(", sn = ");
                                        sb.append(j);
                                        sb.append(", body.length = ");
                                        sb.append(bArrC == null ? null : Integer.valueOf(bArrC.length));
                                        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrC);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "[SID 6,CID 18] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                        case 3:
                            if (bArr != null) {
                                b.this.a(new com.netease.nimlib.biz.g.c(new i(bArr)) { // from class: com.netease.nimlib.v2.e.b.4.3
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "[SID 6,CID 22] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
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
                                        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrB);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "[SID 6,CID 22] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                        case 4:
                            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "[SID 6 , CID 23] request kGET_SERVER_TIME");
                            b.this.a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.j()) { // from class: com.netease.nimlib.v2.e.b.4.4
                                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                public void a(com.netease.nimlib.biz.e.a aVar2) {
                                    if (!aVar2.n()) {
                                        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", String.format("[SID 6 , CID 23] kGET_SERVER_TIME onFailed code = %s ", Integer.valueOf(i2)));
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), i2, j, null);
                                        return;
                                    }
                                    long jA = ((com.netease.nimlib.biz.e.d.i) aVar2).a();
                                    com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", String.format("[SID 6 , CID 23] kGET_SERVER_TIME onSuccess %s", Long.valueOf(jA)));
                                    com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
                                    bVar.a(jA);
                                    byte[] bArrArray = bVar.b().array();
                                    fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, Arrays.copyOf(bArrArray, bArrArray.length));
                                }
                            });
                            break;
                        case 5:
                            if (bArr != null) {
                                b.this.a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.f(bArr)) { // from class: com.netease.nimlib.v2.e.b.4.5
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "[SID 6,CID 28] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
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
                                        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrA);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "[SID 6,CID 28] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                        case 6:
                            if (bArr != null) {
                                b.this.a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.e(bArr)) { // from class: com.netease.nimlib.v2.e.b.4.6
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "[SID 6,CID 29] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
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
                                        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrA);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "[SID 6,CID 29] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                        case 7:
                            if (bArr != null) {
                                b.this.a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.d(bArr)) { // from class: com.netease.nimlib.v2.e.b.4.7
                                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                                        if (!aVar2.n()) {
                                            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "[SID 6,CID 30] response: fun_id = " + value + ", code = " + aVar2.r() + ", sn = " + j + ", body = null");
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
                                        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", sb.toString());
                                        fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 200, j, bArrA);
                                    }
                                });
                            } else {
                                com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "[SID 6,CID 30] request body == null,error code = 414");
                                fCSChannelResponseCallback.fcsChannelResponse(hAvailableFCSChannelFunID.getValue(), 414, j, null);
                            }
                            break;
                    }
                }

                @Override // com.netease.nim.highavailable.HighAvailableFCSCallback
                public void getCustomAuthToken(String str, FCSCustomAuthTokenCallback fCSCustomAuthTokenCallback) {
                    com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "getCustomAuthToken: url = " + str);
                    FcsDownloadAuthStrategy fcsDownloadAuthStrategyS = com.netease.nimlib.e.s();
                    if (fcsDownloadAuthStrategyS == null) {
                        fCSCustomAuthTokenCallback.onToken(null);
                    } else {
                        fCSCustomAuthTokenCallback.onToken(fcsDownloadAuthStrategyS.getCustomAuthToken(str));
                    }
                }

                @Override // com.netease.nim.highavailable.HighAvailableFCSCallback
                public void onInitCallback(final boolean z) {
                    com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "onInitCallback: result = " + z);
                    b bVar = b.this;
                    bVar.f17154c = bVar.d.c();
                    b.this.a();
                    b.this.e.release();
                    b.this.f17152a.post(new Runnable() { // from class: com.netease.nimlib.v2.e.b.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "onInitCallback post callback");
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

    /* JADX INFO: renamed from: com.netease.nimlib.v2.e.b$5, reason: invalid class name */
    class AnonymousClass5 implements FCSDownloadCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f17182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.netease.nimlib.v2.c.f f17183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f17184c;

        AnonymousClass5(a aVar, com.netease.nimlib.v2.c.f fVar, String str) {
            this.f17182a = aVar;
            this.f17183b = fVar;
            this.f17184c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(HAvailableFCSErrorCode hAvailableFCSErrorCode, com.netease.nimlib.v2.c.f fVar, a aVar, String str, int i) {
            if (hAvailableFCSErrorCode == HAvailableFCSErrorCode.kOK) {
                if (fVar != null) {
                    fVar.b(aVar);
                }
                n.a().b(str, com.netease.nimlib.n.b.h.kSucceed.a());
            } else if (hAvailableFCSErrorCode == HAvailableFCSErrorCode.kError || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kErrorMoveFile) {
                if (fVar != null) {
                    fVar.a(aVar, "" + i);
                }
                n.a().b(str, com.netease.nimlib.n.b.h.kFailed.a());
            }
        }

        @Override // com.netease.nim.highavailable.FCSDownloadCallback
        public void onDownloadProgress(final long j, final long j2) {
            com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_DOWNLOAD onDownloadProgress downloadSize = " + j + ",fileSize = " + j2);
            b bVar = b.this;
            final a aVar = this.f17182a;
            final com.netease.nimlib.v2.c.f fVar = this.f17183b;
            bVar.a(new Runnable() { // from class: com.netease.nimlib.v2.e.e
                @Override // java.lang.Runnable
                public final void run() {
                    b.AnonymousClass5.a(aVar, j2, fVar, j);
                }
            });
            n.a().a(this.f17184c, j, j2);
        }

        @Override // com.netease.nim.highavailable.FCSDownloadCallback
        public void onDownloadResult(final HAvailableFCSErrorCode hAvailableFCSErrorCode, final int i, String str) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_DOWNLOAD onDownloadResult resultCode = " + hAvailableFCSErrorCode.getValue() + ",httpCode = " + i + ",filePath = " + str);
            List list = (List) b.this.g.get(Integer.valueOf(this.f17182a.h()));
            if (list != null) {
                list.remove(this.f17182a);
            }
            b bVar = b.this;
            final com.netease.nimlib.v2.c.f fVar = this.f17183b;
            final a aVar = this.f17182a;
            final String str2 = this.f17184c;
            bVar.a(new Runnable() { // from class: com.netease.nimlib.v2.e.f
                @Override // java.lang.Runnable
                public final void run() {
                    b.AnonymousClass5.a(hAvailableFCSErrorCode, fVar, aVar, str2, i);
                }
            });
        }

        @Override // com.netease.nim.highavailable.FCSDownloadCallback
        public void onDownloadSpeed(long j) {
            com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_DOWNLOAD onDownloadSpeed speed = " + j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(a aVar, long j, com.netease.nimlib.v2.c.f fVar, long j2) {
            if (aVar.d() != 0) {
                if (fVar != null) {
                    fVar.a(aVar, j2);
                    return;
                }
                return;
            }
            aVar.a(j);
            if (fVar == null || j <= 0) {
                return;
            }
            fVar.b(aVar, j);
            fVar.a(aVar);
            fVar.a(aVar, j2);
        }
    }

    public static synchronized b a(String str) {
        b bVar;
        Map<String, b> map = i;
        bVar = map.get(str);
        if (bVar == null) {
            bVar = new b();
            map.put(str, bVar);
        }
        return bVar;
    }

    public void a(int i2, String str, String str2) {
        this.f = i2;
        this.h.put(Integer.valueOf(i2), new Pair<>(str, str2));
        HighAvailableFCSService highAvailableFCSService = this.f17154c;
        if (highAvailableFCSService != null) {
            highAvailableFCSService.setAppInfo(str, str2);
        }
    }

    public void a(int i2) {
        HighAvailableFCSService highAvailableFCSService;
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "removeRoomClientId roomClientId = " + i2);
        this.h.remove(Integer.valueOf(i2));
        this.f = 0;
        if (this.h.size() > 0) {
            Iterator<Integer> it = this.h.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Integer next = it.next();
                if (next != null && next.intValue() > 0) {
                    this.f = next.intValue();
                    break;
                }
            }
        }
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "removeRoomClientId currentRoomClientId = " + this.f);
        if (this.h.isEmpty()) {
            b();
            return;
        }
        Pair<String, String> pair = this.h.get(Integer.valueOf(this.f));
        if (pair == null || (highAvailableFCSService = this.f17154c) == null) {
            return;
        }
        highAvailableFCSService.setAppInfo((String) pair.first, (String) pair.second);
    }

    public void b(int i2) {
        List<a> list = this.g.get(Integer.valueOf(i2));
        if (list == null) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_DOWNLOAD cancelAllDownload downloadInfoList is null");
            return;
        }
        if (list.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_DOWNLOAD cancelAllDownload downloadInfoList is empty");
            return;
        }
        if (!c()) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_DOWNLOAD cancelAllDownload highavailable is not init ");
            for (a aVar : list) {
                if (aVar != null) {
                    com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_DOWNLOAD cancelAllDownload stopDownload downloadTaskId = " + aVar.i());
                    aVar.e();
                }
            }
        } else {
            for (a aVar2 : list) {
                if (aVar2 != null) {
                    long jI = aVar2.i();
                    com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_DOWNLOAD cancelAllDownload stopDownload downloadTaskId = " + jI);
                    this.f17154c.stopDownload(jI);
                    aVar2.e();
                }
            }
        }
        list.clear();
    }

    public void a() {
        if (c() && this.f17154c != null) {
            Pair<String, String> pair = this.h.get(Integer.valueOf(this.f));
            if (pair != null) {
                this.f17154c.setAppInfo((String) pair.first, (String) pair.second);
            }
            FcsDownloadAuthStrategy fcsDownloadAuthStrategyS = com.netease.nimlib.e.s();
            if (fcsDownloadAuthStrategyS != null) {
                HAvailableDownloadAuthType downloadAuthType = fcsDownloadAuthStrategyS.getDownloadAuthType();
                if (downloadAuthType != null) {
                    com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_INIT refreshConfig download auth type = " + downloadAuthType.getValue());
                } else {
                    com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_INIT refreshConfig download auth type = null");
                }
                this.f17154c.setAuthType(downloadAuthType);
                Pair<String, String> authRefer = fcsDownloadAuthStrategyS.getAuthRefer();
                if (authRefer != null) {
                    com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_INIT refreshConfig refer = " + ((String) authRefer.first) + " ,ua = " + ((String) authRefer.second));
                    this.f17154c.setUA((String) authRefer.first, (String) authRefer.second);
                    return;
                }
                com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_INIT refreshConfig refer = null ,ua = null ");
            }
        }
    }

    public void a(final com.netease.nimlib.c.a<Boolean> aVar) {
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "start init");
        if (!com.netease.nimlib.e.r()) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "enableFcs not open");
            if (aVar != null) {
                aVar.onCallback(Boolean.FALSE);
                return;
            }
            return;
        }
        this.f17154c = this.d.c();
        if (this.d.a() && this.f17154c != null) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "already init");
            if (aVar != null) {
                aVar.onCallback(Boolean.TRUE);
                return;
            }
            return;
        }
        this.f17153b.post(new Runnable() { // from class: com.netease.nimlib.v2.e.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.b((com.netease.nimlib.c.a<Boolean>) aVar);
            }
        });
    }

    public void a(a aVar) {
        HAvailableFCSDownloadType hAvailableFCSDownloadType = HAvailableFCSDownloadType.kSource;
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_DOWNLOAD downloadSource");
        if (!c()) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_DOWNLOAD downloadSource highavailable is not init ");
            a(new rs4(this, aVar, hAvailableFCSDownloadType));
        } else {
            a(aVar.a(), aVar.b(), hAvailableFCSDownloadType, 0, 0, aVar);
        }
        List<a> copyOnWriteArrayList = this.g.get(Integer.valueOf(aVar.h()));
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.g.put(Integer.valueOf(aVar.h()), copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(a aVar, HAvailableFCSDownloadType hAvailableFCSDownloadType, Boolean bool) {
        a(aVar.a(), aVar.b(), hAvailableFCSDownloadType, 0, 0, aVar);
    }

    @NonNull
    private void a(String str, String str2, HAvailableFCSDownloadType hAvailableFCSDownloadType, int i2, int i3, a aVar) {
        IV2ChatRoomInteract iV2ChatRoomInteract;
        if (aVar.f()) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_DOWNLOAD download is canceled");
            return;
        }
        com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_DOWNLOAD download url = " + com.netease.nimlib.log.b.a.a(str, com.netease.nimlib.c.f().logDesensitizationConfig) + ",filePath = " + str2 + ",type = " + hAvailableFCSDownloadType + ",thumbnailSizeWidth = " + i2 + ",thumbnailSizeHeigth = " + i3);
        com.netease.nimlib.v2.c.f fVarG = aVar.g();
        int iH = aVar.h();
        String strB = com.netease.nimlib.e.b();
        if (iH != 0 && (iV2ChatRoomInteract = (IV2ChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IV2ChatRoomInteract.class)) != null) {
            strB = iV2ChatRoomInteract.getAccountByRoomClientId(iH);
        }
        n.a().a(strB, str, m.kResourceDownlaodWayFCS.a());
        long jDownload = this.f17154c.download(str, str2, 30, hAvailableFCSDownloadType, i2, i3, new AnonymousClass5(aVar, fVarG, str));
        com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_DOWNLOAD downloadTaskId =  " + jDownload);
        aVar.b(jDownload);
    }

    public com.netease.nimlib.v2.q.c.b a(String str, String str2, String str3, String str4, Object obj, boolean z, com.netease.nimlib.net.a.b.c<Object> cVar) {
        d dVar = new d(this, obj, cVar);
        if (!c()) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_UPLOAD upload  highavailable is not init ");
            a(new bs4(this, dVar, str, str2, str3, str4, obj, z, cVar));
        } else {
            a(str, str2, str3, str4, obj, z, cVar, dVar);
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar, String str, String str2, String str3, String str4, Object obj, boolean z, com.netease.nimlib.net.a.b.c cVar, Boolean bool) {
        if (dVar.c()) {
            return;
        }
        if (Boolean.TRUE.equals(bool)) {
            a(str, str2, str3, str4, obj, z, cVar, dVar);
        } else if (cVar != null) {
            cVar.a(obj, -1, HAvailableFCSErrorCode.kError, "FCS init failed");
        }
    }

    private com.netease.nimlib.v2.q.c.b a(String str, String str2, String str3, final String str4, final Object obj, boolean z, final com.netease.nimlib.net.a.b.c<Object> cVar, d dVar) {
        com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_UPLOAD upload filePath = " + str + ",sceneKey = " + str3 + ",forceUpload = " + z + ",mimeType = " + str2);
        long jUpload = this.f17154c.upload(str, str2, str3, 30, str4, z, new FCSUploadCallback() { // from class: com.netease.nimlib.v2.e.b.6
            @Override // com.netease.nim.highavailable.FCSUploadCallback
            public void onUploadProgress(long j, long j2) {
                com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_UPLOAD onUploadProgress uploadSize = " + j + ",fileSize = " + j2);
                o.a().a(str4, j);
                com.netease.nimlib.net.a.b.c cVar2 = cVar;
                if (cVar2 == null || j2 <= 0) {
                    return;
                }
                cVar2.a(obj, j, j2);
            }

            @Override // com.netease.nim.highavailable.FCSUploadCallback
            public void onUploadResult(HAvailableFCSErrorCode hAvailableFCSErrorCode, int i2, String str5) {
                com.netease.nimlib.net.a.b.c cVar2;
                com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", String.format("%s onUploadResult resultCode = %s,httpCode = %s,url = %s", "V2_FCS_UPLOAD", Integer.valueOf(hAvailableFCSErrorCode.getValue()), Integer.valueOf(i2), com.netease.nimlib.log.b.a.a(str5, com.netease.nimlib.c.f().logDesensitizationConfig)));
                o.a().a(str4, com.netease.nimlib.n.b.h.a(hAvailableFCSErrorCode).a(), str5);
                if (hAvailableFCSErrorCode == HAvailableFCSErrorCode.kOK) {
                    com.netease.nimlib.net.a.b.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.a(obj, str5);
                        return;
                    }
                    return;
                }
                if ((hAvailableFCSErrorCode == HAvailableFCSErrorCode.kError || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kErrorMoveFile || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kInvalidTag) && (cVar2 = cVar) != null) {
                    cVar2.a(obj, i2, hAvailableFCSErrorCode, "");
                }
            }

            @Override // com.netease.nim.highavailable.FCSUploadCallback
            public void onUploadResume(long j, long j2, HAvailableFCSUploadPluginTag hAvailableFCSUploadPluginTag) {
                com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", String.format("%s onUploadResume transferred = %s, fileSize = %s, uploadPluginTag = %s", "V2HighAvailableManager", Long.valueOf(j), Long.valueOf(j2), hAvailableFCSUploadPluginTag));
                o.a().a(str4, com.netease.nimlib.n.b.n.a(hAvailableFCSUploadPluginTag).a(), j2, j);
            }

            @Override // com.netease.nim.highavailable.FCSUploadCallback
            public void onUploadSpeed(long j) {
                com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", "V2_FCS_UPLOAD onUploadSpeed speed = " + j);
            }
        });
        StringBuilder sb = new StringBuilder();
        sb.append("V2_FCS_UPLOAD uploadTaskId =  ");
        sb.append(jUpload);
        com.netease.nimlib.log.c.b.a.c("V2HighAvailableManager", sb.toString());
        dVar.a(jUpload);
        return dVar;
    }

    public void a(com.netease.nimlib.v2.q.c.b bVar) {
        if (!c()) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_UPLOAD cancelUpload  highavailable is not init do nothing ");
        } else if (bVar instanceof d) {
            com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "V2_FCS_UPLOAD cancelUpload stopUpload");
            this.f17154c.stopUpload(((d) bVar).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Runnable runnable) {
        this.f17152a.post(new Runnable() { // from class: com.netease.nimlib.v2.e.b.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "runOnUIThread exception: " + th.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.netease.nimlib.biz.g.d dVar) {
        com.netease.nimlib.log.c.b.a.d("V2HighAvailableManager", "addSendTask: roomClientId = " + this.f + ", status = " + l.c());
        if (this.f == 0) {
            com.netease.nimlib.biz.i.a().a(dVar);
            return;
        }
        IV2ChatRoomInteract iV2ChatRoomInteract = (IV2ChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IV2ChatRoomInteract.class);
        if (iV2ChatRoomInteract != null) {
            iV2ChatRoomInteract.addSendTask(this.f, dVar);
        } else {
            com.netease.nimlib.biz.i.a().a(dVar);
        }
    }
}
