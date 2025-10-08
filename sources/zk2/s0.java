package zk2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445774d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(FinderLiveShopHotSellView finderLiveShopHotSellView) {
        super(0);
        this.f445774d = finderLiveShopHotSellView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f445774d.getContext().getResources().getDimensionPixelOffset(R.dimen.f36550dv));
    }
}
