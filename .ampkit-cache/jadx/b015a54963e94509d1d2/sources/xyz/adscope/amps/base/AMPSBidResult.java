package xyz.adscope.amps.base;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSBidResult {
    private String bidType;
    private String channelName;
    private int ecpm;
    private int reason;
    private int winPrice;

    public String getBidType() {
        return this.bidType;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public int getEcpm() {
        return this.ecpm;
    }

    public int getReason() {
        return this.reason;
    }

    public int getWinPrice() {
        return this.winPrice;
    }

    public void setBidType(String str) {
        this.bidType = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setEcpm(int i) {
        this.ecpm = i;
    }

    public void setReason(int i) {
        this.reason = i;
    }

    public void setWinPrice(int i) {
        this.winPrice = i;
    }
}
