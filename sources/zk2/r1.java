package zk2;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;

/* loaded from: classes3.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer) {
        super(0);
        this.f445755d = finderLiveShopPromoteContainer;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveShopPromoteContainer finderLiveShopPromoteContainer = this.f445755d;
        return LayoutInflater.from(finderLiveShopPromoteContainer.getContext()).inflate(R.layout.az6, (ViewGroup) finderLiveShopPromoteContainer, true);
    }
}
