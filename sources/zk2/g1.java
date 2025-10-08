package zk2;

import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;

/* loaded from: classes3.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445516d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(FinderLiveShopHotSellView finderLiveShopHotSellView) {
        super(0);
        this.f445516d = finderLiveShopHotSellView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveGiftTextView finderLiveGiftTextView = this.f445516d.f118867n;
        if (finderLiveGiftTextView != null) {
            return ObjectAnimator.ofFloat(finderLiveGiftTextView, "scaleX", 0.0f, 1.1f).setDuration(125L);
        }
        return null;
    }
}
