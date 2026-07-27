package xyz.adscope.common.v2.dev.oaid.sm.oaid;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import xyz.adscope.common.v2.dev.oaid.sm.oaid.impl.OAIDFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class DeviceID implements IGetter {
    private Application application;
    private String gaid;
    private String oaid;

    private static class Holder {
        static final DeviceID INSTANCE = new DeviceID();

        private Holder() {
        }
    }

    public static void getGAID(Context context, IGetter iGetter) {
        OAIDFactory.createGaid(context).doGet(iGetter);
    }

    public static String getOAID() {
        String str = Holder.INSTANCE.oaid;
        return str == null ? "" : str;
    }

    public static void register(Application application) {
        if (application == null) {
            return;
        }
        DeviceID deviceID = Holder.INSTANCE;
        deviceID.application = application;
        getOAID(application, deviceID);
    }

    public static boolean supportedOAID(Context context) {
        return OAIDFactory.create(context).supported();
    }

    @Override // xyz.adscope.common.v2.dev.oaid.sm.oaid.IGetter
    public void onOAIDGetComplete(String str) {
        if (TextUtils.isEmpty(str)) {
            onOAIDGetError(new OAIDException("OAID is empty"));
        } else {
            this.oaid = str;
        }
    }

    @Override // xyz.adscope.common.v2.dev.oaid.sm.oaid.IGetter
    public void onOAIDGetError(Exception exc) {
    }

    private DeviceID() {
    }

    public static void getOAID(Context context, IGetter iGetter) {
        OAIDFactory.create(context).doGet(iGetter);
    }
}
