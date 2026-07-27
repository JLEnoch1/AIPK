package com.netease.nimlib.l.a;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.netease.nimlib.l.a.h;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
class e {

    public static class a implements com.netease.nimlib.l.a.a, b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Notification.Builder f15323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bundle f15324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RemoteViews f15325c;
        private RemoteViews d;
        private RemoteViews e;
        private int f;

        public a(Context context, Notification notification, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, RemoteViews remoteViews, int i, PendingIntent pendingIntent, PendingIntent pendingIntent2, Bitmap bitmap, int i2, int i3, boolean z, boolean z2, boolean z3, int i4, CharSequence charSequence4, boolean z4, String str, ArrayList<String> arrayList, Bundle bundle, int i5, int i6, Notification notification2, String str2, boolean z5, String str3, RemoteViews remoteViews2, RemoteViews remoteViews3, RemoteViews remoteViews4, int i7) {
            PendingIntent pendingIntent3;
            boolean z6 = true;
            Notification.Builder deleteIntent = new Notification.Builder(context).setWhen(notification.when).setShowWhen(z2).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, remoteViews).setSound(notification.sound, notification.audioStreamType).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(charSequence).setContentText(charSequence2).setSubText(charSequence4).setContentInfo(charSequence3).setContentIntent(pendingIntent).setDeleteIntent(notification.deleteIntent);
            if ((notification.flags & 128) != 0) {
                pendingIntent3 = pendingIntent2;
            } else {
                pendingIntent3 = pendingIntent2;
                z6 = false;
            }
            this.f15323a = deleteIntent.setFullScreenIntent(pendingIntent3, z6).setLargeIcon(bitmap).setNumber(i).setUsesChronometer(z3).setPriority(i4).setProgress(i2, i3, z).setLocalOnly(z4).setGroup(str2).setGroupSummary(z5).setSortKey(str3).setCategory(str).setColor(i5).setVisibility(i6).setPublicVersion(notification2);
            Bundle bundle2 = new Bundle();
            this.f15324b = bundle2;
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                this.f15323a.addPerson(it.next());
            }
            this.f15325c = remoteViews2;
            this.d = remoteViews3;
            this.e = remoteViews4;
            this.f = i7;
        }

        @Override // com.netease.nimlib.l.a.a
        public void a(h.a aVar) {
            d.a(this.f15323a, aVar);
        }

        @Override // com.netease.nimlib.l.a.b
        public Notification b() {
            this.f15323a.setExtras(this.f15324b);
            Notification notificationBuild = this.f15323a.build();
            RemoteViews remoteViews = this.f15325c;
            if (remoteViews != null) {
                notificationBuild.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.d;
            if (remoteViews2 != null) {
                notificationBuild.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.e;
            if (remoteViews3 != null) {
                notificationBuild.headsUpContentView = remoteViews3;
            }
            if (this.f != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.f == 2) {
                    a(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.f == 1) {
                    a(notificationBuild);
                }
            }
            return notificationBuild;
        }

        @Override // com.netease.nimlib.l.a.b
        public Notification.Builder a() {
            return this.f15323a;
        }

        private void a(Notification notification) {
            notification.sound = null;
            notification.vibrate = null;
            notification.defaults = notification.defaults & (-2) & (-3);
        }
    }
}
