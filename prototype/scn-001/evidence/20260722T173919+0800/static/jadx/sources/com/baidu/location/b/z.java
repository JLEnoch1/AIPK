package com.baidu.location.b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f4171a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z f4172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f4173c;
    private Handler d;
    private boolean e = false;

    z() {
    }

    public static z a() {
        z zVar;
        synchronized (f4171a) {
            if (f4172b == null) {
                f4172b = new z();
            }
            zVar = f4172b;
        }
        return zVar;
    }

    @TargetApi(24)
    public void a(GnssNavigationMessage gnssNavigationMessage, long j) {
        if (!this.e || gnssNavigationMessage == null) {
            return;
        }
        try {
            Handler handler = this.d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(11);
                Bundle bundle = new Bundle();
                bundle.putParcelable("gnss_navigation_message", gnssNavigationMessage);
                bundle.putLong("gps_time", j);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(Location location, int i) {
        if (!this.e || location == null) {
            return;
        }
        try {
            Handler handler = this.d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(1);
                Bundle bundle = new Bundle();
                bundle.putParcelable("loc", new Location(location));
                bundle.putInt("satnum", i);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b() {
        if (this.e) {
            try {
                Handler handler = this.d;
                if (handler != null) {
                    handler.obtainMessage(3).sendToTarget();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void c() {
        if (this.e) {
            try {
                Handler handler = this.d;
                if (handler != null) {
                    handler.obtainMessage(2).sendToTarget();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void d() {
        if (this.e) {
            try {
                Handler handler = this.d;
                if (handler != null) {
                    handler.obtainMessage(7).sendToTarget();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void e() {
        if (this.e) {
            return;
        }
        this.e = true;
        if (this.f4173c == null) {
            HandlerThread handlerThread = new HandlerThread("LocUploadThreadManager");
            this.f4173c = handlerThread;
            handlerThread.start();
            if (this.f4173c != null) {
                this.d = new Handler(this.f4173c.getLooper()) { // from class: com.baidu.location.b.z.1
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        switch (message.what) {
                            case 1:
                                Bundle data = message.getData();
                                try {
                                    Location location = (Location) data.getParcelable("loc");
                                    data.getInt("satnum");
                                    if (location != null) {
                                        i.a().a(location);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                break;
                            case 2:
                                y.a(u.c(), com.baidu.location.f.f.a().u(), u.d(), u.a(), u.e());
                                break;
                            case 3:
                                y.a(u.c(), (com.baidu.location.f.k) null, u.d(), b.a().d(), u.e());
                                break;
                            case 4:
                                boolean zM = com.baidu.location.f.f.a().m();
                                boolean z = false;
                                if (com.baidu.location.h.i.b()) {
                                    zM = false;
                                }
                                if (!zM) {
                                    z = zM;
                                } else if (k.a().d() != 1) {
                                    z = true;
                                }
                                if (z) {
                                    if (com.baidu.location.c.c.a().e()) {
                                        com.baidu.location.e.d.a().m();
                                        com.baidu.location.e.d.a().i();
                                    }
                                    com.baidu.location.c.f.a().c();
                                    if (com.baidu.location.c.c.a().e()) {
                                        y.a().c();
                                    }
                                }
                                try {
                                    if (z.this.d != null) {
                                        z.this.d.sendEmptyMessageDelayed(4, com.baidu.location.h.i.Q);
                                    }
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                                x.a().b();
                                break;
                            case 5:
                                com.baidu.location.c.f.a().b();
                                break;
                            case 7:
                                y.a().c();
                                com.baidu.location.c.f.a().c();
                                break;
                            case 8:
                            case 9:
                                message.getData();
                                break;
                            case 11:
                                Bundle data2 = message.getData();
                                try {
                                    x.a().a((GnssNavigationMessage) data2.getParcelable("gnss_navigation_message"), data2.getLong("gps_time"));
                                } catch (Exception unused) {
                                    return;
                                }
                                break;
                        }
                    }
                };
            }
        }
        try {
            Handler handler = this.d;
            if (handler != null) {
                handler.obtainMessage(5).sendToTarget();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Handler handler2 = this.d;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(4, com.baidu.location.h.i.Q);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void f() {
        if (this.e) {
            i.a().b();
            try {
                Handler handler = this.d;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.d = null;
            try {
                HandlerThread handlerThread = this.f4173c;
                if (handlerThread != null) {
                    handlerThread.quit();
                    this.f4173c.interrupt();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f4173c = null;
            this.e = false;
        }
    }
}
