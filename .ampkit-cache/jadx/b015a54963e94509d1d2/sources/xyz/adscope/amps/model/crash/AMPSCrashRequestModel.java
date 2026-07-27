package xyz.adscope.amps.model.crash;

import xyz.adscope.amps.model.AMPSBaseModel;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSCrashRequestModel extends AMPSBaseModel {
    private String affiliated;
    private String exception;
    private String log_time;

    public String getAffiliated() {
        return this.affiliated;
    }

    public String getException() {
        return this.exception;
    }

    public String getLog_time() {
        return this.log_time;
    }

    public void setAffiliated(String str) {
        this.affiliated = str;
    }

    public void setException(String str) {
        this.exception = str;
    }

    public void setLog_time(String str) {
        this.log_time = str;
    }
}
