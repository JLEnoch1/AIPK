package com.netease.nimlib.biz.c.c;

import android.text.TextUtils;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.biz.c.c.i;
import com.netease.nimlib.biz.d.d.q;
import com.netease.nimlib.biz.e.d.m;
import com.netease.nimlib.plugin.interact.IChatRoomInteract;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.c.i {
    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2) {
        q qVar = new q(str2);
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.biz.i.a().a(qVar, com.netease.nimlib.biz.g.a.d);
            return;
        }
        IChatRoomInteract iChatRoomInteract = (IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class);
        if (iChatRoomInteract == null) {
            return;
        }
        iChatRoomInteract.sendRequest(str, qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.netease.nimlib.biz.c.a
    public void a(final com.netease.nimlib.biz.e.a aVar) {
        final m mVar = (m) aVar;
        com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: k75
            @Override // java.lang.Runnable
            public final void run() {
                i.a(mVar, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(m mVar, com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.log.c.b.a.d("UploadLogNotifyHandler", "upload log , type = " + mVar.a());
        String strA = com.netease.nimlib.log.a.a(mVar.a() == 0);
        if (strA == null) {
            com.netease.nimlib.log.c.b.a.f("UploadLogNotifyHandler", "upload log zip file is null ");
        } else {
            a(aVar.j().p(), strA, NimNosSceneKeyConstant.NIM_SYSTEM_NOS_SCENE);
        }
    }

    private static void a(final String str, final String str2, String str3) {
        com.netease.nimlib.net.a.b.a.a().a(str, str2, null, str2, str3, false, new com.netease.nimlib.net.a.b.c() { // from class: com.netease.nimlib.biz.c.c.i.1
            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj) {
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, long j, long j2) {
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, String str4) {
                i.b(str, str4);
                new File(str2).delete();
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str4) {
                com.netease.nimlib.log.c.b.a.d("UploadLogNotifyHandler", String.format("upload log file error, code = %s fcsCode = %s", Integer.valueOf(i), hAvailableFCSErrorCode));
            }
        });
    }
}
