package zk2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;

/* loaded from: classes3.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer) {
        super(0);
        this.f445775d = finderLiveShopPromoteContainer;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLiveShopHotSellView) this.f445775d.getContainer().findViewById(R.id.h1r);
    }
}
