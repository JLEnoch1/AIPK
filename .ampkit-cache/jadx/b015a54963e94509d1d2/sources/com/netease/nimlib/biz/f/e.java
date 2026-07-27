package com.netease.nimlib.biz.f;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.m.d;
import com.netease.nimlib.plugin.interact.IChatRoomInteract;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.misc.DirCacheFileType;
import com.netease.nimlib.sdk.misc.MiscService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.i.k implements MiscService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f14742a = 0;

    /* JADX INFO: renamed from: com.netease.nimlib.biz.f.e$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14756a;

        static {
            int[] iArr = new int[DirCacheFileType.values().length];
            f14756a = iArr;
            try {
                iArr[DirCacheFileType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14756a[DirCacheFileType.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14756a[DirCacheFileType.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14756a[DirCacheFileType.AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14756a[DirCacheFileType.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14756a[DirCacheFileType.THUMB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.netease.nimlib.sdk.misc.MiscService
    public InvocationFuture<Void> clearDirCache(final List<DirCacheFileType> list, final long j, final long j2) {
        final com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: com.netease.nimlib.biz.f.e.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.netease.nimlib.o.i.b(e.this.a((List<DirCacheFileType>) list), j, j2);
                    lVarB.b((Object) null).o();
                } catch (Throwable th) {
                    lVarB.a(th).o();
                }
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.misc.MiscService
    public InvocationFuture<String> getSdkLogUpload(final boolean z, final String str, final String str2) {
        final com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: e35
            @Override // java.lang.Runnable
            public final void run() {
                this.f20369a.a(z, lVarB, str, str2);
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.misc.MiscService
    public InvocationFuture<Long> getServerTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        final com.netease.nimlib.i.l lVarB = b();
        long j = jCurrentTimeMillis - this.f14742a;
        long jC = com.netease.nimlib.biz.i.a().b().c();
        if (jC <= 0 || j > Math.max(com.netease.nimlib.c.f().fetchServerTimeInterval, 1000L)) {
            com.netease.nimlib.biz.i.a().b().a(new d.a() { // from class: com.netease.nimlib.biz.f.e.4
                @Override // com.netease.nimlib.m.d.a
                public void a(long j2) {
                    lVarB.b(Long.valueOf(j2)).o();
                }

                @Override // com.netease.nimlib.m.d.a
                public void a(int i, String str) {
                    lVarB.a(i).o();
                }
            }, true);
            return null;
        }
        lVarB.b(Long.valueOf(jC)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.misc.MiscService
    public InvocationFuture<Long> getSizeOfDirCache(final List<DirCacheFileType> list, final long j, final long j2) {
        final com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: com.netease.nimlib.biz.f.e.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    lVarB.b(Long.valueOf(com.netease.nimlib.o.i.a(e.this.a((List<DirCacheFileType>) list), j, j2))).o();
                } catch (Throwable th) {
                    lVarB.a(th).o();
                }
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.misc.MiscService
    public InvocationFuture<String> zipLogs() {
        final com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: com.netease.nimlib.biz.f.e.1
            @Override // java.lang.Runnable
            public void run() {
                lVarB.b(com.netease.nimlib.log.a.a(false)).o();
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> a(List<DirCacheFileType> list) {
        String strB;
        ArrayList arrayList = new ArrayList();
        Iterator<DirCacheFileType> it = list.iterator();
        while (it.hasNext()) {
            switch (AnonymousClass6.f14756a[it.next().ordinal()]) {
                case 1:
                    strB = com.netease.nimlib.o.b.c.b(com.netease.nimlib.o.b.b.TYPE_IMAGE);
                    break;
                case 2:
                    strB = com.netease.nimlib.o.b.c.b(com.netease.nimlib.o.b.b.TYPE_LOG);
                    break;
                case 3:
                    strB = com.netease.nimlib.o.b.c.b(com.netease.nimlib.o.b.b.TYPE_VIDEO);
                    break;
                case 4:
                    strB = com.netease.nimlib.o.b.c.b(com.netease.nimlib.o.b.b.TYPE_AUDIO);
                    break;
                case 5:
                    strB = com.netease.nimlib.o.b.c.b(com.netease.nimlib.o.b.b.TYPE_FILE);
                    break;
                case 6:
                    strB = com.netease.nimlib.o.b.c.b(com.netease.nimlib.o.b.b.TYPE_THUMB_IMAGE);
                    break;
                default:
                    strB = null;
                    break;
            }
            if (!TextUtils.isEmpty(strB)) {
                arrayList.add(strB);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, final com.netease.nimlib.i.l lVar, final String str, final String str2) {
        final String strA = com.netease.nimlib.log.a.a(z);
        if (strA == null) {
            lVar.a(6);
        } else {
            com.netease.nimlib.net.a.b.a.a().a(str, strA, "", null, strA, NimNosSceneKeyConstant.NIM_SYSTEM_NOS_SCENE, false, new com.netease.nimlib.net.a.b.c() { // from class: com.netease.nimlib.biz.f.e.5
                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj, long j, long j2) {
                }

                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj, String str3) {
                    com.netease.nimlib.biz.d.d.q qVar = new com.netease.nimlib.biz.d.d.q(str3, true, str2);
                    qVar.a(lVar);
                    e.this.a(str, qVar);
                    new File(strA).delete();
                    lVar.b(str3).o();
                }

                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str3) {
                    lVar.a(i).o();
                }

                @Override // com.netease.nimlib.net.a.b.c
                public void a(Object obj) {
                    lVar.a(TTAdConstant.LIVE_FEED_URL_CODE);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.netease.nimlib.biz.d.d.q qVar) {
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(qVar));
            return;
        }
        IChatRoomInteract iChatRoomInteract = (IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class);
        if (iChatRoomInteract == null) {
            return;
        }
        iChatRoomInteract.sendRequest(str, qVar);
    }
}
