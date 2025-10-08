package zk2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;

/* loaded from: classes3.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445821d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer) {
        super(0);
        this.f445821d = finderLiveShopPromoteContainer;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f445821d.getContainer().findViewById(R.id.lcd);
    }
}
