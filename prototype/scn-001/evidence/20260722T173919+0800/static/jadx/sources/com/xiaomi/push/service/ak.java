package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f19739a = Log.isLoggable("NCHelper", 3);

    @TargetApi(26)
    private static NotificationChannel a(String str, NotificationChannel notificationChannel) {
        NotificationChannel notificationChannel2 = new NotificationChannel(str, notificationChannel.getName(), notificationChannel.getImportance());
        notificationChannel2.setDescription(notificationChannel.getDescription());
        notificationChannel2.enableVibration(notificationChannel.shouldVibrate());
        notificationChannel2.enableLights(notificationChannel.shouldShowLights());
        notificationChannel2.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannel2.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
        return notificationChannel2;
    }

    private static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush_channel_copy_sp", 0);
    }

    @TargetApi(26)
    public static String a(ao aoVar) {
        String strB = aoVar.b();
        try {
            NotificationChannel notificationChannel = new NotificationChannel(strB, com.xiaomi.push.g.m478b(aoVar.m730a(), aoVar.m731a()), 3);
            if (f19739a) {
                a("create default channel:" + notificationChannel);
            }
            a(aoVar, notificationChannel);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m149a("NCHelper", "create default channel error " + e);
        }
        return strB;
    }

    @TargetApi(26)
    public static String a(ao aoVar, String str, CharSequence charSequence, String str2, int i, int i2, String str3) {
        String strM732a = aoVar.m732a(str);
        try {
            if (f19739a) {
                a("createChannel: appChannelId:" + strM732a + " serverChannelId:" + str + " serverChannelName:" + ((Object) charSequence) + " serverChannelDesc:" + str2 + " serverChannelNotifyType:" + i + " serverChannelName:" + ((Object) charSequence) + " serverChannelImportance:" + i2 + " channelSoundStr:" + str3);
            }
            NotificationChannel notificationChannel = new NotificationChannel(strM732a, charSequence, i2);
            notificationChannel.setDescription(str2);
            notificationChannel.enableVibration((i & 2) != 0);
            notificationChannel.enableLights((i & 4) != 0);
            if ((i & 1) == 0) {
                notificationChannel.setSound(null, null);
            } else if (!TextUtils.isEmpty(str3)) {
                if (str3.startsWith("android.resource://" + aoVar.m731a())) {
                    notificationChannel.setSound(Uri.parse(str3), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
            if (f19739a) {
                a("create channel:" + notificationChannel);
            }
            a(aoVar, notificationChannel);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m149a("NCHelper", "create channel error " + e);
        }
        return strM732a;
    }

    public static void a(Context context, String str) {
        if (!com.xiaomi.push.l.m675a(context) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ao aoVarA = ao.a(context, str);
            Set<String> setKeySet = a(context).getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (String str2 : setKeySet) {
                if (aoVarA.m734a(str2)) {
                    arrayList.add(str2);
                    if (f19739a) {
                        a("delete channel copy record:" + str2);
                    }
                }
            }
            a(context, arrayList);
        } catch (Exception unused) {
        }
    }

    private static void a(Context context, List<String> list) {
        if (f19739a) {
            a("deleteCopiedChannelRecord:" + list);
        }
        if (list.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = a(context).edit();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        editorEdit.apply();
    }

    @TargetApi(26)
    private static void a(ao aoVar, NotificationChannel notificationChannel) throws Exception {
        if (aoVar == null || notificationChannel == null) {
            throw new Exception("params cannot be null");
        }
        if (TextUtils.isEmpty(notificationChannel.getId())) {
            throw new Exception("serverChannel id cannot be empty");
        }
        Context contextM730a = aoVar.m730a();
        String id = notificationChannel.getId();
        String strA = ao.a(id, aoVar.m731a());
        if (f19739a) {
            a("appChannelId:" + id + " oldChannelId:" + strA);
        }
        if (!com.xiaomi.push.l.m675a(contextM730a) || TextUtils.equals(id, strA)) {
            NotificationChannel notificationChannelM729a = aoVar.m729a(id);
            if (f19739a) {
                a("elseLogic getNotificationChannel:" + notificationChannelM729a);
            }
            if (notificationChannelM729a != null) {
                return;
            }
        } else {
            NotificationManager notificationManager = (NotificationManager) contextM730a.getSystemService(RemoteMessageConst.NOTIFICATION);
            NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(strA);
            NotificationChannel notificationChannelM729a2 = aoVar.m729a(id);
            if (f19739a) {
                a("xmsfChannel:" + notificationChannel2);
                a("appChannel:" + notificationChannelM729a2);
            }
            if (notificationChannel2 != null) {
                NotificationChannel notificationChannelA = a(id, notificationChannel2);
                if (f19739a) {
                    a("copyXmsf copyXmsfChannel:" + notificationChannelA);
                }
                if (notificationChannelM729a2 != null) {
                    aoVar.a(notificationChannelA, !a(notificationChannelM729a2));
                } else {
                    aoVar.a(notificationChannelA);
                }
                b(contextM730a, id);
                notificationManager.deleteNotificationChannel(strA);
                return;
            }
            if (notificationChannelM729a2 != null) {
                if (m722a(contextM730a, id) || !a(notificationChannel, notificationChannelM729a2)) {
                    return;
                }
                if (f19739a) {
                    a("appHack updateNotificationChannel:" + notificationChannel);
                }
                aoVar.a(notificationChannel, !a(notificationChannelM729a2));
                return;
            }
            if (f19739a) {
                a("appHack createNotificationChannel:" + notificationChannel);
            }
        }
        aoVar.a(notificationChannel);
    }

    private static void a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m149a("NCHelper", str);
    }

    private static boolean a(NotificationChannel notificationChannel) {
        int iIntValue;
        try {
            iIntValue = ((Integer) com.xiaomi.push.bh.b((Object) notificationChannel, "getUserLockedFields", new Object[0])).intValue();
            try {
                if (f19739a) {
                    a("isUserLockedChannel:" + iIntValue + " " + notificationChannel);
                }
            } catch (Exception e) {
                e = e;
                com.xiaomi.channel.commonutils.logger.b.m149a("NCHelper", "is user locked error" + e);
            }
        } catch (Exception e2) {
            e = e2;
            iIntValue = 0;
        }
        return iIntValue > 0;
    }

    @TargetApi(26)
    private static boolean a(NotificationChannel notificationChannel, NotificationChannel notificationChannel2) {
        boolean z;
        if (notificationChannel == null || notificationChannel2 == null) {
            return false;
        }
        boolean z2 = true;
        if (TextUtils.equals(notificationChannel.getName(), notificationChannel2.getName())) {
            z = false;
        } else {
            if (f19739a) {
                a("appHack channelConfigLowerCompare:getName");
            }
            z = true;
        }
        if (!TextUtils.equals(notificationChannel.getDescription(), notificationChannel2.getDescription())) {
            if (f19739a) {
                a("appHack channelConfigLowerCompare:getDescription");
            }
            z = true;
        }
        if (notificationChannel.getImportance() != notificationChannel2.getImportance()) {
            notificationChannel.setImportance(Math.min(notificationChannel.getImportance(), notificationChannel2.getImportance()));
            if (f19739a) {
                a("appHack channelConfigLowerCompare:getImportance  " + notificationChannel.getImportance() + " " + notificationChannel2.getImportance());
            }
            z = true;
        }
        if (notificationChannel.shouldVibrate() != notificationChannel2.shouldVibrate()) {
            notificationChannel.enableVibration(false);
            if (f19739a) {
                a("appHack channelConfigLowerCompare:enableVibration");
            }
            z = true;
        }
        if (notificationChannel.shouldShowLights() != notificationChannel2.shouldShowLights()) {
            notificationChannel.enableLights(false);
            if (f19739a) {
                a("appHack channelConfigLowerCompare:enableLights");
            }
            z = true;
        }
        if ((notificationChannel.getSound() != null) != (notificationChannel2.getSound() != null)) {
            notificationChannel.setSound(null, null);
            if (f19739a) {
                a("appHack channelConfigLowerCompare:setSound");
            }
        } else {
            z2 = z;
        }
        if (f19739a) {
            a("appHack channelConfigLowerCompare:isDifferent:" + z2);
        }
        return z2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m722a(Context context, String str) {
        if (f19739a) {
            a("checkCopeidChannel:newFullChannelId:" + str + "  " + a(context).getBoolean(str, false));
        }
        return a(context).getBoolean(str, false);
    }

    private static void b(Context context, String str) {
        if (f19739a) {
            a("recordCopiedChannel:" + str);
        }
        a(context).edit().putBoolean(str, true).apply();
    }
}
