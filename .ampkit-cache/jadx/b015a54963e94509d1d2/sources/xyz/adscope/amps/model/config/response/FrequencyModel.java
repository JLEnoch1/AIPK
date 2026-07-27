package xyz.adscope.amps.model.config.response;

import xyz.adscope.amps.model.inter.IDeepCopyModel;

/* JADX INFO: loaded from: classes6.dex */
public class FrequencyModel implements IDeepCopyModel<FrequencyModel> {
    private int count;
    private String event;
    private long time;

    public FrequencyModel() {
        this.event = "";
    }

    public int getCount() {
        return this.count;
    }

    public String getEvent() {
        return this.event;
    }

    public long getTime() {
        return this.time;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setEvent(String str) {
        this.event = str;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public String toString() {
        return "{\"time\":" + this.time + ", \"event\":\"" + this.event + "\", \"count\":" + this.count + '}';
    }

    @Override // xyz.adscope.amps.model.inter.IDeepCopyModel
    public FrequencyModel deepCopy() {
        return new FrequencyModel(this);
    }

    private FrequencyModel(FrequencyModel frequencyModel) {
        this.event = "";
        this.time = frequencyModel.getTime();
        this.event = frequencyModel.getEvent();
        this.count = frequencyModel.getCount();
    }
}
