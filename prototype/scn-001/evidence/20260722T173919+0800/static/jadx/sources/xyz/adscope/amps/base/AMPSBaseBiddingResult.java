package xyz.adscope.amps.base;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSBaseBiddingResult {
    private int ecpm;
    private String errorCode;
    private String errorMsg;
    private boolean isSuccess;

    public AMPSBaseBiddingResult(boolean z, int i, String str, String str2) {
        this.isSuccess = z;
        this.ecpm = i;
        this.errorCode = str;
        this.errorMsg = str2;
    }

    public static AMPSBaseBiddingResult biddingFail(String str, String str2) {
        return new AMPSBaseBiddingResult(false, 0, str, str2);
    }

    public static AMPSBaseBiddingResult biddingSuccess(int i) {
        return new AMPSBaseBiddingResult(true, i, "", "");
    }

    public int getEcpm() {
        return this.ecpm;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public void setEcpm(int i) {
        this.ecpm = i;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setSuccess(boolean z) {
        this.isSuccess = z;
    }

    public String toString() {
        return "AMPSBaseBiddingResult{isSuccess=" + this.isSuccess + ", ecpm=" + this.ecpm + ", errorCode='" + this.errorCode + "', errorMsg='" + this.errorMsg + "'}";
    }
}
