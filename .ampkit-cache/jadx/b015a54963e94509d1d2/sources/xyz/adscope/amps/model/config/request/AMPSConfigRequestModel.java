package xyz.adscope.amps.model.config.request;

import xyz.adscope.amps.model.AMPSBaseModel;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSConfigRequestModel extends AMPSBaseModel {
    private AppModel app;
    private DeviceModel device;
    private AMPSExtModel ext;
    private SdkModel sdk;
    private long time;
    private UserModel user;

    public AppModel getApp() {
        return this.app;
    }

    public DeviceModel getDevice() {
        return this.device;
    }

    public AMPSExtModel getExt() {
        return this.ext;
    }

    public SdkModel getSdk() {
        return this.sdk;
    }

    public Long getTime() {
        return Long.valueOf(this.time);
    }

    public UserModel getUser() {
        return this.user;
    }

    public void setApp(AppModel appModel) {
        this.app = appModel;
    }

    public void setDevice(DeviceModel deviceModel) {
        this.device = deviceModel;
    }

    public void setExt(AMPSExtModel aMPSExtModel) {
        this.ext = aMPSExtModel;
    }

    public void setSdk(SdkModel sdkModel) {
        this.sdk = sdkModel;
    }

    public void setTime(Long l) {
        this.time = l.longValue();
    }

    public void setUser(UserModel userModel) {
        this.user = userModel;
    }

    public String toString() {
        return "{\"device\":" + this.device + ", \"app\":" + this.app + ", \"user\":" + this.user + ", \"ext\":" + this.ext + ", \"time\":" + this.time + ", \"sdk\":" + this.sdk + "} ";
    }
}
