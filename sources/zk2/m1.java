package zk2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;

/* loaded from: classes3.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer) {
        super(0);
        this.f445650d = finderLiveShopPromoteContainer;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(this.f445650d.getContext().getResources().getDimensionPixelOffset(R.dimen.dv));
    }
}
