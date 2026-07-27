package xyz.adscope.amps.model.config.response;

import java.util.ArrayList;
import java.util.List;
import xyz.adscope.amps.model.inter.IDeepCopyModel;
import xyz.adscope.common.tool.utils.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AdSourceNoticeRuleModel implements IDeepCopyModel<AdSourceNoticeRuleModel> {
    private String add;
    private List<String> priceGapScope;
    private String random;
    private String subtract;

    public AdSourceNoticeRuleModel() {
    }

    private List<String> deepCopyPriceGapScopeList(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public String getAdd() {
        return this.add;
    }

    public List<String> getPriceGapScope() {
        return this.priceGapScope;
    }

    public String getRandom() {
        return this.random;
    }

    public String getSubtract() {
        return this.subtract;
    }

    public void setAdd(String str) {
        this.add = str;
    }

    public void setPriceGapScope(List<String> list) {
        this.priceGapScope = list;
    }

    public void setRandom(String str) {
        this.random = str;
    }

    public void setSubtract(String str) {
        this.subtract = str;
    }

    public String toString() {
        return "{\"add\":\"" + this.add + "\", \"subtract\":\"" + this.subtract + "\", \"random\":\"" + this.random + "\", \"priceGapScope\":" + StringUtil.ListToString(this.priceGapScope) + '}';
    }

    private AdSourceNoticeRuleModel(AdSourceNoticeRuleModel adSourceNoticeRuleModel) {
        this.add = adSourceNoticeRuleModel.getAdd();
        this.subtract = adSourceNoticeRuleModel.getSubtract();
        this.random = adSourceNoticeRuleModel.getRandom();
        this.priceGapScope = deepCopyPriceGapScopeList(adSourceNoticeRuleModel.getPriceGapScope());
    }

    @Override // xyz.adscope.amps.model.inter.IDeepCopyModel
    public AdSourceNoticeRuleModel deepCopy() {
        return new AdSourceNoticeRuleModel(this);
    }
}
