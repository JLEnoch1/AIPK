package xyz.adscope.common.v2.dev.oaid.cn.oa.helpers;

import android.content.Context;
import java.lang.reflect.Method;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class XiaomiDeviceIDHelper {
    private static final String TAG = "XiaomiDeviceIDHelper";
    private Object idImpl;
    private Class idProvider;
    private Context mContext;
    private Method oaid;

    public XiaomiDeviceIDHelper(Context context) {
        this.mContext = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.idProvider = cls;
            this.idImpl = cls.newInstance();
        } catch (Exception e) {
            SDKLog.stack(e);
        }
        try {
            this.oaid = this.idProvider.getMethod("getOAID", Context.class);
        } catch (Exception e2) {
            SDKLog.stack(e2);
        }
    }

    private String invokeMethod(Context context, Method method) {
        Object obj = this.idImpl;
        if (obj != null && method != null) {
            try {
                return (String) method.invoke(obj, context);
            } catch (Exception e) {
                SDKLog.stack(e);
            }
        }
        return null;
    }

    public String getOAID() {
        return invokeMethod(this.mContext, this.oaid);
    }
}
