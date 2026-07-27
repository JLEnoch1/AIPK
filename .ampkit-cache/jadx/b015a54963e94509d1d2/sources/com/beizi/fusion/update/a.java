package com.beizi.fusion.update;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.c.l;
import com.beizi.fusion.model.GlobalConfig;
import com.beizi.fusion.model.IncentiveConfig;
import com.beizi.fusion.model.ResponseInfo;
import com.beizi.fusion.tool.an;
import com.beizi.fusion.tool.t;
import com.beizi.fusion.tool.y;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7463b = true;

    a(Context context, String str) {
        if (str == null) {
            return;
        }
        this.f7462a = context;
        a(str);
    }

    private void a(String str) {
        try {
            String strB = com.beizi.fusion.tool.b.b(y.a(), str);
            if (TextUtils.isEmpty(strB)) {
                this.f7463b = false;
                return;
            }
            String strB2 = t.b(strB);
            if (!TextUtils.isEmpty(strB2) && !strB2.equalsIgnoreCase("null")) {
                String str2 = (String) an.b(this.f7462a, "globalConfig", "");
                if (TextUtils.isEmpty(str2)) {
                    an.a(this.f7462a, "globalConfig", (Object) com.beizi.fusion.tool.b.a(y.a(), strB2));
                }
                String strB3 = com.beizi.fusion.tool.b.b(y.a(), str2);
                GlobalConfig globalConfigObjectFromData = GlobalConfig.objectFromData(strB2);
                GlobalConfig globalConfigObjectFromData2 = GlobalConfig.objectFromData(strB3);
                if (globalConfigObjectFromData != null) {
                    ResponseInfo.getInstance(this.f7462a).setGlobalConfig(globalConfigObjectFromData);
                    if (!TextUtils.isEmpty(globalConfigObjectFromData.getConfigVersion())) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setConfigVersion(globalConfigObjectFromData.getConfigVersion());
                        }
                        if (ResponseInfo.getInstance(this.f7462a).getManager() == null) {
                            ResponseInfo.getInstance(this.f7462a).setConfigVersion(globalConfigObjectFromData.getConfigVersion());
                        }
                    }
                    if (globalConfigObjectFromData.getExpireTime() > 0) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setExpireTime(globalConfigObjectFromData.getExpireTime());
                        }
                        ResponseInfo.getInstance(this.f7462a).setExpireTime(globalConfigObjectFromData.getExpireTime());
                    }
                    if (globalConfigObjectFromData.getMaxValidTime() > 0) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setMaxValidTime(globalConfigObjectFromData.getMaxValidTime());
                        }
                        ResponseInfo.getInstance(this.f7462a).setMaxValidTime(globalConfigObjectFromData.getMaxValidTime());
                    }
                    if (globalConfigObjectFromData.getConfigurator() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setConfigurator(globalConfigObjectFromData.getConfigurator());
                        }
                        if (ResponseInfo.getInstance(this.f7462a).getManager() == null) {
                            ResponseInfo.getInstance(this.f7462a).setConfigurator(globalConfigObjectFromData.getConfigurator());
                        }
                    }
                    if (globalConfigObjectFromData.getMessenger() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setMessenger(globalConfigObjectFromData.getMessenger());
                        }
                        if (ResponseInfo.getInstance(this.f7462a).getManager() == null) {
                            ResponseInfo.getInstance(this.f7462a).setMessenger(globalConfigObjectFromData.getMessenger());
                        }
                    }
                    if (globalConfigObjectFromData.getManager() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setManager(globalConfigObjectFromData.getManager());
                        }
                        if (ResponseInfo.getInstance(this.f7462a).getManager() == null) {
                            ResponseInfo.getInstance(this.f7462a).setManager(globalConfigObjectFromData.getManager());
                        }
                    }
                    if (globalConfigObjectFromData.getTaskConfig() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setTaskConfig(globalConfigObjectFromData.getTaskConfig());
                        }
                        ResponseInfo.getInstance(this.f7462a).setTaskConfig(globalConfigObjectFromData.getTaskConfig());
                    }
                    if (globalConfigObjectFromData.getAdPlusConfig() != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setAdPlusConfig(globalConfigObjectFromData.getAdPlusConfig());
                        }
                        ResponseInfo.getInstance(this.f7462a).setAdPlusConfig(globalConfigObjectFromData.getAdPlusConfig());
                        l.a(this.f7462a);
                    }
                    IncentiveConfig incentiveConfig = globalConfigObjectFromData.getIncentiveConfig();
                    if (incentiveConfig != null) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setIncentiveConfig(incentiveConfig);
                        }
                        ResponseInfo.getInstance(this.f7462a).setIncentiveConfig(incentiveConfig);
                    }
                    if (!TextUtils.isEmpty(globalConfigObjectFromData.getCrashUrl())) {
                        if (globalConfigObjectFromData2 != null) {
                            globalConfigObjectFromData2.setCrashUrl(globalConfigObjectFromData.getCrashUrl());
                        }
                        ResponseInfo.getInstance(this.f7462a).setCrashUrl(globalConfigObjectFromData.getCrashUrl());
                    }
                    String strObjectToJson = GlobalConfig.objectToJson(globalConfigObjectFromData2);
                    if (TextUtils.isEmpty(strObjectToJson)) {
                        return;
                    }
                    an.a(this.f7462a, "globalConfig", (Object) com.beizi.fusion.tool.b.a(y.a(), strObjectToJson));
                    return;
                }
                return;
            }
            this.f7463b = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean a() {
        return this.f7463b;
    }
}
