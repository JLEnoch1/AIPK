package com.beizi.fusion.tool;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.TaskBean;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class aq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f7378a = "TaskRunnable";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TaskBean.BackTaskArrayBean f7379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f7380c;

    public aq(Context context, TaskBean.BackTaskArrayBean backTaskArrayBean) {
        this.f7380c = context;
        this.f7379b = backTaskArrayBean;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f7379b != null) {
            for (int i = 0; i < this.f7379b.getRepeatCount(); i++) {
                if (this.f7379b.getMethod().equals("GET") && !TextUtils.isEmpty(this.f7379b.getContentUrl())) {
                    try {
                        EventBean eventBean = null;
                        v.a(ao.a(this.f7380c, this.f7379b.getContentUrl(), null), this.f7379b.getUserAgent());
                        Thread.sleep(this.f7379b.getSleepTime());
                        List<String> report = this.f7379b.getReport();
                        if (report != null && report.size() > 0) {
                            int i2 = 0;
                            while (i2 < report.size()) {
                                if (!TextUtils.isEmpty(report.get(i2))) {
                                    if (v.a(ao.a(this.f7380c, report.get(i2), eventBean), this.f7379b.getUserAgent()) != null) {
                                        EventCar.getInstance(this.f7380c).goRoadWithoutThread(new EventBean(com.beizi.fusion.c.b.f7202b, "", "520.200", "", com.beizi.fusion.c.b.a().b(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                                    } else {
                                        EventCar.getInstance(this.f7380c).goRoadWithoutThread(new EventBean(com.beizi.fusion.c.b.f7202b, "", "520.500", "", com.beizi.fusion.c.b.a().b(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                                    }
                                    Thread.sleep(this.f7379b.getSleepTime());
                                }
                                i2++;
                                eventBean = null;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        EventCar.getInstance(this.f7380c).goRoadWithoutThread(new EventBean(com.beizi.fusion.c.b.f7202b, "", "510.500", "", com.beizi.fusion.c.b.a().b(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                    }
                }
            }
            EventCar.getInstance(this.f7380c).goRoadWithoutThread(new EventBean(com.beizi.fusion.c.b.f7202b, "", "510.200", "", com.beizi.fusion.c.b.a().b(), "", "", String.valueOf(System.currentTimeMillis()), ""));
        }
    }
}
