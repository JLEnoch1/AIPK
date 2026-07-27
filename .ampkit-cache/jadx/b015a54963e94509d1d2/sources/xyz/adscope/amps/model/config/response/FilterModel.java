package xyz.adscope.amps.model.config.response;

import java.util.ArrayList;
import java.util.List;
import xyz.adscope.amps.model.inter.IDeepCopyModel;

/* JADX INFO: loaded from: classes6.dex */
public class FilterModel implements IDeepCopyModel<FilterModel> {
    private List<FrequencyModel> frequency;
    private long minLoadTime;

    public FilterModel() {
    }

    private List<FrequencyModel> deepCopyFrequencyList(List<FrequencyModel> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (FrequencyModel frequencyModel : list) {
            if (frequencyModel != null) {
                arrayList.add(frequencyModel.deepCopy());
            }
        }
        return arrayList;
    }

    public List<FrequencyModel> getFrequency() {
        return this.frequency;
    }

    public long getMinLoadTime() {
        return this.minLoadTime;
    }

    public void setFrequency(List<FrequencyModel> list) {
        this.frequency = list;
    }

    public void setMinLoadTime(long j) {
        this.minLoadTime = j;
    }

    public String toString() {
        return "{\"minLoadTime\":" + this.minLoadTime + ", \"frequency\":" + this.frequency + '}';
    }

    private FilterModel(FilterModel filterModel) {
        this.minLoadTime = filterModel.getMinLoadTime();
        this.frequency = deepCopyFrequencyList(filterModel.getFrequency());
    }

    @Override // xyz.adscope.amps.model.inter.IDeepCopyModel
    public FilterModel deepCopy() {
        return new FilterModel(this);
    }
}
