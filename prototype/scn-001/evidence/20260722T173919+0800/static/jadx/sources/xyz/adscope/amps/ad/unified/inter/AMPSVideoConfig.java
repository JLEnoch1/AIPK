package xyz.adscope.amps.ad.unified.inter;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSVideoConfig {
    private final int autoPlayPrivacy;
    private final boolean isMute;
    private int videoMaxTime;

    public AMPSVideoConfig(boolean z, int i) {
        this.isMute = z;
        this.autoPlayPrivacy = i;
    }

    public int getAutoPlayPrivacy() {
        return this.autoPlayPrivacy;
    }

    public int getVideoMaxTime() {
        return this.videoMaxTime;
    }

    public boolean isMute() {
        return this.isMute;
    }

    public void setVideoMaxTime(int i) {
        this.videoMaxTime = i;
    }
}
