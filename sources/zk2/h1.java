package zk2;

import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;

/* loaded from: classes3.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(FinderLiveShopHotSellView finderLiveShopHotSellView) {
        super(0);
        this.f445539d = finderLiveShopHotSellView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveGiftTextView finderLiveGiftTextView = this.f445539d.f118867n;
        if (finderLiveGiftTextView == null) {
            return null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(finderLiveGiftTextView, "scaleX", 1.1f, 1.0f).setDuration(83L);
        duration.setStartDelay(125L);
        return duration;
    }
}
