package com.mob.mgs.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mob.mgs.OnAppActiveListener;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.UIHandler;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static OnAppActiveListener f13701a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f13702b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f13703c = false;

    /* JADX INFO: renamed from: com.mob.mgs.impl.g$1, reason: invalid class name */
    class AnonymousClass1 extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f13704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f13705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f13706c;

        AnonymousClass1(Intent intent, boolean z, Context context) {
            this.f13704a = intent;
            this.f13705b = z;
            this.f13706c = context;
        }

        @Override // com.mob.tools.utils.j
        protected void a() throws Throwable {
            try {
                e.a().a("[GD][R]intent: " + this.f13704a);
                final String stringExtra = this.f13704a.getStringExtra("data");
                final String stringExtra2 = this.f13704a.getStringExtra("workId");
                final String stringExtra3 = this.f13704a.getStringExtra("appkey");
                final String stringExtra4 = this.f13704a.getStringExtra("pkg");
                final String stringExtra5 = this.f13704a.getStringExtra("duid");
                final String stringExtra6 = this.f13704a.getStringExtra("guardId");
                int intExtra = this.f13704a.getIntExtra("acServiceType", 0);
                int intExtra2 = this.f13704a.getIntExtra("busType", 0);
                e.a().a("[GD][R]acSvcType: " + intExtra + ", busType: " + intExtra2 + ", fmAct: " + this.f13705b + ", uld: " + g.f13703c);
                if (intExtra == 1 || intExtra2 == 2001) {
                    int unused = g.f13702b = 3;
                } else if (intExtra == 2 || intExtra2 == 2002) {
                    int unused2 = g.f13702b = 4;
                } else if ("selfpush000".equals(stringExtra2) && "selfpush000".equals(stringExtra6)) {
                    int unused3 = g.f13702b = 100;
                }
                if (!this.f13705b && g.f13702b == 1) {
                    int unused4 = g.f13702b = 2;
                }
                if (!TextUtils.isEmpty(stringExtra)) {
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mgs.impl.g.1.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow("com.mob.pushsdk.MobPush", null), "addGuardMessage", null, stringExtra);
                            return false;
                        }
                    });
                }
                if (g.f13703c) {
                    return;
                }
                boolean unused5 = g.f13703c = true;
                new h() { // from class: com.mob.mgs.impl.g.1.2
                    @Override // com.mob.tools.utils.j
                    public void a() throws Throwable {
                        Thread.sleep(1000L);
                        d.a(stringExtra5, stringExtra3, stringExtra4, stringExtra6, com.mob.mcl.b.a.a(), stringExtra2, g.f13702b);
                    }
                }.start();
                UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mgs.impl.g.1.3
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        try {
                            e.a().a("Pd succ. Callback now");
                            DH.requester(AnonymousClass1.this.f13706c).getAInfoForPkg(AnonymousClass1.this.f13706c.getPackageName(), 128).request(new DH.DHResponder() { // from class: com.mob.mgs.impl.g.1.3.1
                                @Override // com.mob.tools.utils.DH.DHResponder
                                public void onResponse(DH.DHResponse dHResponse) {
                                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                                    if (aInfoForPkg != null) {
                                        String string = aInfoForPkg.metaData.getString("guard_listener");
                                        if (!TextUtils.isEmpty(string)) {
                                            try {
                                                ((OnAppActiveListener) Class.forName(string).newInstance()).onAppActive(AnonymousClass1.this.f13706c, g.f13702b);
                                                e.a().a("Pd succ. Callback[mnf] " + string);
                                            } catch (Throwable th) {
                                                e.a().b(th);
                                            }
                                        }
                                    }
                                    if (g.f13701a != null) {
                                        e.a().a("Pd succ. Callback[setter]");
                                        g.f13701a.onAppActive(AnonymousClass1.this.f13706c, g.f13702b);
                                    }
                                }
                            });
                            return false;
                        } catch (Throwable th) {
                            e.a().a(th);
                            if (g.f13701a == null) {
                                return false;
                            }
                            g.f13701a.onAppActive(AnonymousClass1.this.f13706c, g.f13702b);
                            return false;
                        }
                    }
                });
            } catch (Throwable th) {
                e.a().a(th);
            }
        }
    }

    public static void a(Context context, Intent intent, boolean z) {
        new AnonymousClass1(intent, z, context).start();
    }

    public static void a(OnAppActiveListener onAppActiveListener) {
        f13701a = onAppActiveListener;
    }
}
