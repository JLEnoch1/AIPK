package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static av f19755a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, HashMap<String, b>> f1045a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f1044a = new ArrayList();

    public interface a {
        void a();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Context f1046a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Messenger f1048a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService f1050a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public e f1053a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f1054a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f1056a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f1057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f19758c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        c f1052a = c.unbind;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19756a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<a> f1055a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f19757b = null;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f1058b = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService.b f1049a = new XMPushService.b(this);

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        IBinder.DeathRecipient f1047a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final C0665b f1051a = new C0665b();

        public interface a {
            void a(c cVar, c cVar2, int i);
        }

        /* JADX INFO: renamed from: com.xiaomi.push.service.av$b$b, reason: collision with other inner class name */
        class C0665b extends XMPushService.i {

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            String f1059a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f19760b;

            /* JADX INFO: renamed from: b, reason: collision with other field name */
            String f1060b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f19761c;

            public C0665b() {
                super(0);
            }

            public XMPushService.i a(int i, int i2, String str, String str2) {
                this.f19760b = i;
                this.f19761c = i2;
                this.f1060b = str2;
                this.f1059a = str;
                return this;
            }

            @Override // com.xiaomi.push.service.XMPushService.i
            public String a() {
                return "notify job";
            }

            @Override // com.xiaomi.push.service.XMPushService.i
            /* JADX INFO: renamed from: a */
            public void mo469a() {
                if (b.this.a(this.f19760b, this.f19761c, this.f1060b)) {
                    b.this.a(this.f19760b, this.f19761c, this.f1059a, this.f1060b);
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.b(" ignore notify client :" + b.this.g);
            }
        }

        class c implements IBinder.DeathRecipient {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Messenger f19762a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            final b f1061a;

            c(b bVar, Messenger messenger) {
                this.f1061a = bVar;
                this.f19762a = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                com.xiaomi.channel.commonutils.logger.b.b("peer died, chid = " + this.f1061a.g);
                b.this.f1050a.a(new ax(this, 0), 0L);
                if ("9".equals(this.f1061a.g) && "com.xiaomi.xmsf".equals(b.this.f1050a.getPackageName())) {
                    b.this.f1050a.a(new ay(this, 0), 60000L);
                }
            }
        }

        public b() {
        }

        public b(XMPushService xMPushService) {
            this.f1050a = xMPushService;
            a(new aw(this));
        }

        public static String a(String str) {
            int iLastIndexOf;
            return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(HXBridgeUtil.SPLIT_MARK)) == -1) ? "" : str.substring(iLastIndexOf + 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, int i2, String str, String str2) {
            c cVar = this.f1052a;
            this.f19757b = cVar;
            if (i == 2) {
                this.f1053a.a(this.f1046a, this, i2);
                return;
            }
            if (i == 3) {
                this.f1053a.a(this.f1046a, this, str2, str);
                return;
            }
            if (i == 1) {
                boolean z = cVar == c.binded;
                if (!z && "wait".equals(str2)) {
                    this.f19756a++;
                } else if (z) {
                    this.f19756a = 0;
                    if (this.f1048a != null) {
                        try {
                            this.f1048a.send(Message.obtain(null, 16, this.f1050a.f984a));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f1053a.a(this.f1050a, this, z, i2, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i, int i2, String str) {
            boolean z;
            StringBuilder sb;
            String str2;
            c cVar = this.f19757b;
            if (cVar == null || !(z = this.f1058b)) {
                return true;
            }
            if (cVar == this.f1052a) {
                sb = new StringBuilder();
                str2 = " status recovered, don't notify client:";
            } else {
                if (this.f1048a != null && z) {
                    com.xiaomi.channel.commonutils.logger.b.b("Peer alive notify status to client:" + this.g);
                    return true;
                }
                sb = new StringBuilder();
                str2 = "peer died, ignore notify ";
            }
            sb.append(str2);
            sb.append(this.g);
            com.xiaomi.channel.commonutils.logger.b.b(sb.toString());
            return false;
        }

        private boolean b(int i, int i2, String str) {
            if (i == 1) {
                return (this.f1052a == c.binded || !this.f1050a.m706c() || i2 == 21 || (i2 == 7 && "wait".equals(str))) ? false : true;
            }
            if (i == 2) {
                return this.f1050a.m706c();
            }
            if (i != 3) {
                return false;
            }
            return !"wait".equals(str);
        }

        public long a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((long) ((this.f19756a + 1) * 15))) * 1000;
        }

        public String a(int i) {
            return i != 1 ? i != 2 ? i != 3 ? "unknown" : "KICK" : "CLOSE" : "OPEN";
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        void m745a() {
            try {
                Messenger messenger = this.f1048a;
                if (messenger != null && this.f1047a != null) {
                    messenger.getBinder().unlinkToDeath(this.f1047a, 0);
                }
            } catch (Exception unused) {
            }
            this.f19757b = null;
        }

        void a(Messenger messenger) {
            m745a();
            try {
                if (messenger != null) {
                    this.f1048a = messenger;
                    this.f1058b = true;
                    this.f1047a = new c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f1047a, 0);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.b("peer linked with old sdk chid = " + this.g);
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.b("peer linkToDeath err: " + e.getMessage());
                this.f1048a = null;
                this.f1058b = false;
            }
        }

        public void a(a aVar) {
            synchronized (this.f1055a) {
                this.f1055a.add(aVar);
            }
        }

        public void a(c cVar, int i, int i2, String str, String str2) {
            boolean z;
            synchronized (this.f1055a) {
                Iterator<a> it = this.f1055a.iterator();
                while (it.hasNext()) {
                    it.next().a(this.f1052a, cVar, i2);
                }
            }
            c cVar2 = this.f1052a;
            int i3 = 0;
            if (cVar2 != cVar) {
                com.xiaomi.channel.commonutils.logger.b.m148a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, a(i), az.a(i2), str, str2, this.g));
                this.f1052a = cVar;
            }
            if (this.f1053a == null) {
                com.xiaomi.channel.commonutils.logger.b.d("status changed while the client dispatcher is missing");
                return;
            }
            if (cVar == c.binding) {
                return;
            }
            if (this.f19757b != null && (z = this.f1058b)) {
                i3 = (this.f1048a == null || !z) ? 10100 : 1000;
            }
            this.f1050a.b(this.f1051a);
            if (b(i, i2, str2)) {
                a(i, i2, str, str2);
            } else {
                this.f1050a.a(this.f1051a.a(i, i2, str, str2), i3);
            }
        }

        public void b(a aVar) {
            synchronized (this.f1055a) {
                this.f1055a.remove(aVar);
            }
        }
    }

    public enum c {
        unbind,
        binding,
        binded
    }

    private av() {
    }

    public static synchronized av a() {
        if (f19755a == null) {
            f19755a = new av();
        }
        return f19755a;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("@");
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized int m737a() {
        return this.f1045a.size();
    }

    public synchronized b a(String str, String str2) {
        HashMap<String, b> map = this.f1045a.get(str);
        if (map == null) {
            return null;
        }
        return map.get(a(str2));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<b> m738a() {
        ArrayList<b> arrayList;
        arrayList = new ArrayList<>();
        Iterator<HashMap<String, b>> it = this.f1045a.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Collection<b> m739a(String str) {
        if (this.f1045a.containsKey(str)) {
            return ((HashMap) this.f1045a.get(str).clone()).values();
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized List<String> m740a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<HashMap<String, b>> it = this.f1045a.values().iterator();
        while (it.hasNext()) {
            for (b bVar : it.next().values()) {
                if (str.equals(bVar.f1054a)) {
                    arrayList.add(bVar.g);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m741a() {
        Iterator<b> it = m738a().iterator();
        while (it.hasNext()) {
            it.next().m745a();
        }
        this.f1045a.clear();
    }

    public synchronized void a(Context context) {
        Iterator<HashMap<String, b>> it = this.f1045a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    public synchronized void a(Context context, int i) {
        Iterator<HashMap<String, b>> it = this.f1045a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }

    public synchronized void a(a aVar) {
        this.f1044a.add(aVar);
    }

    public synchronized void a(b bVar) {
        HashMap<String, b> map = this.f1045a.get(bVar.g);
        if (map == null) {
            map = new HashMap<>();
            this.f1045a.put(bVar.g, map);
        }
        map.put(a(bVar.f1057b), bVar);
        Iterator<a> it = this.f1044a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m742a(String str) {
        HashMap<String, b> map = this.f1045a.get(str);
        if (map != null) {
            Iterator<b> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().m745a();
            }
            map.clear();
            this.f1045a.remove(str);
        }
        Iterator<a> it2 = this.f1044a.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m743a(String str, String str2) {
        HashMap<String, b> map = this.f1045a.get(str);
        if (map != null) {
            b bVar = map.get(a(str2));
            if (bVar != null) {
                bVar.m745a();
            }
            map.remove(a(str2));
            if (map.isEmpty()) {
                this.f1045a.remove(str);
            }
        }
        Iterator<a> it = this.f1044a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public synchronized void b() {
        this.f1044a.clear();
    }
}
