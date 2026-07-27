package xyz.adscope.amps.adapter.gdt.inner;

import xyz.adscope.amps.adapter.gdt.model.BidResponseModel;

/* JADX INFO: loaded from: classes6.dex */
public interface BiddingRequestCallback {
    void fail(int i, String str);

    void success(String str, int i, BidResponseModel bidResponseModel);
}
