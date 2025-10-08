package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;

/* loaded from: classes3.dex */
public final class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f445638e;

    public l1(FinderLiveShopHotSellView finderLiveShopHotSellView, int i16) {
        this.f445637d = finderLiveShopHotSellView;
        this.f445638e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f445637d.f118872s == 5) {
            this.f445637d.o(this.f445638e);
        }
    }
}
