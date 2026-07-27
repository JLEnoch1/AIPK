package com.baidu.location.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.qq.e.comm.managers.setting.GlobalSetting;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static c d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4186a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4187b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f4188c = null;
    private int e = -1;
    private a f;

    public interface a {
        void a(boolean z);
    }

    public class b extends BroadcastReceiver {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:3:0x0005, B:5:0x000d, B:8:0x0030, B:16:0x0047, B:27:0x0075, B:29:0x007d, B:24:0x0060, B:25:0x0067, B:26:0x006d, B:17:0x004d, B:18:0x0051, B:19:0x0055, B:9:0x0039), top: B:33:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[Catch: Exception -> 0x008d, TRY_LEAVE, TryCatch #0 {Exception -> 0x008d, blocks: (B:3:0x0005, B:5:0x000d, B:8:0x0030, B:16:0x0047, B:27:0x0075, B:29:0x007d, B:24:0x0060, B:25:0x0067, B:26:0x006d, B:17:0x004d, B:18:0x0051, B:19:0x0055, B:9:0x0039), top: B:33:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onReceive(Context context, Intent intent) {
            c cVar;
            String str;
            try {
                if (!intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                    return;
                }
                c.this.f4186a = false;
                int intExtra = intent.getIntExtra("status", 0);
                int intExtra2 = intent.getIntExtra("plugged", 0);
                int intExtra3 = intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1);
                int intExtra4 = intent.getIntExtra("scale", -1);
                if (intExtra3 <= 0 || intExtra4 <= 0) {
                    c.this.e = -1;
                } else {
                    c.this.e = (intExtra3 * 100) / intExtra4;
                }
                if (intExtra == 2) {
                    cVar = c.this;
                    str = "4";
                } else if (intExtra == 3 || intExtra == 4) {
                    cVar = c.this;
                    str = "3";
                } else {
                    c.this.f4187b = null;
                    if (intExtra2 != 1) {
                        c.this.f4187b = GlobalSetting.NATIVE_UNIFIED_AD;
                    } else {
                        if (intExtra2 != 2) {
                            if (c.this.f != null) {
                                c.this.f.a(c.this.f4186a);
                                return;
                            }
                            return;
                        }
                        c.this.f4187b = "5";
                    }
                    c.this.f4186a = true;
                    if (c.this.f != null) {
                    }
                }
                cVar.f4187b = str;
                if (intExtra2 != 1) {
                }
                c.this.f4186a = true;
                if (c.this.f != null) {
                }
            } catch (Exception unused) {
                c.this.f4187b = null;
            }
        }
    }

    private c() {
    }

    public static synchronized c a() {
        if (d == null) {
            d = new c();
        }
        return d;
    }

    public void b() {
        this.f4188c = new b();
        try {
            com.baidu.location.f.getServiceContext().registerReceiver(this.f4188c, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception unused) {
        }
    }

    public void c() {
        if (this.f4188c != null) {
            try {
                com.baidu.location.f.getServiceContext().unregisterReceiver(this.f4188c);
            } catch (Exception unused) {
            }
        }
        this.f4188c = null;
        this.f = null;
    }

    public String d() {
        return this.f4187b;
    }

    public boolean e() {
        return this.f4186a;
    }

    public int f() {
        return this.e;
    }
}
