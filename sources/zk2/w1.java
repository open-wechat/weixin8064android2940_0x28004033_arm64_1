package zk2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;

/* loaded from: classes3.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445831d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer) {
        super(0);
        this.f445831d = finderLiveShopPromoteContainer;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLiveOnliveWidget) this.f445831d.getContainer().findViewById(R.id.lcc);
    }
}
