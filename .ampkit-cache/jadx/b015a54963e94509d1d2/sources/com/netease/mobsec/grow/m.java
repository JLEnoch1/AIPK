package com.netease.mobsec.grow;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.netease.mobsec.grow.e0;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f14138a = a(new char[]{23, 248, 17, '(', 249, 134, '.', 'g'}, "ʘͨʫ˞˯ʹ");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f14139b = a(new char[]{217, '\b', '$', 183, 25, 'b', 171, 'V', '-', 151, '(', 250, '\b', 25, 182}, "ɯ˰˒͑˭́");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadPoolExecutor f14140c = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14141a;

        public a(String str, boolean z) {
            this.f14141a = str;
        }
    }

    public static a a(Context context) {
        e0 c0528a;
        try {
            context.getPackageManager().getPackageInfo(h.a(context), 128);
            o oVar = new o();
            Intent intent = new Intent(a(new char[]{167, 233, 'z', '@', '6', 231, '?', 25, 27, '@', 'O', 183, 'g', 185, 'i', 230, 'V', 'x', '_', 'h', 160, 'L', 146, 228, 0, 236, 'u', 181, 17, 11, '#', '4', '_', 156, 'r', '5'}, "̎˰\u0379ͬʄɿ"));
            intent.setPackage(h.a(context));
            if (!context.bindService(intent, oVar, 1)) {
                return null;
            }
            try {
                IBinder iBinderA = oVar.a();
                int i = e0.a.f14126a;
                if (iBinderA == null) {
                    c0528a = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    c0528a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof e0)) ? new e0.a.C0528a(iBinderA) : (e0) iInterfaceQueryLocalInterface;
                }
                a aVar = new a(c0528a.e(), c0528a.d());
                try {
                    context.unbindService(oVar);
                } catch (Exception unused) {
                }
                return aVar;
            } catch (Exception unused2) {
                context.unbindService(oVar);
                return null;
            } catch (Throwable th) {
                try {
                    context.unbindService(oVar);
                } catch (Exception unused3) {
                }
                throw th;
            }
        } catch (PackageManager.NameNotFoundException | Exception unused4) {
            return null;
        }
    }

    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 84) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }
}
