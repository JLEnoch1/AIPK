package com.baidu.mapapi.search.bean.result.sugesstion;

import com.baidu.mapapi.search.bean.result.ResultBean;
import com.baidu.mapapi.search.sug.SuggestionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SuggestionResultBean extends ResultBean {
    List<SugesstionInfoBean> suggestionList = new ArrayList();

    public SuggestionResultBean(SuggestionResult suggestionResult) {
        if (suggestionResult == null) {
            return;
        }
        this.error = suggestionResult.error;
        this.id = String.valueOf(suggestionResult.hashCode());
        List<SuggestionResult.SuggestionInfo> allSuggestions = suggestionResult.getAllSuggestions();
        if (allSuggestions == null || allSuggestions.size() <= 0) {
            return;
        }
        Iterator<SuggestionResult.SuggestionInfo> it = allSuggestions.iterator();
        while (it.hasNext()) {
            this.suggestionList.add(new SugesstionInfoBean(it.next()));
        }
    }
}
