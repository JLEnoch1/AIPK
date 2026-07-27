package com.xiaomi.push.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.Cif;
import com.xiaomi.push.ai;
import com.xiaomi.push.cs;
import com.xiaomi.push.db;
import com.xiaomi.push.ea;
import com.xiaomi.push.ek;
import com.xiaomi.push.el;
import com.xiaomi.push.er;
import com.xiaomi.push.fa;
import com.xiaomi.push.fh;
import com.xiaomi.push.fl;
import com.xiaomi.push.fm;
import com.xiaomi.push.fo;
import com.xiaomi.push.fq;
import com.xiaomi.push.fr;
import com.xiaomi.push.fw;
import com.xiaomi.push.ga;
import com.xiaomi.push.gb;
import com.xiaomi.push.gc;
import com.xiaomi.push.ge;
import com.xiaomi.push.gq;
import com.xiaomi.push.gx;
import com.xiaomi.push.gz;
import com.xiaomi.push.ha;
import com.xiaomi.push.hd;
import com.xiaomi.push.hf;
import com.xiaomi.push.hj;
import com.xiaomi.push.hk;
import com.xiaomi.push.ib;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import com.xiaomi.push.iv;
import com.xiaomi.push.service.av;
import com.xiaomi.push.service.h;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class XMPushService extends Service implements fo {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ContentObserver f983a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fh f985a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fl f986a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fm f987a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private e f989a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private p f990a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bf f992a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.e f993a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f996a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ContentObserver f999b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19705a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19706b = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f982a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Class f995a = XMJobService.class;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private au f991a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.h f994a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Messenger f984a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Collection<ai> f998a = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<l> f997a = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fq f988a = new br(this);

    class a extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        av.b f1000a;

        public a(av.b bVar) {
            super(9);
            this.f1000a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "bind the client. " + this.f1000a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            String str;
            try {
                if (!XMPushService.this.m706c()) {
                    com.xiaomi.channel.commonutils.logger.b.d("trying bind while the connection is not created, quit!");
                    return;
                }
                av avVarA = av.a();
                av.b bVar = this.f1000a;
                av.b bVarA = avVarA.a(bVar.g, bVar.f1057b);
                if (bVarA == null) {
                    str = "ignore bind because the channel " + this.f1000a.g + " is removed ";
                } else if (bVarA.f1052a == av.c.unbind) {
                    bVarA.a(av.c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f986a.a(bVarA);
                    gz.a(XMPushService.this, bVarA);
                    return;
                } else {
                    str = "trying duplicate bind, ingore! " + bVarA.f1052a;
                }
                com.xiaomi.channel.commonutils.logger.b.m148a(str);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                XMPushService.this.a(10, e);
            } catch (Throwable unused) {
            }
        }
    }

    static class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final av.b f19708a;

        public b(av.b bVar) {
            super(12);
            this.f19708a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "bind time out. chid=" + this.f19708a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            this.f19708a.a(av.c.unbind, 1, 21, (String) null, (String) null);
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return TextUtils.equals(((b) obj).f19708a.g, this.f19708a.g);
            }
            return false;
        }

        public int hashCode() {
            return this.f19708a.g.hashCode();
        }
    }

    class c extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private fa f19709a;

        public c(fa faVar) {
            super(8);
            this.f19709a = faVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            XMPushService.this.f991a.a(this.f19709a);
        }
    }

    public class d extends i {
        d() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "do reconnect..";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            if (XMPushService.this.m702a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                    return;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m148a("should not connect. quit the job.");
        }
    }

    class e extends BroadcastReceiver {
        e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    public class f extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Exception f1002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19713b;

        f(int i, Exception exc) {
            super(2);
            this.f19713b = i;
            this.f1002a = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "disconnect the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            XMPushService.this.a(this.f19713b, this.f1002a);
        }
    }

    class g extends i {
        g() {
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "Init Job";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            XMPushService.this.c();
        }
    }

    class h extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Intent f19715a;

        public h(Intent intent) {
            super(15);
            this.f19715a = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "Handle intent action = " + this.f19715a.getAction();
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            XMPushService.this.c(this.f19715a);
        }
    }

    public static abstract class i extends h.b {
        public i(int i) {
            super(i);
        }

        public abstract String a();

        /* JADX INFO: renamed from: a */
        public abstract void mo469a();

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f19815a;
            if (i != 4 && i != 8) {
                com.xiaomi.channel.commonutils.logger.b.m149a(com.xiaomi.channel.commonutils.logger.a.f19178a, a());
            }
            mo469a();
        }
    }

    class j extends i {
        public j() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "ask the job queue to quit";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            XMPushService.this.f994a.m758a();
        }
    }

    class k extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private gc f19717a;

        public k(gc gcVar) {
            super(8);
            this.f19717a = gcVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            XMPushService.this.f991a.a(this.f19717a);
        }
    }

    public interface l {
        /* JADX INFO: renamed from: a */
        void mo508a();
    }

    class m extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f1005a;

        public m(boolean z) {
            super(4);
            this.f1005a = z;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "send ping..";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            if (XMPushService.this.m706c()) {
                try {
                    if (!this.f1005a) {
                        gz.a();
                    }
                    XMPushService.this.f986a.b(this.f1005a);
                } catch (fw e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
        }
    }

    class n extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        av.b f1006a;

        public n(av.b bVar) {
            super(4);
            this.f1006a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "rebind the client. " + this.f1006a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            try {
                this.f1006a.a(av.c.unbind, 1, 16, (String) null, (String) null);
                fl flVar = XMPushService.this.f986a;
                av.b bVar = this.f1006a;
                flVar.a(bVar.g, bVar.f1057b);
                this.f1006a.a(av.c.binding, 1, 16, (String) null, (String) null);
                XMPushService.this.f986a.a(this.f1006a);
            } catch (fw e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                XMPushService.this.a(10, e);
            }
        }
    }

    class o extends i {
        o() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "reset the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            XMPushService.this.a(11, (Exception) null);
            if (XMPushService.this.m702a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                }
            }
        }
    }

    class p extends BroadcastReceiver {
        p() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    class q extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        av.b f1007a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f1008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f19723b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        String f1009b;

        public q(av.b bVar, int i, String str, String str2) {
            super(9);
            this.f1007a = bVar;
            this.f19723b = i;
            this.f1008a = str;
            this.f1009b = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "unbind the channel. " + this.f1007a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo469a() {
            if (this.f1007a.f1052a != av.c.unbind && XMPushService.this.f986a != null) {
                try {
                    fl flVar = XMPushService.this.f986a;
                    av.b bVar = this.f1007a;
                    flVar.a(bVar.g, bVar.f1057b);
                } catch (fw e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
            this.f1007a.a(av.c.unbind, this.f19723b, 0, this.f1009b, this.f1008a);
        }
    }

    static {
        cs.a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
    }

    private gc a(gc gcVar, String str, String str2) {
        StringBuilder sb;
        String str3;
        av avVarA = av.a();
        List<String> listM740a = avVarA.m740a(str);
        if (listM740a.isEmpty()) {
            sb = new StringBuilder();
            str3 = "open channel should be called first before sending a packet, pkg=";
        } else {
            gcVar.o(str);
            str = gcVar.k();
            if (TextUtils.isEmpty(str)) {
                str = listM740a.get(0);
                gcVar.l(str);
            }
            av.b bVarA = avVarA.a(str, gcVar.m());
            if (!m706c()) {
                sb = new StringBuilder();
                str3 = "drop a packet as the channel is not connected, chid=";
            } else {
                if (bVarA != null && bVarA.f1052a == av.c.binded) {
                    if (TextUtils.equals(str2, bVarA.i)) {
                        return gcVar;
                    }
                    sb = new StringBuilder();
                    sb.append("invalid session. ");
                    sb.append(str2);
                    com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
                    return null;
                }
                sb = new StringBuilder();
                str3 = "drop a packet as the channel is not opened, chid=";
            }
        }
        sb.append(str3);
        sb.append(str);
        com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
        return null;
    }

    private av.b a(String str, Intent intent) {
        av.b bVarA = av.a().a(str, intent.getStringExtra(az.p));
        if (bVarA == null) {
            bVarA = new av.b(this);
        }
        bVarA.g = intent.getStringExtra(az.s);
        bVarA.f1057b = intent.getStringExtra(az.p);
        bVarA.f19758c = intent.getStringExtra(az.u);
        bVarA.f1054a = intent.getStringExtra(az.A);
        bVarA.e = intent.getStringExtra(az.y);
        bVarA.f = intent.getStringExtra(az.z);
        bVarA.f1056a = intent.getBooleanExtra(az.x, false);
        bVarA.h = intent.getStringExtra(az.w);
        bVarA.i = intent.getStringExtra(az.D);
        bVarA.d = intent.getStringExtra(az.v);
        bVarA.f1053a = this.f993a;
        bVarA.a((Messenger) intent.getParcelableExtra(az.H));
        bVarA.f1046a = getApplicationContext();
        av.a().a(bVarA);
        return bVarA;
    }

    private String a() {
        String strB;
        com.xiaomi.push.ao.a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        String strName = null;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            bc bcVarA = bc.a(this);
            strB = null;
            while (true) {
                if (!TextUtils.isEmpty(strB) && bcVarA.a() != 0) {
                    break;
                }
                if (TextUtils.isEmpty(strB)) {
                    strB = com.xiaomi.push.l.m672a("ro.miui.region");
                    if (TextUtils.isEmpty(strB)) {
                        strB = com.xiaomi.push.l.m672a("ro.product.locale.region");
                    }
                }
                try {
                    synchronized (obj) {
                        obj.wait(100L);
                    }
                } catch (InterruptedException unused) {
                }
            }
        } else {
            strB = com.xiaomi.push.l.b();
        }
        if (!TextUtils.isEmpty(strB)) {
            com.xiaomi.push.service.a.a(getApplicationContext()).b(strB);
            strName = com.xiaomi.push.l.a(strB).name();
        }
        com.xiaomi.channel.commonutils.logger.b.m148a("wait region :" + strName + " cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return strName;
    }

    private void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(android.content.Intent r11) {
        /*
            r10 = this;
            java.lang.String r0 = com.xiaomi.push.service.az.A
            java.lang.String r0 = r11.getStringExtra(r0)
            java.lang.String r1 = com.xiaomi.push.service.az.D
            java.lang.String r1 = r11.getStringExtra(r1)
            java.lang.String r2 = "ext_packet"
            android.os.Bundle r2 = r11.getBundleExtra(r2)
            com.xiaomi.push.service.av r3 = com.xiaomi.push.service.av.a()
            if (r2 == 0) goto L3a
            com.xiaomi.push.gb r11 = new com.xiaomi.push.gb
            r11.<init>(r2)
            com.xiaomi.push.gc r11 = r10.a(r11, r0, r1)
            com.xiaomi.push.gb r11 = (com.xiaomi.push.gb) r11
            if (r11 != 0) goto L26
            return
        L26:
            java.lang.String r0 = r11.k()
            java.lang.String r1 = r11.m()
            com.xiaomi.push.service.av$b r0 = r3.a(r0, r1)
            java.lang.String r0 = r0.h
            com.xiaomi.push.fa r11 = com.xiaomi.push.fa.a(r11, r0)
            goto Lbb
        L3a:
            java.lang.String r0 = "ext_raw_packet"
            byte[] r0 = r11.getByteArrayExtra(r0)
            r1 = 0
            if (r0 == 0) goto Lba
            java.lang.String r2 = com.xiaomi.push.service.az.p     // Catch: java.lang.NumberFormatException -> L4e
            java.lang.String r2 = r11.getStringExtra(r2)     // Catch: java.lang.NumberFormatException -> L4e
            long r4 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> L4e
            goto L50
        L4e:
            r4 = 0
        L50:
            java.lang.String r2 = com.xiaomi.push.service.az.q
            java.lang.String r2 = r11.getStringExtra(r2)
            java.lang.String r6 = com.xiaomi.push.service.az.r
            java.lang.String r6 = r11.getStringExtra(r6)
            java.lang.String r7 = "ext_chid"
            java.lang.String r7 = r11.getStringExtra(r7)
            java.lang.String r8 = java.lang.String.valueOf(r4)
            com.xiaomi.push.service.av$b r3 = r3.a(r7, r8)
            if (r3 == 0) goto Lba
            com.xiaomi.push.fa r8 = new com.xiaomi.push.fa
            r8.<init>()
            int r9 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.NumberFormatException -> L79
            r8.a(r9)     // Catch: java.lang.NumberFormatException -> L79
            goto L7a
        L79:
        L7a:
            java.lang.String r9 = "SECMSG"
            r8.a(r9, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 == 0) goto L87
            java.lang.String r2 = "xiaomi.com"
        L87:
            r8.a(r4, r2, r6)
            java.lang.String r1 = "ext_pkt_id"
            java.lang.String r2 = r11.getStringExtra(r1)
            r8.a(r2)
            java.lang.String r2 = r3.h
            r8.a(r0, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "send a message: chid="
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = ", packetId="
            r0.append(r2)
            java.lang.String r11 = r11.getStringExtra(r1)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            com.xiaomi.channel.commonutils.logger.b.m148a(r11)
            r11 = r8
            goto Lbb
        Lba:
            r11 = r1
        Lbb:
            if (r11 == 0) goto Lc5
            com.xiaomi.push.service.bg r0 = new com.xiaomi.push.service.bg
            r0.<init>(r10, r11)
            r10.c(r0)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.XMPushService.a(android.content.Intent):void");
    }

    private void a(Intent intent, int i2) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
        boolean booleanExtra = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        ie ieVar = new ie();
        try {
            ip.a(ieVar, byteArrayExtra);
            com.xiaomi.push.ai.a(getApplicationContext()).a((ai.a) new com.xiaomi.push.service.b(ieVar, new WeakReference(this), booleanExtra), i2);
        } catch (iv unused) {
            com.xiaomi.channel.commonutils.logger.b.d("aw_ping : send help app ping  error");
        }
    }

    private void a(String str, int i2) {
        Collection<av.b> collectionM739a = av.a().m739a(str);
        if (collectionM739a != null) {
            for (av.b bVar : collectionM739a) {
                if (bVar != null) {
                    a(new q(bVar, i2, null, null));
                }
            }
        }
        av.a().m742a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context) {
        try {
            com.xiaomi.push.ao.a();
            for (int i2 = 100; i2 > 0; i2--) {
                if (com.xiaomi.push.bg.c(context)) {
                    com.xiaomi.channel.commonutils.logger.b.m148a("network connectivity ok.");
                    return true;
                }
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Exception unused2) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m691a(String str, Intent intent) {
        av.b bVarA = av.a().a(str, intent.getStringExtra(az.p));
        boolean z = false;
        if (bVarA == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(az.D);
        String stringExtra2 = intent.getStringExtra(az.w);
        if (!TextUtils.isEmpty(bVarA.i) && !TextUtils.equals(stringExtra, bVarA.i)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("session changed. old session=" + bVarA.i + ", new session=" + stringExtra + " chid = " + str);
            z = true;
        }
        if (stringExtra2.equals(bVarA.h)) {
            return z;
        }
        com.xiaomi.channel.commonutils.logger.b.m148a("security changed. chid = " + str + " sechash = " + com.xiaomi.push.bl.a(stringExtra2));
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private int[] m692a() {
        String[] strArrSplit;
        String strA = aq.a(getApplicationContext()).a(hk.FallDownTimeRange.a(), "");
        if (!TextUtils.isEmpty(strA) && (strArrSplit = strA.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length >= 2) {
            int[] iArr = new int[2];
            try {
                iArr[0] = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                iArr[1] = iIntValue;
                int i2 = iArr[0];
                if (i2 >= 0 && i2 <= 23 && iIntValue >= 0 && iIntValue <= 23 && i2 != iIntValue) {
                    return iArr;
                }
            } catch (NumberFormatException e2) {
                com.xiaomi.channel.commonutils.logger.b.d("parse falldown time range failure: " + e2);
            }
        }
        return null;
    }

    private void b(Intent intent) {
        String stringExtra = intent.getStringExtra(az.A);
        String stringExtra2 = intent.getStringExtra(az.D);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        int length = parcelableArrayExtra.length;
        gb[] gbVarArr = new gb[length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i2 = 0; i2 < parcelableArrayExtra.length; i2++) {
            gb gbVar = new gb((Bundle) parcelableArrayExtra[i2]);
            gbVarArr[i2] = gbVar;
            gb gbVar2 = (gb) a(gbVar, stringExtra, stringExtra2);
            gbVarArr[i2] = gbVar2;
            if (gbVar2 == null) {
                return;
            }
        }
        av avVarA = av.a();
        fa[] faVarArr = new fa[length];
        for (int i3 = 0; i3 < length; i3++) {
            gb gbVar3 = gbVarArr[i3];
            faVarArr[i3] = fa.a(gbVar3, avVarA.a(gbVar3.k(), gbVar3.m()).h);
        }
        c(new com.xiaomi.push.service.c(this, faVarArr));
    }

    private void b(boolean z) {
        this.f982a = System.currentTimeMillis();
        if (m706c()) {
            if (com.xiaomi.push.bg.b(this)) {
                c(new m(z));
                return;
            }
            c(new f(17, null));
        }
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        String str;
        com.xiaomi.push.service.a aVarA = com.xiaomi.push.service.a.a(getApplicationContext());
        String strA = aVarA.a();
        com.xiaomi.channel.commonutils.logger.b.m148a("region of cache is " + strA);
        if (TextUtils.isEmpty(strA)) {
            strA = a();
        }
        if (TextUtils.isEmpty(strA)) {
            this.f996a = com.xiaomi.push.o.China.name();
        } else {
            this.f996a = strA;
            aVarA.a(strA);
            if (com.xiaomi.push.o.Global.name().equals(this.f996a)) {
                str = "app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.o.Europe.name().equals(this.f996a)) {
                str = "fr.app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.o.Russia.name().equals(this.f996a)) {
                str = "ru.app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.o.India.name().equals(this.f996a)) {
                str = "idmb.app.chat.global.xiaomi.net";
            }
            fm.a(str);
        }
        if (com.xiaomi.push.o.China.name().equals(this.f996a)) {
            fm.a("cn.app.chat.xiaomi.net");
        }
        if (m697h()) {
            ca caVar = new ca(this, 11);
            a(caVar);
            com.xiaomi.push.service.m.a(new cb(this, caVar));
        }
        try {
            if (com.xiaomi.push.t.m777a()) {
                this.f993a.a(this);
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Intent intent) {
        String str;
        com.xiaomi.push.service.e eVar;
        boolean z;
        int i2;
        String str2;
        i nVar;
        String str3;
        String strB;
        String str4;
        bg bgVar;
        av avVarA = av.a();
        boolean z2 = true;
        int i3 = 0;
        if (az.d.equalsIgnoreCase(intent.getAction()) || az.j.equalsIgnoreCase(intent.getAction())) {
            String stringExtra = intent.getStringExtra(az.s);
            if (!TextUtils.isEmpty(intent.getStringExtra(az.w))) {
                if (stringExtra == null) {
                    str = "channel id is empty, do nothing!";
                    com.xiaomi.channel.commonutils.logger.b.d(str);
                    return;
                }
                boolean zM691a = m691a(stringExtra, intent);
                av.b bVarA = a(stringExtra, intent);
                if (com.xiaomi.push.bg.b(this)) {
                    if (m706c()) {
                        av.c cVar = bVarA.f1052a;
                        if (cVar == av.c.unbind) {
                            nVar = new a(bVarA);
                        } else if (zM691a) {
                            nVar = new n(bVarA);
                        } else if (cVar == av.c.binding) {
                            str2 = String.format("the client is binding. %1$s %2$s.", bVarA.g, av.b.a(bVarA.f1057b));
                        } else {
                            if (cVar != av.c.binded) {
                                return;
                            }
                            eVar = this.f993a;
                            z = true;
                            i2 = 0;
                        }
                        c(nVar);
                        return;
                    }
                    a(true);
                    return;
                }
                eVar = this.f993a;
                z = false;
                i2 = 2;
                eVar.a(this, bVarA, z, i2, null);
                return;
            }
            str2 = "security is empty. ignore.";
            com.xiaomi.channel.commonutils.logger.b.m148a(str2);
            return;
        }
        if (az.i.equalsIgnoreCase(intent.getAction())) {
            String stringExtra2 = intent.getStringExtra(az.A);
            String stringExtra3 = intent.getStringExtra(az.s);
            String stringExtra4 = intent.getStringExtra(az.p);
            com.xiaomi.channel.commonutils.logger.b.m148a("Service called close channel chid = " + stringExtra3 + " res = " + av.b.a(stringExtra4));
            if (TextUtils.isEmpty(stringExtra3)) {
                Iterator<String> it = avVarA.m740a(stringExtra2).iterator();
                while (it.hasNext()) {
                    a(it.next(), 2);
                }
                return;
            } else if (TextUtils.isEmpty(stringExtra4)) {
                a(stringExtra3, 2);
                return;
            } else {
                a(stringExtra3, stringExtra4, 2, null, null);
                return;
            }
        }
        if (az.e.equalsIgnoreCase(intent.getAction())) {
            a(intent);
            return;
        }
        if (az.g.equalsIgnoreCase(intent.getAction())) {
            b(intent);
            return;
        }
        if (az.f.equalsIgnoreCase(intent.getAction())) {
            gc gcVarA = a(new ga(intent.getBundleExtra("ext_packet")), intent.getStringExtra(az.A), intent.getStringExtra(az.D));
            if (gcVarA == null) {
                return;
            } else {
                bgVar = new bg(this, fa.a(gcVarA, avVarA.a(gcVarA.k(), gcVarA.m()).h));
            }
        } else {
            if (!az.h.equalsIgnoreCase(intent.getAction())) {
                if (!az.k.equals(intent.getAction())) {
                    av.b bVarA2 = null;
                    if (!az.l.equals(intent.getAction())) {
                        if ("android.intent.action.SCREEN_ON".equals(intent.getAction()) || "android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                                if (m698i()) {
                                    return;
                                }
                                com.xiaomi.channel.commonutils.logger.b.m148a("exit falldown mode, activate alarm.");
                                e();
                                if (m706c() || m707d()) {
                                    return;
                                }
                                a(true);
                                return;
                            }
                            if (!"android.intent.action.SCREEN_OFF".equals(intent.getAction()) || !m698i() || !er.m428a()) {
                                return;
                            } else {
                                str3 = "enter falldown mode, stop alarm.";
                            }
                        } else if ("com.xiaomi.mipush.REGISTER_APP".equals(intent.getAction())) {
                            if (bc.a(getApplicationContext()).m747a() && bc.a(getApplicationContext()).a() == 0) {
                                str4 = "register without being provisioned. " + intent.getStringExtra("mipush_app_package");
                            } else {
                                byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                                String stringExtra5 = intent.getStringExtra("mipush_app_package");
                                boolean booleanExtra = intent.getBooleanExtra("mipush_env_chanage", false);
                                int intExtra = intent.getIntExtra("mipush_env_type", 1);
                                com.xiaomi.push.service.n.a(this).d(stringExtra5);
                                if (!booleanExtra || "com.xiaomi.xmsf".equals(getPackageName())) {
                                    a(byteArrayExtra, stringExtra5);
                                    return;
                                }
                                nVar = new cc(this, 14, intExtra, byteArrayExtra, stringExtra5);
                            }
                        } else {
                            if ("com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                String stringExtra6 = intent.getStringExtra("mipush_app_package");
                                byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                                boolean booleanExtra2 = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                                if ("com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                    com.xiaomi.push.service.n.a(this).a(stringExtra6);
                                }
                                a(stringExtra6, byteArrayExtra2, booleanExtra2);
                                return;
                            }
                            if (!bd.f19776a.equals(intent.getAction())) {
                                if (bd.f19777b.equals(intent.getAction())) {
                                    String stringExtra7 = intent.getStringExtra("data_cleared_pkg_name");
                                    if (stringExtra7 == null || TextUtils.isEmpty(stringExtra7.trim())) {
                                        return;
                                    }
                                    com.xiaomi.channel.commonutils.logger.b.m148a("clear notifications of package " + stringExtra7);
                                    ac.m710a((Context) this, stringExtra7);
                                    ak.a((Context) this, stringExtra7);
                                    return;
                                }
                                if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(intent.getAction())) {
                                    String stringExtra8 = intent.getStringExtra(az.A);
                                    int intExtra2 = intent.getIntExtra(az.B, -2);
                                    if (TextUtils.isEmpty(stringExtra8)) {
                                        return;
                                    }
                                    if (intExtra2 >= -1) {
                                        ac.a(this, stringExtra8, intExtra2);
                                        return;
                                    } else {
                                        ac.a(this, stringExtra8, intent.getStringExtra(az.F), intent.getStringExtra(az.G));
                                        return;
                                    }
                                }
                                if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(intent.getAction())) {
                                    String stringExtra9 = intent.getStringExtra(az.A);
                                    String stringExtra10 = intent.getStringExtra(az.E);
                                    if (intent.hasExtra(az.C)) {
                                        int intExtra3 = intent.getIntExtra(az.C, 0);
                                        strB = com.xiaomi.push.bl.b(stringExtra9 + intExtra3);
                                        i3 = intExtra3;
                                        z2 = false;
                                    } else {
                                        strB = com.xiaomi.push.bl.b(stringExtra9);
                                    }
                                    if (!TextUtils.isEmpty(stringExtra9) && TextUtils.equals(stringExtra10, strB)) {
                                        if (z2) {
                                            ac.m715b((Context) this, stringExtra9);
                                            return;
                                        } else {
                                            ac.b(this, stringExtra9, i3);
                                            return;
                                        }
                                    }
                                    str = "invalid notification for " + stringExtra9;
                                    com.xiaomi.channel.commonutils.logger.b.d(str);
                                    return;
                                }
                                if ("com.xiaomi.mipush.DISABLE_PUSH".equals(intent.getAction())) {
                                    String stringExtra11 = intent.getStringExtra("mipush_app_package");
                                    if (!TextUtils.isEmpty(stringExtra11)) {
                                        com.xiaomi.push.service.n.a(this).b(stringExtra11);
                                    }
                                    if ("com.xiaomi.xmsf".equals(getPackageName())) {
                                        return;
                                    }
                                    a(19, (Exception) null);
                                    e();
                                    stopSelf();
                                    return;
                                }
                                if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                    String stringExtra12 = intent.getStringExtra("mipush_app_package");
                                    byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                                    String stringExtra13 = intent.getStringExtra("mipush_app_id");
                                    String stringExtra14 = intent.getStringExtra("mipush_app_token");
                                    if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                        com.xiaomi.push.service.n.a(this).c(stringExtra12);
                                    }
                                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                        com.xiaomi.push.service.n.a(this).e(stringExtra12);
                                        com.xiaomi.push.service.n.a(this).f(stringExtra12);
                                    }
                                    if (byteArrayExtra3 == null) {
                                        com.xiaomi.push.service.p.a(this, stringExtra12, byteArrayExtra3, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
                                        return;
                                    }
                                    com.xiaomi.push.service.p.b(stringExtra12, byteArrayExtra3);
                                    a(new com.xiaomi.push.service.o(this, stringExtra12, stringExtra13, stringExtra14, byteArrayExtra3));
                                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction()) && this.f989a == null) {
                                        this.f989a = new e();
                                        registerReceiver(this.f989a, new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION));
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                                    String stringExtra15 = intent.getStringExtra("mipush_app_package");
                                    byte[] byteArrayExtra4 = intent.getByteArrayExtra("mipush_payload");
                                    hj hjVar = new hj();
                                    try {
                                        ip.a(hjVar, byteArrayExtra4);
                                        hd.a(this).a(hjVar, stringExtra15);
                                        return;
                                    } catch (iv e2) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                                        return;
                                    }
                                }
                                if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction())) {
                                    com.xiaomi.channel.commonutils.logger.b.m148a("Service called on timer");
                                    if (!m698i()) {
                                        er.a(false);
                                        if (!m694e()) {
                                            return;
                                        }
                                    } else if (!er.m428a()) {
                                        return;
                                    } else {
                                        str3 = "enter falldown mode, stop alarm";
                                    }
                                } else {
                                    if (!"com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                                        if ("com.xiaomi.mipush.thirdparty".equals(intent.getAction())) {
                                            com.xiaomi.channel.commonutils.logger.b.m148a("on thirdpart push :" + intent.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
                                            er.a(this, intent.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
                                            return;
                                        }
                                        if (ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(intent.getAction())) {
                                            d();
                                            return;
                                        }
                                        if ("action_cr_config".equals(intent.getAction())) {
                                            boolean booleanExtra3 = intent.getBooleanExtra("action_cr_event_switch", false);
                                            long longExtra = intent.getLongExtra("action_cr_event_frequency", 86400L);
                                            boolean booleanExtra4 = intent.getBooleanExtra("action_cr_perf_switch", false);
                                            long longExtra2 = intent.getLongExtra("action_cr_perf_frequency", 86400L);
                                            boolean booleanExtra5 = intent.getBooleanExtra("action_cr_event_en", true);
                                            long longExtra3 = intent.getLongExtra("action_cr_max_file_size", 1048576L);
                                            Config configBuild = Config.getBuilder().setEventUploadSwitchOpen(booleanExtra3).setEventUploadFrequency(longExtra).setPerfUploadSwitchOpen(booleanExtra4).setPerfUploadFrequency(longExtra2).setAESKey(com.xiaomi.push.bq.a(getApplicationContext())).setEventEncrypted(booleanExtra5).setMaxFileLength(longExtra3).build(getApplicationContext());
                                            if ("com.xiaomi.xmsf".equals(getPackageName()) || longExtra <= 0 || longExtra2 <= 0 || longExtra3 <= 0) {
                                                return;
                                            }
                                            ek.a(getApplicationContext(), configBuild);
                                            return;
                                        }
                                        if (!"action_help_ping".equals(intent.getAction())) {
                                            if ("action_aw_app_logic".equals(intent.getAction())) {
                                                d(intent);
                                                return;
                                            }
                                            return;
                                        }
                                        boolean booleanExtra6 = intent.getBooleanExtra("extra_help_ping_switch", false);
                                        int intExtra4 = intent.getIntExtra("extra_help_ping_frequency", 0);
                                        if (intExtra4 >= 0 && intExtra4 < 30) {
                                            com.xiaomi.channel.commonutils.logger.b.c("aw_ping: frquency need > 30s.");
                                            intExtra4 = 30;
                                        }
                                        boolean z3 = intExtra4 >= 0 ? booleanExtra6 : false;
                                        com.xiaomi.channel.commonutils.logger.b.m148a("aw_ping: receive a aw_ping message. switch: " + z3 + " frequency: " + intExtra4);
                                        if (!z3 || intExtra4 <= 0 || "com.xiaomi.xmsf".equals(getPackageName())) {
                                            return;
                                        }
                                        a(intent, intExtra4);
                                        return;
                                    }
                                    com.xiaomi.channel.commonutils.logger.b.m148a("Service called on check alive.");
                                    if (!m694e()) {
                                        return;
                                    }
                                }
                                b(false);
                                return;
                            }
                            String stringExtra16 = intent.getStringExtra("uninstall_pkg_name");
                            if (stringExtra16 == null || TextUtils.isEmpty(stringExtra16.trim())) {
                                return;
                            }
                            try {
                                getPackageManager().getPackageInfo(stringExtra16, 0);
                                z2 = false;
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                            if (!"com.xiaomi.channel".equals(stringExtra16) || av.a().m739a("1").isEmpty() || !z2) {
                                SharedPreferences sharedPreferences = getSharedPreferences("pref_registered_pkg_names", 0);
                                String string = sharedPreferences.getString(stringExtra16, null);
                                if (TextUtils.isEmpty(string) || !z2) {
                                    return;
                                }
                                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                editorEdit.remove(stringExtra16);
                                editorEdit.commit();
                                if (ac.m716b((Context) this, stringExtra16)) {
                                    ac.m715b((Context) this, stringExtra16);
                                }
                                ac.m710a((Context) this, stringExtra16);
                                if (!m706c() || string == null) {
                                    return;
                                }
                                try {
                                    y.a(this, y.a(stringExtra16, string));
                                    com.xiaomi.channel.commonutils.logger.b.m148a("uninstall " + stringExtra16 + " msg sent");
                                    return;
                                } catch (fw e3) {
                                    com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e3.getMessage());
                                    a(10, e3);
                                    return;
                                }
                            }
                            a("1", 0);
                            str4 = "close the miliao channel as the app is uninstalled.";
                        }
                        com.xiaomi.channel.commonutils.logger.b.m148a(str3);
                        er.a();
                        return;
                    }
                    String stringExtra17 = intent.getStringExtra(az.A);
                    List<String> listM740a = avVarA.m740a(stringExtra17);
                    if (!listM740a.isEmpty()) {
                        String stringExtra18 = intent.getStringExtra(az.s);
                        String stringExtra19 = intent.getStringExtra(az.p);
                        if (TextUtils.isEmpty(stringExtra18)) {
                            stringExtra18 = listM740a.get(0);
                        }
                        if (TextUtils.isEmpty(stringExtra19)) {
                            Collection<av.b> collectionM739a = avVarA.m739a(stringExtra18);
                            if (collectionM739a != null && !collectionM739a.isEmpty()) {
                                bVarA2 = collectionM739a.iterator().next();
                            }
                        } else {
                            bVarA2 = avVarA.a(stringExtra18, stringExtra19);
                        }
                        if (bVarA2 != null) {
                            if (intent.hasExtra(az.y)) {
                                bVarA2.e = intent.getStringExtra(az.y);
                            }
                            if (intent.hasExtra(az.z)) {
                                bVarA2.f = intent.getStringExtra(az.z);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    str4 = "open channel should be called first before update info, pkg=" + stringExtra17;
                    com.xiaomi.channel.commonutils.logger.b.m148a(str4);
                    return;
                }
                String stringExtra20 = intent.getStringExtra(az.s);
                String stringExtra21 = intent.getStringExtra(az.p);
                if (stringExtra20 == null) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.m148a("request reset connection from chid = " + stringExtra20);
                av.b bVarA3 = av.a().a(stringExtra20, stringExtra21);
                if (bVarA3 == null || !bVarA3.h.equals(intent.getStringExtra(az.w)) || bVarA3.f1052a != av.c.binded) {
                    return;
                }
                fl flVarM699a = m699a();
                if (flVarM699a != null && flVarM699a.a(System.currentTimeMillis() - 15000)) {
                    return;
                } else {
                    nVar = new o();
                }
                c(nVar);
                return;
            }
            gc gcVarA2 = a(new ge(intent.getBundleExtra("ext_packet")), intent.getStringExtra(az.A), intent.getStringExtra(az.D));
            if (gcVarA2 == null) {
                return;
            } else {
                bgVar = new bg(this, fa.a(gcVarA2, avVarA.a(gcVarA2.k(), gcVarA2.m()).h));
            }
        }
        c(bgVar);
    }

    private void c(i iVar) {
        this.f994a.a(iVar);
    }

    private void c(boolean z) {
        try {
            if (com.xiaomi.push.t.m777a()) {
                if (!z) {
                    sendBroadcast(new Intent("miui.intent.action.NETWORK_BLOCKED"));
                    return;
                }
                sendBroadcast(new Intent("miui.intent.action.NETWORK_CONNECTED"));
                for (ai aiVar : (ai[]) this.f998a.toArray(new ai[0])) {
                    aiVar.mo757a();
                }
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    private void d() {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("network changed,");
            sb.append("[type: " + activeNetworkInfo.getTypeName() + "[" + activeNetworkInfo.getSubtypeName() + "], state: " + activeNetworkInfo.getState() + HXBridgeUtil.SPLIT_MARK + activeNetworkInfo.getDetailedState());
            com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
            NetworkInfo.State state = activeNetworkInfo.getState();
            if (state == NetworkInfo.State.SUSPENDED || state == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            com.xiaomi.channel.commonutils.logger.b.m148a("network changed, no active network");
        }
        if (gx.a() != null) {
            gx.a().m500a();
        }
        gq.m497a((Context) this);
        this.f985a.d();
        if (com.xiaomi.push.bg.b(this)) {
            if (m706c() && m694e()) {
                b(false);
            }
            if (!m706c() && !m707d()) {
                this.f994a.a(1);
                a(new d());
            }
            db.a(this).a();
        } else {
            a(new f(2, null));
        }
        e();
    }

    private void d(Intent intent) {
        int i2;
        try {
            ea.a(getApplicationContext()).a(new bb());
            String stringExtra = intent.getStringExtra("mipush_app_package");
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra == null) {
                return;
            }
            ie ieVar = new ie();
            ip.a(ieVar, byteArrayExtra);
            String strB = ieVar.b();
            Map<String, String> mapM604a = ieVar.m604a();
            if (mapM604a != null) {
                String str = mapM604a.get("extra_help_aw_info");
                String str2 = mapM604a.get("extra_aw_app_online_cmd");
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    i2 = Integer.parseInt(str2);
                } catch (NumberFormatException unused) {
                    i2 = 0;
                }
                if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(strB) || TextUtils.isEmpty(str)) {
                    return;
                }
                ea.a(getApplicationContext()).a(this, str, i2, stringExtra, strB);
            }
        } catch (iv e2) {
            com.xiaomi.channel.commonutils.logger.b.d("aw_logic: translate fail. " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!m702a()) {
            er.a();
        } else {
            if (er.m428a()) {
                return;
            }
            er.a(true);
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m694e() {
        if (System.currentTimeMillis() - this.f982a < 30000) {
            return false;
        }
        return com.xiaomi.push.bg.d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        String str;
        fl flVar = this.f986a;
        if (flVar == null || !flVar.m461b()) {
            fl flVar2 = this.f986a;
            if (flVar2 == null || !flVar2.m462c()) {
                this.f987a.b(com.xiaomi.push.bg.m251a((Context) this));
                g();
                if (this.f986a == null) {
                    av.a().a(this);
                    c(false);
                    return;
                }
                return;
            }
            str = "try to connect while is connected.";
        } else {
            str = "try to connect while connecting.";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m695f() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.Secure.getInt(getContentResolver(), "EXTREME_POWER_MODE_ENABLE", 0) == 1;
    }

    private void g() {
        try {
            this.f985a.a(this.f988a, new bu(this));
            this.f985a.e();
            this.f986a = this.f985a;
        } catch (fw e2) {
            com.xiaomi.channel.commonutils.logger.b.a("fail to create Slim connection", e2);
            this.f985a.b(3, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g, reason: collision with other method in class */
    public boolean m696g() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) == 1;
    }

    private void h() {
    }

    /* JADX INFO: renamed from: h, reason: collision with other method in class */
    private boolean m697h() {
        return "com.xiaomi.xmsf".equals(getPackageName()) || !com.xiaomi.push.service.n.a(this).m772b(getPackageName());
    }

    private void i() {
        synchronized (this.f997a) {
            this.f997a.clear();
        }
    }

    /* JADX INFO: renamed from: i, reason: collision with other method in class */
    private boolean m698i() {
        return getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && j() && !com.xiaomi.push.i.m578b((Context) this) && !com.xiaomi.push.i.m575a(getApplicationContext());
    }

    private boolean j() {
        int iIntValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i2 = this.f19705a;
        int i3 = this.f19706b;
        if (i2 > i3) {
            if (iIntValue >= i2 || iIntValue < i3) {
                return true;
            }
        } else if (i2 < i3 && iIntValue >= i2 && iIntValue < i3) {
            return true;
        }
        return false;
    }

    private boolean k() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return aq.a(this).a(hk.ForegroundServiceSwitch.a(), false);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public fl m699a() {
        return this.f986a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public com.xiaomi.push.service.e m700a() {
        return new com.xiaomi.push.service.e();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m701a() {
        if (System.currentTimeMillis() - this.f982a >= fr.a() && com.xiaomi.push.bg.d(this)) {
            b(true);
        }
    }

    public void a(int i2) {
        this.f994a.a(i2);
    }

    public void a(int i2, Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        fl flVar = this.f986a;
        sb.append(flVar == null ? null : Integer.valueOf(flVar.hashCode()));
        com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
        fl flVar2 = this.f986a;
        if (flVar2 != null) {
            flVar2.b(i2, exc);
            this.f986a = null;
        }
        a(7);
        a(4);
        av.a().a(this, i2);
    }

    public void a(fa faVar) throws fw {
        fl flVar = this.f986a;
        if (flVar == null) {
            throw new fw("try send msg while connection is null.");
        }
        flVar.b(faVar);
    }

    @Override // com.xiaomi.push.fo
    public void a(fl flVar) {
        com.xiaomi.channel.commonutils.logger.b.c("begin to connect...");
        gx.a().a(flVar);
    }

    @Override // com.xiaomi.push.fo
    public void a(fl flVar, int i2, Exception exc) {
        gx.a().a(flVar, i2, exc);
        if (m698i()) {
            return;
        }
        a(false);
    }

    @Override // com.xiaomi.push.fo
    public void a(fl flVar, Exception exc) {
        gx.a().a(flVar, exc);
        c(false);
        if (m698i()) {
            return;
        }
        a(false);
    }

    public void a(i iVar) {
        a(iVar, 0L);
    }

    public void a(i iVar, long j2) {
        try {
            this.f994a.a(iVar, j2);
        } catch (IllegalStateException e2) {
            com.xiaomi.channel.commonutils.logger.b.m148a("can't execute job err = " + e2.getMessage());
        }
    }

    public void a(l lVar) {
        synchronized (this.f997a) {
            this.f997a.add(lVar);
        }
    }

    public void a(av.b bVar) {
        if (bVar != null) {
            long jA = bVar.a();
            com.xiaomi.channel.commonutils.logger.b.m148a("schedule rebind job in " + (jA / 1000));
            a(new a(bVar), jA);
        }
    }

    public void a(String str, String str2, int i2, String str3, String str4) {
        av.b bVarA = av.a().a(str, str2);
        if (bVarA != null) {
            a(new q(bVarA, i2, str4, str3));
        }
        av.a().m743a(str, str2);
    }

    void a(String str, byte[] bArr, boolean z) {
        Collection<av.b> collectionM739a = av.a().m739a("5");
        if (collectionM739a.isEmpty()) {
            if (!z) {
                return;
            }
        } else if (collectionM739a.iterator().next().f1052a == av.c.binded) {
            a(new bs(this, 4, str, bArr));
            return;
        } else if (!z) {
            return;
        }
        com.xiaomi.push.service.p.b(str, bArr);
    }

    public void a(boolean z) {
        this.f992a.a(z);
    }

    public void a(byte[] bArr, String str) {
        if (bArr == null) {
            com.xiaomi.push.service.p.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
            com.xiaomi.channel.commonutils.logger.b.m148a("register request without payload");
            return;
        }
        ib ibVar = new ib();
        try {
            ip.a(ibVar, bArr);
            if (ibVar.f774a == hf.Registration) {
                Cif cif = new Cif();
                try {
                    ip.a(cif, ibVar.m594a());
                    com.xiaomi.push.service.p.a(ibVar.b(), bArr);
                    a(new com.xiaomi.push.service.o(this, ibVar.b(), cif.b(), cif.c(), bArr));
                    el.a(getApplicationContext()).a(ibVar.b(), "E100003", cif.a(), 6002, null);
                } catch (iv e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("app register error. " + e2);
                    com.xiaomi.push.service.p.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data action error.");
                }
            } else {
                com.xiaomi.push.service.p.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " registration action required.");
                com.xiaomi.channel.commonutils.logger.b.m148a("register request with invalid payload");
            }
        } catch (iv e3) {
            com.xiaomi.channel.commonutils.logger.b.d("app register fail. " + e3);
            com.xiaomi.push.service.p.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data container error.");
        }
    }

    public void a(fa[] faVarArr) throws fw {
        fl flVar = this.f986a;
        if (flVar == null) {
            throw new fw("try send msg while connection is null.");
        }
        flVar.a(faVarArr);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m702a() {
        boolean zB = com.xiaomi.push.bg.b(this);
        boolean z = av.a().m737a() > 0;
        boolean z2 = !m705b();
        boolean zM697h = m697h();
        boolean z3 = !m696g();
        boolean z4 = !m695f();
        boolean z5 = zB && z && z2 && zM697h && z3 && z4;
        if (!z5) {
            com.xiaomi.channel.commonutils.logger.b.e(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;!eps=%s", Boolean.valueOf(zB), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(zM697h), Boolean.valueOf(z3), Boolean.valueOf(z4)));
        }
        return z5;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m703a(int i2) {
        return this.f994a.m760a(i2);
    }

    public com.xiaomi.push.service.e b() {
        return this.f993a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    void m704b() {
        Iterator it = new ArrayList(this.f997a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).mo508a();
        }
    }

    @Override // com.xiaomi.push.fo
    public void b(fl flVar) {
        gx.a().b(flVar);
        c(true);
        this.f992a.m749a();
        if (!er.m428a() && !m698i()) {
            com.xiaomi.channel.commonutils.logger.b.m148a("reconnection successful, reactivate alarm.");
            er.a(true);
        }
        Iterator<av.b> it = av.a().m738a().iterator();
        while (it.hasNext()) {
            a(new a(it.next()));
        }
    }

    public void b(i iVar) {
        this.f994a.a(iVar.f19815a, iVar);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m705b() {
        try {
            Class<?> clsA = com.xiaomi.push.t.a(this, "miui.os.Build");
            Field field = clsA.getField("IS_CM_CUSTOMIZATION_TEST");
            Field field2 = clsA.getField("IS_CU_CUSTOMIZATION_TEST");
            Field field3 = clsA.getField("IS_CT_CUSTOMIZATION_TEST");
            if (!field.getBoolean(null) && !field2.getBoolean(null)) {
                if (!field3.getBoolean(null)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m706c() {
        fl flVar = this.f986a;
        return flVar != null && flVar.m462c();
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m707d() {
        fl flVar = this.f986a;
        return flVar != null && flVar.m461b();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f984a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        String[] strArrSplit;
        super.onCreate();
        com.xiaomi.channel.commonutils.logger.b.a(getApplicationContext());
        com.xiaomi.push.t.m776a((Context) this);
        com.xiaomi.push.service.l lVarA = com.xiaomi.push.service.m.a((Context) this);
        if (lVarA != null) {
            com.xiaomi.push.ab.a(lVarA.f19827a);
        }
        this.f984a = new Messenger(new bv(this));
        ba.a(this);
        bw bwVar = new bw(this, null, 5222, "xiaomi.com", null);
        this.f987a = bwVar;
        bwVar.a(true);
        this.f985a = new fh(this, this.f987a);
        this.f993a = m700a();
        er.a(this);
        this.f985a.a(this);
        this.f991a = new au(this);
        this.f992a = new bf(this);
        new com.xiaomi.push.service.f().a();
        gx.m501a().a(this);
        this.f994a = new com.xiaomi.push.service.h("Connection Controller Thread");
        av avVarA = av.a();
        avVarA.b();
        avVarA.a(new bx(this));
        if (k()) {
            h();
        }
        hd.a(this).a(new com.xiaomi.push.service.j(this), "UPLOADER_PUSH_CHANNEL");
        a(new ha(this));
        a(new g());
        this.f998a.add(bk.a(this));
        if (m697h()) {
            this.f989a = new e();
            registerReceiver(this.f989a, new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION));
        }
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            Uri uriFor = Settings.Secure.getUriFor("EXTREME_POWER_MODE_ENABLE");
            if (uriFor != null) {
                this.f983a = new by(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor, false, this.f983a);
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.m148a("register observer err:" + th.getMessage());
                }
            }
            Uri uriFor2 = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor2 != null) {
                this.f999b = new bz(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor2, false, this.f999b);
                } catch (Throwable th2) {
                    com.xiaomi.channel.commonutils.logger.b.d("register super-power-mode observer err:" + th2.getMessage());
                }
            }
            int[] iArrM692a = m692a();
            if (iArrM692a != null) {
                this.f990a = new p();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                registerReceiver(this.f990a, intentFilter);
                this.f19705a = iArrM692a[0];
                this.f19706b = iArrM692a[1];
                com.xiaomi.channel.commonutils.logger.b.m148a("falldown initialized: " + this.f19705a + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f19706b);
            }
        }
        String str = "";
        if (lVarA != null) {
            try {
                if (!TextUtils.isEmpty(lVarA.f1105a) && (strArrSplit = lVarA.f1105a.split("@")) != null && strArrSplit.length > 0) {
                    str = strArrSplit[0];
                }
            } catch (Exception unused) {
            }
        }
        com.xiaomi.channel.commonutils.logger.b.e("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", uuid=" + str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        e eVar = this.f989a;
        if (eVar != null) {
            a(eVar);
            this.f989a = null;
        }
        p pVar = this.f990a;
        if (pVar != null) {
            a(pVar);
            this.f990a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f983a != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f983a);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m148a("unregister observer err:" + th.getMessage());
            }
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f999b != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f999b);
            } catch (Throwable th2) {
                com.xiaomi.channel.commonutils.logger.b.d("unregister super-power-mode err:" + th2.getMessage());
            }
        }
        this.f998a.clear();
        this.f994a.m761b();
        a(new bt(this, 2));
        a(new j());
        av.a().b();
        av.a().a(this, 15);
        av.a().m741a();
        this.f985a.b(this);
        bi.a().m755a();
        er.a();
        i();
        super.onDestroy();
        com.xiaomi.channel.commonutils.logger.b.m148a("Service destroyed");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i2) {
        h hVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            com.xiaomi.channel.commonutils.logger.b.d("onStart() with intent NULL");
        } else {
            com.xiaomi.channel.commonutils.logger.b.m148a(String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), intent.getStringExtra(az.s), intent.getStringExtra(az.A), intent.getStringExtra("mipush_app_package")));
        }
        if (intent != null && intent.getAction() != null) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f994a.m759a()) {
                    com.xiaomi.channel.commonutils.logger.b.d("ERROR, the job controller is blocked.");
                    av.a().a(this, 14);
                    stopSelf();
                } else {
                    hVar = new h(intent);
                    a(hVar);
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                hVar = new h(intent);
                a(hVar);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 50) {
            com.xiaomi.channel.commonutils.logger.b.c("[Prefs] spend " + jCurrentTimeMillis2 + " ms, too more times.");
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        onStart(intent, i3);
        return 1;
    }
}
