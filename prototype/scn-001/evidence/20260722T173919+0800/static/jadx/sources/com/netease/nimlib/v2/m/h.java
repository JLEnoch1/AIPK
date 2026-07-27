package com.netease.nimlib.v2.m;

import android.text.TextUtils;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.i.l;
import com.netease.nimlib.net.a.b.a;
import com.netease.nimlib.o.m;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMProgressCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.storage.V2NIMStorageScene;
import com.netease.nimlib.sdk.v2.storage.V2NIMStorageService;
import com.netease.nimlib.sdk.v2.storage.V2NIMUploadFileParams;
import com.netease.nimlib.sdk.v2.storage.V2NIMUploadFileTask;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class h extends j implements V2NIMStorageService {

    /* JADX INFO: renamed from: com.netease.nimlib.v2.m.h$3, reason: invalid class name */
    class AnonymousClass3 implements com.netease.nimlib.net.a.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.netease.nimlib.v2.g.k f17456b;
        private long d;
        private int e = -1;

        AnonymousClass3(String str, com.netease.nimlib.v2.g.k kVar) {
            this.f17455a = str;
            this.f17456b = kVar;
        }

        @Override // com.netease.nimlib.net.a.a.f
        public void onCancel(com.netease.nimlib.net.a.a.e eVar) {
            h hVar = h.this;
            com.netease.nimlib.v2.g.k kVar = this.f17456b;
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_CANCELLED;
            hVar.a(kVar, v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
        }

        @Override // com.netease.nimlib.net.a.a.f
        public void onExpire(com.netease.nimlib.net.a.a.e eVar, String str) {
            h.this.a(this.f17456b, V2NIMErrorCode.V2NIM_ERROR_CODE_FILE_DOWNLOAD_FAILED.getCode(), str);
        }

        @Override // com.netease.nimlib.net.a.a.f
        public void onFail(com.netease.nimlib.net.a.a.e eVar, String str) {
            h.this.a(this.f17456b, V2NIMErrorCode.V2NIM_ERROR_CODE_FILE_DOWNLOAD_FAILED.getCode(), str);
        }

        @Override // com.netease.nimlib.net.a.a.f
        public void onGetLength(com.netease.nimlib.net.a.a.e eVar, long j) {
            com.netease.nimlib.log.c.b.a.d("V2NIMStorageService", this.f17455a + " onGetLength: " + j);
            this.d = j;
        }

        @Override // com.netease.nimlib.net.a.a.f
        public void onOK(com.netease.nimlib.net.a.a.e eVar) {
            h.this.a(this.f17456b, eVar.c());
        }

        @Override // com.netease.nimlib.net.a.a.f
        public void onProgress(com.netease.nimlib.net.a.a.e eVar, long j) {
            final int i;
            final V2NIMProgressCallback v2NIMProgressCallbackU = this.f17456b.u();
            if (v2NIMProgressCallbackU == null) {
                return;
            }
            long j2 = this.d;
            if (j2 == 0 || (i = (int) ((j * 100.0f) / j2)) == this.e) {
                return;
            }
            this.e = i;
            com.netease.nimlib.i.b.a(new Runnable() { // from class: com.netease.nimlib.v2.m.k
                @Override // java.lang.Runnable
                public final void run() {
                    v2NIMProgressCallbackU.onProgress(i);
                }
            }, this.f17456b);
        }

        @Override // com.netease.nimlib.net.a.a.f
        public void onStart(com.netease.nimlib.net.a.a.e eVar) {
            com.netease.nimlib.log.c.b.a.d("V2NIMStorageService", this.f17455a + " onStart: " + eVar.b());
        }
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMStorageService
    public V2NIMStorageScene addCustomStorageScene(String str, long j) {
        if (b("V2NIMStorageService", "addCustomStorageScene")) {
            com.netease.nimlib.e.a(com.netease.nimlib.e.q().appendCustomSceneByMilliseconds(str, j));
            return new com.netease.nimlib.v2.o.b(str, j);
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "addCustomStorageScene failed, v2 mode invalid");
        return null;
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMStorageService
    public void cancelUploadFile(V2NIMUploadFileTask v2NIMUploadFileTask, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("cancelUploadFile")) {
            if (v2NIMUploadFileTask == null) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "cancelUploadFile failed, fileTask is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            if (TextUtils.isEmpty(v2NIMUploadFileTask.getTaskId())) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "cancelUploadFile failed, fileTask taskId is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            V2NIMUploadFileParams uploadParams = v2NIMUploadFileTask.getUploadParams();
            if (uploadParams == null || !uploadParams.isValid()) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "cancelUploadFile failed, fileTask uploadFileParams is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            a.c cVarA = com.netease.nimlib.v2.o.a.a().a(v2NIMUploadFileTask.getTaskId());
            if (cVarA != null) {
                com.netease.nimlib.net.a.b.a.a().c(cVarA);
                b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS).o();
                return;
            }
            com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "cancelUploadFile failed, fileTask uploadRunnable is invalid");
            a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMStorageService
    public V2NIMUploadFileTask createUploadFileTask(V2NIMUploadFileParams v2NIMUploadFileParams) {
        if (!b("createUploadFileTask")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "createUploadFileTask failed, v2 mode invalid");
            return null;
        }
        if (v2NIMUploadFileParams != null && v2NIMUploadFileParams.isValid()) {
            return new com.netease.nimlib.v2.o.c(w.b(), v2NIMUploadFileParams);
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "createUploadFileTask failed, fileTask uploadFileParams is invalid");
        return null;
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMStorageService
    public void downloadFile(String str, String str2, V2NIMSuccessCallback<String> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback, V2NIMProgressCallback v2NIMProgressCallback) {
        if (b("downloadFile")) {
            if (TextUtils.isEmpty(str)) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "downloadFile failed, url is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            if (TextUtils.isEmpty(str2)) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "downloadFile failed, filePath is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            com.netease.nimlib.v2.g.k kVar = (com.netease.nimlib.v2.g.k) b();
            if (new File(str2).exists()) {
                kVar.b(str2).o();
                return;
            }
            AnonymousClass3 anonymousClass3 = new AnonymousClass3("downloadFile", kVar);
            if (com.netease.nimlib.biz.b.b.a().b()) {
                com.netease.nimlib.biz.b.b.a().a(str, str2, anonymousClass3);
            } else {
                com.netease.nimlib.net.a.a.g.a().a(new com.netease.nimlib.net.a.a.e(str, str2, anonymousClass3));
            }
        }
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMStorageService
    public List<V2NIMStorageScene> getStorageSceneList() {
        if (!b("V2NIMStorageService", "getStorageSceneList")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "getStorageSceneList failed, v2 mode invalid");
            return null;
        }
        HashMap<String, Long> nosTokenScene = com.netease.nimlib.e.q().getNosTokenScene();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Long> entry : nosTokenScene.entrySet()) {
            arrayList.add(new com.netease.nimlib.v2.o.b(entry.getKey(), entry.getValue().longValue()));
        }
        return arrayList;
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMStorageService
    public void shortUrlToLong(final String str, V2NIMSuccessCallback<String> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("shortUrlToLong")) {
            if (TextUtils.isEmpty(str)) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "shortUrlToLong failed, url is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            l lVarB = b();
            String strC = com.netease.nimlib.v2.o.a.a().c(str);
            if (!TextUtils.isEmpty(strC)) {
                com.netease.nimlib.log.c.b.a.d("V2NIMStorageService", "shortUrlToLong get from cache success, longUrl: " + strC);
                lVarB.b(strC).o();
                return;
            }
            if (com.netease.nimlib.net.a.a.g.e(str)) {
                com.netease.nimlib.biz.d.d.i iVar = new com.netease.nimlib.biz.d.d.i(str);
                iVar.b(true);
                iVar.a(lVarB);
                com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(iVar) { // from class: com.netease.nimlib.v2.m.h.2
                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                    public void a(com.netease.nimlib.biz.e.a aVar) {
                        super.a(aVar);
                        if (aVar.n() && (aVar instanceof com.netease.nimlib.biz.e.d.h)) {
                            com.netease.nimlib.biz.e.d.h hVar = (com.netease.nimlib.biz.e.d.h) aVar;
                            if (TextUtils.isEmpty(hVar.a())) {
                                return;
                            }
                            com.netease.nimlib.v2.o.a.a().a(str, hVar.a());
                        }
                    }
                });
                return;
            }
            com.netease.nimlib.log.c.b.a.d("V2NIMStorageService", "shortUrlToLong url is not short url: " + strC);
            lVarB.b(str).o();
            com.netease.nimlib.v2.o.a.a().a(str, str);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMStorageService
    public void uploadFile(final V2NIMUploadFileTask v2NIMUploadFileTask, V2NIMSuccessCallback<String> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback, V2NIMProgressCallback v2NIMProgressCallback) {
        if (b("uploadFile")) {
            if (v2NIMUploadFileTask == null) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "uploadFile failed, fileTask is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            if (TextUtils.isEmpty(v2NIMUploadFileTask.getTaskId())) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "uploadFile failed, fileTask taskId is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            V2NIMUploadFileParams uploadParams = v2NIMUploadFileTask.getUploadParams();
            if (uploadParams == null || !uploadParams.isValid()) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "uploadFile failed, fileTask uploadFileParams is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            String filePath = uploadParams.getFilePath();
            if (TextUtils.isEmpty(filePath)) {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "uploadFile failed, fileTask filePath is invalid");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
                return;
            }
            if (new File(filePath).exists()) {
                final l lVarB = b();
                com.netease.nimlib.v2.o.a.a().a(v2NIMUploadFileTask.getTaskId(), com.netease.nimlib.net.a.b.a.a().a(filePath, m.b(filePath), lVarB, uploadParams.getSceneName(), true, new com.netease.nimlib.net.a.b.c() { // from class: com.netease.nimlib.v2.m.h.1
                    private int d = -1;

                    @Override // com.netease.nimlib.net.a.b.c
                    public void a(Object obj, long j, long j2) {
                        final V2NIMProgressCallback v2NIMProgressCallbackU;
                        final int i;
                        l lVar = lVarB;
                        if (!(lVar instanceof com.netease.nimlib.v2.g.k) || (v2NIMProgressCallbackU = ((com.netease.nimlib.v2.g.k) lVar).u()) == null || (i = (int) ((j * 100.0f) / j2)) == this.d) {
                            return;
                        }
                        this.d = i;
                        com.netease.nimlib.i.b.a(new Runnable() { // from class: com.netease.nimlib.v2.m.h.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                v2NIMProgressCallbackU.onProgress(i);
                            }
                        }, lVarB);
                    }

                    @Override // com.netease.nimlib.net.a.b.c
                    public void a(Object obj, String str) {
                        com.netease.nimlib.v2.o.a.a().a(v2NIMUploadFileTask.getTaskId());
                        l lVar = lVarB;
                        if (lVar != null) {
                            lVar.b(str).o();
                        }
                    }

                    @Override // com.netease.nimlib.net.a.b.c
                    public void a(Object obj, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str) {
                        com.netease.nimlib.v2.o.a.a().a(v2NIMUploadFileTask.getTaskId());
                        l lVar = lVarB;
                        if (lVar != null) {
                            if (i == 5 || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kInvalidTag) {
                                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("scene invalid: %s %s %s %s", obj, Integer.valueOf(i), hAvailableFCSErrorCode, str)).o();
                            } else {
                                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_FILE_UPLOAD_FAILED.getCode(), String.format("upload onFailure: %s %s %s %s", obj, Integer.valueOf(i), hAvailableFCSErrorCode, str)).o();
                            }
                        }
                    }

                    @Override // com.netease.nimlib.net.a.b.c
                    public void a(Object obj) {
                        com.netease.nimlib.v2.o.a.a().a(v2NIMUploadFileTask.getTaskId());
                        l lVar = lVarB;
                        if (lVar != null) {
                            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_CANCELLED.getCode(), "onCanceled: " + obj).o();
                        }
                    }
                }));
            } else {
                com.netease.nimlib.log.c.b.a.f("V2NIMStorageService", "uploadFile failed, file not exist");
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_FILE_NOT_FOUND);
            }
        }
    }
}
