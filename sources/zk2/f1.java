package zk2;

import android.animation.AnimatorSet;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;

/* loaded from: classes3.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445504d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(FinderLiveShopHotSellView finderLiveShopHotSellView) {
        super(0);
        this.f445504d = finderLiveShopHotSellView;
    }

    @Override // di5.a
    public Object invoke() {
        AnimatorSet animatorSet = new AnimatorSet();
        FinderLiveShopHotSellView finderLiveShopHotSellView = this.f445504d;
        FinderLiveGiftTextView finderLiveGiftTextView = finderLiveShopHotSellView.f118867n;
        if (finderLiveGiftTextView != null) {
            finderLiveGiftTextView.setPivotX(0.0f);
            finderLiveGiftTextView.setPivotY(finderLiveGiftTextView.getMeasuredHeight());
        }
        animatorSet.playTogether(finderLiveShopHotSellView.getSellNumScalex1(), finderLiveShopHotSellView.getSellNumScaley1(), finderLiveShopHotSellView.getSellNumScalex2(), finderLiveShopHotSellView.getSellNumScaley2(), finderLiveShopHotSellView.getSellNumAlpha1());
        return animatorSet;
    }
}
