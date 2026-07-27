package com.netease.nimlib.l.a;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.netease.nimlib.l.a.d;
import com.netease.nimlib.l.a.e;
import com.netease.nimlib.l.a.f;
import com.netease.nimlib.l.a.g;
import com.netease.nimlib.l.a.h;
import com.netease.nimlib.l.a.i;
import com.netease.nimlib.l.a.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final o f15301a;

    public static class a extends h.a {
        public static final h.a.InterfaceC0552a e = new h.a.InterfaceC0552a() { // from class: com.netease.nimlib.l.a.c.a.1
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f15302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f15304c;
        public PendingIntent d;
        private final com.netease.nimlib.l.a.k[] f;
        private final com.netease.nimlib.l.a.k[] g;
        private boolean h;

        @Override // com.netease.nimlib.l.a.h.a
        public int a() {
            return this.f15303b;
        }

        @Override // com.netease.nimlib.l.a.h.a
        public CharSequence b() {
            return this.f15304c;
        }

        @Override // com.netease.nimlib.l.a.h.a
        public PendingIntent c() {
            return this.d;
        }

        @Override // com.netease.nimlib.l.a.h.a
        public Bundle d() {
            return this.f15302a;
        }

        @Override // com.netease.nimlib.l.a.h.a
        public boolean e() {
            return this.h;
        }

        @Override // com.netease.nimlib.l.a.h.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public com.netease.nimlib.l.a.k[] i() {
            return this.f;
        }

        @Override // com.netease.nimlib.l.a.h.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public com.netease.nimlib.l.a.k[] h() {
            return this.g;
        }
    }

    public static class b extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Bitmap f15305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Bitmap f15306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f15307c;
    }

    /* JADX INFO: renamed from: com.netease.nimlib.l.a.c$c, reason: collision with other inner class name */
    public static class C0551c extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f15308a;
    }

    public static class d {
        Bundle A;
        int B;
        int C;
        Notification D;
        RemoteViews E;
        RemoteViews F;
        RemoteViews G;
        String H;
        int I;
        String J;
        long K;
        public Notification L;
        public ArrayList<String> M;
        private int N;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f15309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f15310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f15311c;
        PendingIntent d;
        PendingIntent e;
        RemoteViews f;
        public Bitmap g;
        public CharSequence h;
        public int i;
        int j;
        boolean k;
        public boolean l;
        public p m;
        public CharSequence n;
        public CharSequence[] o;
        int p;
        int q;
        boolean r;
        String s;
        boolean t;
        String u;
        public ArrayList<a> v;
        boolean w;
        boolean x;
        boolean y;
        String z;

        public d(Context context, String str) {
            this.k = true;
            this.v = new ArrayList<>();
            this.w = false;
            this.B = 0;
            this.C = 0;
            this.I = 0;
            this.N = 0;
            Notification notification = new Notification();
            this.L = notification;
            this.f15309a = context;
            this.H = str;
            notification.when = System.currentTimeMillis();
            this.L.audioStreamType = -1;
            this.j = 0;
            this.M = new ArrayList<>();
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, BmLocated.HALF_LEFT_TOP) : charSequence;
        }

        public d b(CharSequence charSequence) {
            this.f15311c = d(charSequence);
            return this;
        }

        public d c(CharSequence charSequence) {
            this.L.tickerText = d(charSequence);
            return this;
        }

        public d a(long j) {
            this.L.when = j;
            return this;
        }

        public d b(int i) {
            Notification notification = this.L;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public d c(int i) {
            this.B = i;
            return this;
        }

        public d a(int i) {
            this.L.icon = i;
            return this;
        }

        protected CharSequence c() {
            return this.f15311c;
        }

        protected CharSequence d() {
            return this.f15310b;
        }

        public d a(CharSequence charSequence) {
            this.f15310b = d(charSequence);
            return this;
        }

        protected e b() {
            return new e();
        }

        public d a(PendingIntent pendingIntent) {
            this.d = pendingIntent;
            return this;
        }

        public d a(Bitmap bitmap) {
            this.g = bitmap;
            return this;
        }

        public d a(Uri uri) {
            Notification notification = this.L;
            notification.sound = uri;
            notification.audioStreamType = -1;
            return this;
        }

        public d a(int i, int i2, int i3) {
            Notification notification = this.L;
            notification.ledARGB = i;
            notification.ledOnMS = i2;
            notification.ledOffMS = i3;
            notification.flags = ((i2 == 0 || i3 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public d a(boolean z) {
            a(16, z);
            return this;
        }

        public d a(String str) {
            this.z = str;
            return this;
        }

        private void a(int i, boolean z) {
            if (z) {
                Notification notification = this.L;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.L;
                notification2.flags = (~i) & notification2.flags;
            }
        }

        @Deprecated
        public d(Context context) {
            this(context, null);
        }

        public Notification a() {
            return c.f15301a.a(this, b());
        }
    }

    protected static class e {
        protected e() {
        }

        public Notification a(d dVar, com.netease.nimlib.l.a.b bVar) {
            Notification notificationB = bVar.b();
            RemoteViews remoteViews = dVar.E;
            if (remoteViews != null) {
                notificationB.contentView = remoteViews;
            }
            return notificationB;
        }
    }

    public static class f extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<CharSequence> f15312a = new ArrayList<>();
    }

    public static class g extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f15313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f15314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<a> f15315c = new ArrayList();

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CharSequence f15316a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f15317b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final CharSequence f15318c;
            private Bundle d;
            private String e;
            private Uri f;

            private Bundle f() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f15316a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f15317b);
                CharSequence charSequence2 = this.f15318c;
                if (charSequence2 != null) {
                    bundle.putCharSequence("sender", charSequence2);
                }
                String str = this.e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            public CharSequence a() {
                return this.f15316a;
            }

            public long b() {
                return this.f15317b;
            }

            public CharSequence c() {
                return this.f15318c;
            }

            public String d() {
                return this.e;
            }

            public Uri e() {
                return this.f;
            }

            static Bundle[] a(List<a> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bundleArr[i] = list.get(i).f();
                }
                return bundleArr;
            }
        }

        g() {
        }

        @Override // com.netease.nimlib.l.a.c.p
        public void a(Bundle bundle) {
            super.a(bundle);
            CharSequence charSequence = this.f15313a;
            if (charSequence != null) {
                bundle.putCharSequence(NotificationCompat.EXTRA_SELF_DISPLAY_NAME, charSequence);
            }
            CharSequence charSequence2 = this.f15314b;
            if (charSequence2 != null) {
                bundle.putCharSequence(NotificationCompat.EXTRA_CONVERSATION_TITLE, charSequence2);
            }
            if (this.f15315c.isEmpty()) {
                return;
            }
            bundle.putParcelableArray(NotificationCompat.EXTRA_MESSAGES, a.a(this.f15315c));
        }
    }

    static class h extends n {
        h() {
        }

        @Override // com.netease.nimlib.l.a.c.n, com.netease.nimlib.l.a.c.o
        public Notification a(d dVar, e eVar) {
            Bundle bundleA;
            i.a aVar = new i.a(dVar.f15309a, dVar.L, dVar.d(), dVar.c(), dVar.h, dVar.f, dVar.i, dVar.d, dVar.e, dVar.g, dVar.p, dVar.q, dVar.r, dVar.l, dVar.j, dVar.n, dVar.w, dVar.A, dVar.s, dVar.t, dVar.u, dVar.E, dVar.F);
            c.a(aVar, dVar.v);
            c.a(aVar, dVar.m);
            Notification notificationA = eVar.a(dVar, aVar);
            if (dVar.m != null && (bundleA = c.a(notificationA)) != null) {
                dVar.m.a(bundleA);
            }
            return notificationA;
        }
    }

    static class i extends h {
        i() {
        }

        @Override // com.netease.nimlib.l.a.c.h, com.netease.nimlib.l.a.c.n, com.netease.nimlib.l.a.c.o
        public Notification a(d dVar, e eVar) {
            j.a aVar = new j.a(dVar.f15309a, dVar.L, dVar.d(), dVar.c(), dVar.h, dVar.f, dVar.i, dVar.d, dVar.e, dVar.g, dVar.p, dVar.q, dVar.r, dVar.k, dVar.l, dVar.j, dVar.n, dVar.w, dVar.M, dVar.A, dVar.s, dVar.t, dVar.u, dVar.E, dVar.F);
            c.a(aVar, dVar.v);
            c.a(aVar, dVar.m);
            return eVar.a(dVar, aVar);
        }
    }

    static class j extends i {
        j() {
        }

        @Override // com.netease.nimlib.l.a.c.i, com.netease.nimlib.l.a.c.h, com.netease.nimlib.l.a.c.n, com.netease.nimlib.l.a.c.o
        public Notification a(d dVar, e eVar) {
            d.a aVar = new d.a(dVar.f15309a, dVar.L, dVar.d(), dVar.c(), dVar.h, dVar.f, dVar.i, dVar.d, dVar.e, dVar.g, dVar.p, dVar.q, dVar.r, dVar.k, dVar.l, dVar.j, dVar.n, dVar.w, dVar.M, dVar.A, dVar.s, dVar.t, dVar.u, dVar.E, dVar.F, dVar.N);
            c.a(aVar, dVar.v);
            c.a(aVar, dVar.m);
            Notification notificationA = eVar.a(dVar, aVar);
            p pVar = dVar.m;
            if (pVar != null) {
                pVar.a(c.a(notificationA));
            }
            return notificationA;
        }
    }

    static class k extends j {
        k() {
        }

        @Override // com.netease.nimlib.l.a.c.j, com.netease.nimlib.l.a.c.i, com.netease.nimlib.l.a.c.h, com.netease.nimlib.l.a.c.n, com.netease.nimlib.l.a.c.o
        public Notification a(d dVar, e eVar) {
            e.a aVar = new e.a(dVar.f15309a, dVar.L, dVar.d(), dVar.c(), dVar.h, dVar.f, dVar.i, dVar.d, dVar.e, dVar.g, dVar.p, dVar.q, dVar.r, dVar.k, dVar.l, dVar.j, dVar.n, dVar.w, dVar.z, dVar.M, dVar.A, dVar.B, dVar.C, dVar.D, dVar.s, dVar.t, dVar.u, dVar.E, dVar.F, dVar.G, dVar.N);
            c.a(aVar, dVar.v);
            c.a(aVar, dVar.m);
            Notification notificationA = eVar.a(dVar, aVar);
            p pVar = dVar.m;
            if (pVar != null) {
                pVar.a(c.a(notificationA));
            }
            return notificationA;
        }
    }

    static class l extends k {
        l() {
        }

        @Override // com.netease.nimlib.l.a.c.k, com.netease.nimlib.l.a.c.j, com.netease.nimlib.l.a.c.i, com.netease.nimlib.l.a.c.h, com.netease.nimlib.l.a.c.n, com.netease.nimlib.l.a.c.o
        public Notification a(d dVar, e eVar) {
            f.a aVar = new f.a(dVar.f15309a, dVar.L, dVar.f15310b, dVar.f15311c, dVar.h, dVar.f, dVar.i, dVar.d, dVar.e, dVar.g, dVar.p, dVar.q, dVar.r, dVar.k, dVar.l, dVar.j, dVar.n, dVar.w, dVar.z, dVar.M, dVar.A, dVar.B, dVar.C, dVar.D, dVar.s, dVar.t, dVar.u, dVar.o, dVar.E, dVar.F, dVar.G, dVar.N);
            c.a(aVar, dVar.v);
            c.b(aVar, dVar.m);
            Notification notificationA = eVar.a(dVar, aVar);
            p pVar = dVar.m;
            if (pVar != null) {
                pVar.a(c.a(notificationA));
            }
            return notificationA;
        }
    }

    static class m extends l {
        m() {
        }

        @Override // com.netease.nimlib.l.a.c.l, com.netease.nimlib.l.a.c.k, com.netease.nimlib.l.a.c.j, com.netease.nimlib.l.a.c.i, com.netease.nimlib.l.a.c.h, com.netease.nimlib.l.a.c.n, com.netease.nimlib.l.a.c.o
        public Notification a(d dVar, e eVar) {
            g.a aVar = new g.a(dVar.f15309a, dVar.L, dVar.f15310b, dVar.f15311c, dVar.h, dVar.f, dVar.i, dVar.d, dVar.e, dVar.g, dVar.p, dVar.q, dVar.r, dVar.k, dVar.l, dVar.j, dVar.n, dVar.w, dVar.z, dVar.M, dVar.A, dVar.B, dVar.C, dVar.D, dVar.s, dVar.t, dVar.u, dVar.o, dVar.E, dVar.F, dVar.G, dVar.H, dVar.I, dVar.J, dVar.K, dVar.x, dVar.y, dVar.N);
            c.a(aVar, dVar.v);
            c.b(aVar, dVar.m);
            Notification notificationA = eVar.a(dVar, aVar);
            p pVar = dVar.m;
            if (pVar != null) {
                pVar.a(c.a(notificationA));
            }
            return notificationA;
        }
    }

    static class n implements o {

        public static class a implements com.netease.nimlib.l.a.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Notification.Builder f15319a;

            a(Context context, Notification notification, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, RemoteViews remoteViews, int i, PendingIntent pendingIntent, PendingIntent pendingIntent2, Bitmap bitmap, int i2, int i3, boolean z) {
                boolean z2 = true;
                Notification.Builder deleteIntent = new Notification.Builder(context).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, remoteViews).setSound(notification.sound, notification.audioStreamType).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(charSequence).setContentText(charSequence2).setContentInfo(charSequence3).setContentIntent(pendingIntent).setDeleteIntent(notification.deleteIntent);
                if ((notification.flags & 128) == 0) {
                    z2 = false;
                }
                this.f15319a = deleteIntent.setFullScreenIntent(pendingIntent2, z2).setLargeIcon(bitmap).setNumber(i).setProgress(i2, i3, z);
            }

            @Override // com.netease.nimlib.l.a.b
            public Notification.Builder a() {
                return this.f15319a;
            }

            @Override // com.netease.nimlib.l.a.b
            public Notification b() {
                return this.f15319a.getNotification();
            }
        }

        n() {
        }

        @Override // com.netease.nimlib.l.a.c.o
        public Notification a(d dVar, e eVar) {
            return eVar.a(dVar, new a(dVar.f15309a, dVar.L, dVar.d(), dVar.c(), dVar.h, dVar.f, dVar.i, dVar.d, dVar.e, dVar.g, dVar.p, dVar.q, dVar.r));
        }
    }

    interface o {
        Notification a(d dVar, e eVar);
    }

    public static abstract class p {
        CharSequence d;
        CharSequence e;
        boolean f = false;

        public void a(Bundle bundle) {
        }
    }

    static {
        if (com.netease.nimlib.l.a.a.a.a()) {
            f15301a = new m();
        } else if (Build.VERSION.SDK_INT >= 24) {
            f15301a = new l();
        } else {
            f15301a = new k();
        }
    }

    static void a(com.netease.nimlib.l.a.a aVar, ArrayList<a> arrayList) {
        Iterator<a> it = arrayList.iterator();
        while (it.hasNext()) {
            aVar.a(it.next());
        }
    }

    static void b(com.netease.nimlib.l.a.b bVar, p pVar) {
        if (pVar != null) {
            if (!(pVar instanceof g)) {
                a(bVar, pVar);
                return;
            }
            g gVar = (g) pVar;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            for (g.a aVar : gVar.f15315c) {
                arrayList.add(aVar.a());
                arrayList2.add(Long.valueOf(aVar.b()));
                arrayList3.add(aVar.c());
                arrayList4.add(aVar.d());
                arrayList5.add(aVar.e());
            }
            com.netease.nimlib.l.a.f.a(bVar, gVar.f15313a, gVar.f15314b, arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
        }
    }

    static void a(com.netease.nimlib.l.a.b bVar, p pVar) {
        if (pVar != null) {
            if (pVar instanceof C0551c) {
                C0551c c0551c = (C0551c) pVar;
                com.netease.nimlib.l.a.i.a(bVar, c0551c.d, c0551c.f, c0551c.e, c0551c.f15308a);
            } else if (pVar instanceof f) {
                f fVar = (f) pVar;
                com.netease.nimlib.l.a.i.a(bVar, fVar.d, fVar.f, fVar.e, fVar.f15312a);
            } else if (pVar instanceof b) {
                b bVar2 = (b) pVar;
                com.netease.nimlib.l.a.i.a(bVar, bVar2.d, bVar2.f, bVar2.e, bVar2.f15305a, bVar2.f15306b, bVar2.f15307c);
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }
}
