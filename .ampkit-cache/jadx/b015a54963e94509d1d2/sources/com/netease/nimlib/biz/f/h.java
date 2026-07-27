package com.netease.nimlib.biz.f;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.net.a.b.a;
import com.netease.nimlib.o.w;
import com.netease.nimlib.plugin.interact.IChatRoomInteract;
import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.nos.NosService;
import com.netease.nimlib.sdk.nos.constant.NosTransferStatus;
import com.netease.nimlib.sdk.nos.model.NosThumbParam;
import com.netease.nimlib.sdk.nos.model.NosTransferInfo;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.i.k implements NosService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LruCache<String, String> f14784a = new LruCache<>(100);

    /* JADX INFO: renamed from: com.netease.nimlib.biz.f.h$9, reason: invalid class name */
    static /* synthetic */ class AnonymousClass9 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14803a;

        static {
            int[] iArr = new int[NosThumbParam.ThumbType.values().length];
            f14803a = iArr;
            try {
                iArr[NosThumbParam.ThumbType.Internal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14803a[NosThumbParam.ThumbType.External.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14803a[NosThumbParam.ThumbType.Crop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.netease.nimlib.net.a.a.e eVar) {
        String queryParameter;
        String strB = eVar.b();
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        try {
            queryParameter = Uri.parse(strB).getQueryParameter("token");
        } catch (Throwable th) {
            th.printStackTrace();
            queryParameter = null;
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.d.d.a(queryParameter));
    }

    @Override // com.netease.nimlib.sdk.nos.NosService
    public String convertDownloadUrlToCDNUrl(String str) {
        return com.netease.nimlib.net.a.c.d.a(str);
    }

    @Override // com.netease.nimlib.sdk.nos.NosService
    public AbortableFuture<Void> download(String str, NosThumbParam nosThumbParam, String str2) {
        NosTransferInfo nosTransferInfo = new NosTransferInfo();
        nosTransferInfo.setUrl(str);
        nosTransferInfo.setPath(str2);
        nosTransferInfo.setTransferType(NosTransferInfo.TransferType.DOWNLOAD);
        com.netease.nimlib.net.a.a.e eVarA = a(nosTransferInfo, nosThumbParam, b());
        if (eVarA == null) {
            return null;
        }
        return new com.netease.nimlib.i.i<com.netease.nimlib.net.a.a.e>(eVarA) { // from class: com.netease.nimlib.biz.f.h.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                if (com.netease.nimlib.biz.b.b.a().b()) {
                    com.netease.nimlib.biz.b.b.a().a((com.netease.nimlib.net.a.a.e) this.f15179c);
                    return false;
                }
                com.netease.nimlib.net.a.a.g.a().b((com.netease.nimlib.net.a.a.e) this.f15179c);
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.nos.NosService
    public AbortableFuture<Void> downloadFileSecure(final String str, String str2) {
        com.netease.nimlib.net.a.a.e eVarA;
        final com.netease.nimlib.i.l lVarB = b();
        if (TextUtils.isEmpty(str)) {
            a(lVarB, 414);
            return null;
        }
        final NosTransferInfo nosTransferInfo = new NosTransferInfo();
        nosTransferInfo.setUrl(str);
        nosTransferInfo.setPath(str2);
        nosTransferInfo.setTransferType(NosTransferInfo.TransferType.DOWNLOAD);
        com.netease.nimlib.net.a.a.f fVar = new com.netease.nimlib.net.a.a.f() { // from class: com.netease.nimlib.biz.f.h.3
            private long d;

            @Override // com.netease.nimlib.net.a.a.f
            public void onCancel(com.netease.nimlib.net.a.a.e eVar) {
                nosTransferInfo.setStatus(NosTransferStatus.fail);
                com.netease.nimlib.i.c.a(nosTransferInfo);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onExpire(com.netease.nimlib.net.a.a.e eVar, String str3) {
                nosTransferInfo.setStatus(NosTransferStatus.fail);
                com.netease.nimlib.i.c.a(nosTransferInfo);
                h.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onFail(com.netease.nimlib.net.a.a.e eVar, String str3) {
                nosTransferInfo.setStatus(NosTransferStatus.fail);
                com.netease.nimlib.i.c.a(nosTransferInfo);
                h.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onGetLength(com.netease.nimlib.net.a.a.e eVar, long j) {
                this.d = j;
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onOK(com.netease.nimlib.net.a.a.e eVar) {
                nosTransferInfo.setStatus(NosTransferStatus.transferred);
                com.netease.nimlib.i.c.a(nosTransferInfo);
                h.b(eVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onProgress(com.netease.nimlib.net.a.a.e eVar, long j) {
                com.netease.nimlib.i.c.b(str, j, this.d);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onStart(com.netease.nimlib.net.a.a.e eVar) {
                nosTransferInfo.setStatus(NosTransferStatus.transferring);
                com.netease.nimlib.i.c.a(nosTransferInfo);
            }
        };
        if (com.netease.nimlib.biz.b.b.a().b()) {
            eVarA = com.netease.nimlib.biz.b.b.a().a(str, str2, fVar);
        } else {
            final com.netease.nimlib.net.a.a.e eVar = new com.netease.nimlib.net.a.a.e(str, str2, fVar);
            if (com.netease.nimlib.session.j.d(str)) {
                com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.g(str)) { // from class: com.netease.nimlib.biz.f.h.4
                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                    public void a(com.netease.nimlib.biz.e.a aVar) {
                        super.a(aVar);
                        if (!aVar.n() || !(aVar instanceof com.netease.nimlib.biz.e.d.f)) {
                            h.this.a(lVarB, 4);
                            return;
                        }
                        String strA = ((com.netease.nimlib.biz.e.d.f) aVar).a();
                        String str3 = str;
                        if (!TextUtils.isEmpty(strA)) {
                            if (str.contains("?")) {
                                str3 = str3 + "&token=" + strA;
                            } else {
                                str3 = str3 + "?token=" + strA;
                            }
                        }
                        eVar.a(str3);
                        com.netease.nimlib.net.a.a.g.a().a(eVar);
                    }
                });
            } else {
                com.netease.nimlib.net.a.a.g.a().a(eVar);
            }
            eVarA = eVar;
        }
        return new com.netease.nimlib.i.i<com.netease.nimlib.net.a.a.e>(eVarA) { // from class: com.netease.nimlib.biz.f.h.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                if (com.netease.nimlib.biz.b.b.a().b()) {
                    com.netease.nimlib.biz.b.b.a().a((com.netease.nimlib.net.a.a.e) this.f15179c);
                    return false;
                }
                com.netease.nimlib.net.a.a.g.a().b((com.netease.nimlib.net.a.a.e) this.f15179c);
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.nos.NosService
    public InvocationFuture<String> getOriginUrlFromShortUrl(String str) {
        getOriginUrlFromShortUrl(null, str);
        return null;
    }

    @Override // com.netease.nimlib.sdk.nos.NosService
    public AbortableFuture upload(File file, String str) {
        return uploadEnableForce(file, str, NimNosSceneKeyConstant.NIM_DEFAULT_PROFILE, false);
    }

    @Override // com.netease.nimlib.sdk.nos.NosService
    public AbortableFuture uploadAtScene(File file, String str, String str2) {
        return uploadEnableForce(file, str, str2, false);
    }

    @Override // com.netease.nimlib.sdk.nos.NosService
    public AbortableFuture<String> uploadEnableForce(File file, String str, String str2, boolean z) {
        NosTransferInfo nosTransferInfo = new NosTransferInfo();
        nosTransferInfo.setPath(file.getPath());
        nosTransferInfo.setSize(file.length());
        nosTransferInfo.setTransferType(NosTransferInfo.TransferType.UPLOAD);
        if (TextUtils.isEmpty(str)) {
            nosTransferInfo.setExtension(w.c(file.getName()));
        } else {
            nosTransferInfo.setExtension(str);
        }
        if (!w.g(str)) {
            str = "";
        }
        final a.c cVarA = a(nosTransferInfo, str, b(), str2, z);
        return new com.netease.nimlib.i.i<Runnable>(cVarA) { // from class: com.netease.nimlib.biz.f.h.1
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                com.netease.nimlib.net.a.b.a.a().c(cVarA);
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.nos.NosService
    public InvocationFuture<String> getOriginUrlFromShortUrl(String str, final String str2) {
        com.netease.nimlib.i.l lVarB = b();
        if (TextUtils.isEmpty(str2)) {
            lVarB.b(str2).o();
            return null;
        }
        String str3 = this.f14784a.get(str2);
        if (!TextUtils.isEmpty(str3)) {
            lVarB.b(str3).o();
            return null;
        }
        if (TextUtils.isEmpty(str2) || !com.netease.nimlib.net.a.a.g.e(str2)) {
            lVarB.b(str2).o();
            this.f14784a.put(str2, str2);
            return null;
        }
        com.netease.nimlib.biz.d.d.i iVar = new com.netease.nimlib.biz.d.d.i(str2);
        iVar.a(lVarB);
        IChatRoomInteract iChatRoomInteract = (IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class);
        com.netease.nimlib.biz.g.c cVar = new com.netease.nimlib.biz.g.c(iVar) { // from class: com.netease.nimlib.biz.f.h.6
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                com.netease.nimlib.biz.e.d.h hVar;
                super.a(aVar);
                if (!(aVar instanceof com.netease.nimlib.biz.e.d.h) || (hVar = (com.netease.nimlib.biz.e.d.h) aVar) == null || TextUtils.isEmpty(hVar.a())) {
                    return;
                }
                h.this.f14784a.put(str2, hVar.a());
            }
        };
        if (a(str)) {
            iChatRoomInteract.addSendTask(cVar, str);
        } else {
            com.netease.nimlib.biz.i.a().a(cVar);
        }
        return null;
    }

    private boolean a(String str) {
        IChatRoomInteract iChatRoomInteract;
        if (TextUtils.isEmpty(str) || (iChatRoomInteract = (IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class)) == null) {
            return false;
        }
        return iChatRoomInteract.independent(str);
    }

    private a.c a(final NosTransferInfo nosTransferInfo, String str, final com.netease.nimlib.i.l lVar, String str2, boolean z) {
        nosTransferInfo.setStatus(NosTransferStatus.transferring);
        com.netease.nimlib.i.c.a(nosTransferInfo);
        return com.netease.nimlib.net.a.b.a.a().a(null, nosTransferInfo.getPath(), str, nosTransferInfo.getMd5(), lVar, str2, z, new com.netease.nimlib.net.a.b.c<com.netease.nimlib.i.l>() { // from class: com.netease.nimlib.biz.f.h.7
            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2, long j, long j2) {
                com.netease.nimlib.i.c.b(nosTransferInfo.getPath(), j, j2);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2, String str3) {
                nosTransferInfo.setStatus(NosTransferStatus.transferred);
                com.netease.nimlib.i.c.a(nosTransferInfo);
                lVar.b(str3).o();
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str3) {
                nosTransferInfo.setStatus(NosTransferStatus.fail);
                com.netease.nimlib.i.c.a(nosTransferInfo);
                lVar.a(i).o();
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2) {
                a(lVar2, 400, (HAvailableFCSErrorCode) null, (String) null);
            }
        });
    }

    private com.netease.nimlib.net.a.a.e a(final NosTransferInfo nosTransferInfo, NosThumbParam nosThumbParam, final com.netease.nimlib.i.l lVar) {
        final String url = nosTransferInfo.getUrl();
        String path = nosTransferInfo.getPath();
        if (TextUtils.isEmpty(url) || TextUtils.isEmpty(path)) {
            return null;
        }
        if (new File(path).exists()) {
            lVar.b((Object) null).o();
            return null;
        }
        com.netease.nimlib.net.a.a.f fVar = new com.netease.nimlib.net.a.a.f() { // from class: com.netease.nimlib.biz.f.h.8
            private long e;

            @Override // com.netease.nimlib.net.a.a.f
            public void onCancel(com.netease.nimlib.net.a.a.e eVar) {
                nosTransferInfo.setStatus(NosTransferStatus.fail);
                com.netease.nimlib.i.c.a(nosTransferInfo);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onExpire(com.netease.nimlib.net.a.a.e eVar, String str) {
                nosTransferInfo.setStatus(NosTransferStatus.fail);
                com.netease.nimlib.i.c.a(nosTransferInfo);
                h.this.a(lVar, 4);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onFail(com.netease.nimlib.net.a.a.e eVar, String str) {
                nosTransferInfo.setStatus(NosTransferStatus.fail);
                com.netease.nimlib.i.c.a(nosTransferInfo);
                h.this.a(lVar, TTAdConstant.VIDEO_COVER_URL_CODE);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onGetLength(com.netease.nimlib.net.a.a.e eVar, long j) {
                this.e = j;
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onOK(com.netease.nimlib.net.a.a.e eVar) {
                nosTransferInfo.setStatus(NosTransferStatus.transferred);
                com.netease.nimlib.i.c.a(nosTransferInfo);
                lVar.b((Object) null).o();
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onProgress(com.netease.nimlib.net.a.a.e eVar, long j) {
                com.netease.nimlib.i.c.b(url, j, this.e);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onStart(com.netease.nimlib.net.a.a.e eVar) {
                nosTransferInfo.setStatus(NosTransferStatus.transferring);
                com.netease.nimlib.i.c.a(nosTransferInfo);
            }
        };
        if (com.netease.nimlib.biz.b.b.a().b()) {
            if (nosThumbParam == null) {
                return com.netease.nimlib.biz.b.b.a().a(url, path, fVar);
            }
            return com.netease.nimlib.biz.b.b.a().a(url, path, nosThumbParam.width, nosThumbParam.height, fVar);
        }
        if (nosThumbParam != null) {
            url = com.netease.nimlib.net.a.c.d.a(url, a(nosThumbParam.thumb), nosThumbParam.width, nosThumbParam.height);
        }
        com.netease.nimlib.net.a.a.e eVar = new com.netease.nimlib.net.a.a.e(url, path, fVar);
        com.netease.nimlib.net.a.a.g.a().a(eVar);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.netease.nimlib.i.l lVar, int i) {
        if (lVar != null) {
            lVar.a(i).o();
        }
    }

    private com.netease.nimlib.net.a.c.e a(NosThumbParam.ThumbType thumbType) {
        int i = AnonymousClass9.f14803a[thumbType.ordinal()];
        if (i == 1) {
            return com.netease.nimlib.net.a.c.e.Internal;
        }
        if (i != 2) {
            return com.netease.nimlib.net.a.c.e.Crop;
        }
        return com.netease.nimlib.net.a.c.e.External;
    }
}
