package xyz.adscope.amps.model.config.response;

import java.util.List;
import xyz.adscope.common.tool.utils.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
public class BlackRuleModel {
    private List<String> blackList;

    public List<String> getBlackList() {
        return this.blackList;
    }

    public void setBlackList(List<String> list) {
        this.blackList = list;
    }

    public String toString() {
        return "{\"blackList\":" + StringUtil.ListToString(this.blackList) + '}';
    }
}
