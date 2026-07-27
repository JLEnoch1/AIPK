package com.zcy.android.lib.filepicker.preview;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
public interface LoadFileApi {
    @GET
    Call<ResponseBody> loadPdfFile(@Url String str);
}
