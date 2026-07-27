package com.baidu.platform.core.sug;

import com.baidu.mapapi.search.sug.OnGetSuggestionResultListener;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.baidu.platform.base.a implements ISuggestionSearch {
    private OnGetSuggestionResultListener g = null;

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public void destroy() {
        this.f5718c.lock();
        this.g = null;
        this.f5718c.unlock();
    }

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public boolean requestSuggestion(SuggestionSearchOption suggestionSearchOption) {
        b bVar = new b();
        bVar.a(SearchType.SUGGESTION_SEARCH_TYPE);
        return a(new c(suggestionSearchOption), this.g, bVar);
    }

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public void setOnGetSuggestionResultListener(OnGetSuggestionResultListener onGetSuggestionResultListener) {
        this.f5718c.lock();
        this.g = onGetSuggestionResultListener;
        this.f5718c.unlock();
    }
}
