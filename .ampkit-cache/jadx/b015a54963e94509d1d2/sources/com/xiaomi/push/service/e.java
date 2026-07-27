package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.push.fa;
import com.xiaomi.push.ga;
import com.xiaomi.push.gb;
import com.xiaomi.push.gc;
import com.xiaomi.push.ge;
import com.xiaomi.push.service.av;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f19810a = new q();

    public static String a(av.b bVar) {
        StringBuilder sb;
        String str;
        if ("9".equals(bVar.g)) {
            sb = new StringBuilder();
            sb.append(bVar.f1054a);
            str = ".permission.MIMC_RECEIVE";
        } else {
            sb = new StringBuilder();
            sb.append(bVar.f1054a);
            str = ".permission.MIPUSH_RECEIVE";
        }
        sb.append(str);
        return sb.toString();
    }

    private static void a(Context context, Intent intent, av.b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, a(bVar));
        }
    }

    av.b a(fa faVar) {
        Collection<av.b> collectionM739a = av.a().m739a(Integer.toString(faVar.a()));
        if (collectionM739a.isEmpty()) {
            return null;
        }
        Iterator<av.b> it = collectionM739a.iterator();
        if (collectionM739a.size() == 1) {
            return it.next();
        }
        String strG = faVar.g();
        while (it.hasNext()) {
            av.b next = it.next();
            if (TextUtils.equals(strG, next.f1057b)) {
                return next;
            }
        }
        return null;
    }

    av.b a(gc gcVar) {
        Collection<av.b> collectionM739a = av.a().m739a(gcVar.k());
        if (collectionM739a.isEmpty()) {
            return null;
        }
        Iterator<av.b> it = collectionM739a.iterator();
        if (collectionM739a.size() == 1) {
            return it.next();
        }
        String strM = gcVar.m();
        String strL = gcVar.l();
        while (it.hasNext()) {
            av.b next = it.next();
            if (TextUtils.equals(strM, next.f1057b) || TextUtils.equals(strL, next.f1057b)) {
                return next;
            }
        }
        return null;
    }

    @SuppressLint({"WrongConstant"})
    public void a(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.service_started");
        if (com.xiaomi.push.l.c()) {
            intent.addFlags(16777216);
        }
        context.sendBroadcast(intent);
    }

    public void a(Context context, av.b bVar, int i) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_closed");
        intent.setPackage(bVar.f1054a);
        intent.putExtra(az.s, bVar.g);
        intent.putExtra("ext_reason", i);
        intent.putExtra(az.p, bVar.f1057b);
        intent.putExtra(az.D, bVar.i);
        if (bVar.f1048a == null || !"9".equals(bVar.g)) {
            a(context, intent, bVar);
            return;
        }
        try {
            bVar.f1048a.send(Message.obtain(null, 17, intent));
        } catch (RemoteException unused) {
            bVar.f1048a = null;
            StringBuilder sb = new StringBuilder();
            sb.append("peer may died: ");
            String str = bVar.f1057b;
            sb.append(str.substring(str.lastIndexOf(64)));
            com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
        }
    }

    public void a(Context context, av.b bVar, String str, String str2) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            com.xiaomi.channel.commonutils.logger.b.d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f1054a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(az.p, bVar.f1057b);
        intent.putExtra(az.D, bVar.i);
        a(context, intent, bVar);
    }

    public void a(Context context, av.b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            this.f19810a.a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f1054a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(az.p, bVar.f1057b);
        intent.putExtra(az.D, bVar.i);
        a(context, intent, bVar);
    }

    public void a(XMPushService xMPushService, String str, fa faVar) {
        av.b bVarA = a(faVar);
        if (bVarA == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify channel closed! channel " + str + " not registered");
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.f19810a.a(xMPushService, faVar, bVarA);
            return;
        }
        String str2 = bVarA.f1054a;
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.new_msg");
        intent.setPackage(str2);
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_raw_packet", faVar.m440a(bVarA.h));
        intent.putExtra(az.D, bVarA.i);
        intent.putExtra(az.w, bVarA.h);
        if (bVarA.f1048a != null) {
            try {
                bVarA.f1048a.send(Message.obtain(null, 17, intent));
                com.xiaomi.channel.commonutils.logger.b.m148a("message was sent by messenger for chid=" + str);
                return;
            } catch (RemoteException unused) {
                bVarA.f1048a = null;
                StringBuilder sb = new StringBuilder();
                sb.append("peer may died: ");
                String str3 = bVarA.f1057b;
                sb.append(str3.substring(str3.lastIndexOf(64)));
                com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
            }
        }
        if ("com.xiaomi.xmsf".equals(str2)) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m148a("broadcast message to " + str2 + ", chid=" + str);
        a(xMPushService, intent, bVarA);
    }

    public void a(XMPushService xMPushService, String str, gc gcVar) {
        String str2;
        String str3;
        av.b bVarA = a(gcVar);
        if (bVarA != null) {
            if ("5".equalsIgnoreCase(str)) {
                this.f19810a.a(xMPushService, gcVar, bVarA);
                return;
            }
            String str4 = bVarA.f1054a;
            if (gcVar instanceof gb) {
                str3 = "com.xiaomi.push.new_msg";
            } else if (gcVar instanceof ga) {
                str3 = "com.xiaomi.push.new_iq";
            } else if (gcVar instanceof ge) {
                str3 = "com.xiaomi.push.new_pres";
            } else {
                str2 = "unknown packet type, drop it";
            }
            Intent intent = new Intent();
            intent.setAction(str3);
            intent.setPackage(str4);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_packet", gcVar.a());
            intent.putExtra(az.D, bVarA.i);
            intent.putExtra(az.w, bVarA.h);
            a(xMPushService, intent, bVarA);
            return;
        }
        str2 = "error while notify channel closed! channel " + str + " not registered";
        com.xiaomi.channel.commonutils.logger.b.d(str2);
    }
}
