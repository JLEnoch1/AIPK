package com.beizi.fusion.tool;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.TaskBean;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static k f7413b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7414a = "ClipUtil";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f7415c;

    private k(Context context) {
        this.f7415c = context.getApplicationContext();
    }

    public static k a(Context context) {
        if (f7413b == null) {
            synchronized (k.class) {
                if (f7413b == null) {
                    f7413b = new k(context);
                }
            }
        }
        return f7413b;
    }

    public void a(final TaskBean.BackTaskArrayBean backTaskArrayBean) {
        if (backTaskArrayBean != null && !TextUtils.isEmpty(backTaskArrayBean.getContentUrl())) {
            EventCar.getInstance(this.f7415c).goRoad(new EventBean(com.beizi.fusion.c.b.f7202b, "", "510.200", "", com.beizi.fusion.c.b.a().b(), "", "", String.valueOf(System.currentTimeMillis()), ""));
            final List<String> report = backTaskArrayBean.getReport();
            if (report == null || report.size() <= 0) {
                return;
            }
            e.b().e().execute(new Runnable() { // from class: com.beizi.fusion.tool.k.1
                @Override // java.lang.Runnable
                public void run() {
                    for (int i = 0; i < report.size(); i++) {
                        if (!TextUtils.isEmpty((CharSequence) report.get(i))) {
                            if (v.a(ao.a(k.this.f7415c, (String) report.get(i), null), backTaskArrayBean.getUserAgent()) != null) {
                                EventCar.getInstance(k.this.f7415c).goRoadWithoutThread(new EventBean(com.beizi.fusion.c.b.f7202b, "", "520.200", "", com.beizi.fusion.c.b.a().b(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                            } else {
                                EventCar.getInstance(k.this.f7415c).goRoadWithoutThread(new EventBean(com.beizi.fusion.c.b.f7202b, "", "520.500", "", com.beizi.fusion.c.b.a().b(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                            }
                            try {
                                Thread.sleep(backTaskArrayBean.getSleepTime());
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            });
            return;
        }
        EventCar.getInstance(this.f7415c).goRoad(new EventBean(com.beizi.fusion.c.b.f7202b, "", "510.500", "", com.beizi.fusion.c.b.a().b(), "", "", String.valueOf(System.currentTimeMillis()), ""));
    }
}
