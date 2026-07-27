package com.mob.commons.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.IBinder;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0759r;
import com.mob.commons.b.h;
import com.mob.tools.utils.DH;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class m extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f13354c;
    private String d;

    public m(Context context) {
        super(context);
        this.f13354c = C0759r.b("025b;cjceckMge3dbEhci(ckcjBied.chcbckddfg'iedIddek");
    }

    @Override // com.mob.commons.b.h
    protected Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(C0759r.b("017bGcjceckKge:dbPhci+ckcjLied chcb"), C0759r.b("033b:cjceck1ge)db1hciIckcjIied<chcbckddcb1edh^chdedbdkAe>ciccchUbe")));
        intent.setAction(C0759r.b("040cbh-chcjZdXckAb_cjceck%geWdbNhci3ckcj9ied@chcbckfgfkfhdfcgddekcgdkfhfifjdddcfh"));
        return intent;
    }

    @Override // com.mob.commons.b.h
    public h.b a(IBinder iBinder) {
        h.b bVar = new h.b();
        bVar.f13348a = a(iBinder, C0759r.b("004Qfgdjddek"));
        return bVar;
    }

    private final String a(IBinder iBinder, String str) {
        if (TextUtils.isEmpty(this.d)) {
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                DH.requester(MobSDK.getContext()).getMpfo(this.f13343b, 64).request(new DH.DHResponder() { // from class: com.mob.commons.b.m.1
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        if (dHResponse.getMpfo(new int[0]) != null) {
                            linkedBlockingQueue.offer(dHResponse.getMpfo(new int[0]));
                        } else {
                            linkedBlockingQueue.offer(Boolean.FALSE);
                        }
                    }
                });
                Object objPoll = linkedBlockingQueue.poll(300L, TimeUnit.MILLISECONDS);
                Signature[] signatureArrB = !(objPoll instanceof Boolean) ? com.mob.tools.c.b(objPoll, this.f13343b) : null;
                if (signatureArrB != null && signatureArrB.length > 0) {
                    byte[] byteArray = signatureArrB[0].toByteArray();
                    MessageDigest messageDigest = MessageDigest.getInstance(C0759r.b("004Bdkejecge"));
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : bArrDigest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        this.d = sb.toString();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return a(str, iBinder, this.f13354c, 1, this.f13343b, this.d, str);
    }
}
