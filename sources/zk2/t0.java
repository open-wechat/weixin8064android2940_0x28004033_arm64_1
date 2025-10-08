package zk2;

import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445795d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(FinderLiveShopHotSellView finderLiveShopHotSellView) {
        super(0);
        this.f445795d = finderLiveShopHotSellView;
    }

    @Override // di5.a
    public Object invoke() {
        MMPAGView mMPAGView = this.f445795d.f118864h;
        if (mMPAGView == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(mMPAGView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(r0.f118869p.f445728a);
        return objectAnimatorOfFloat;
    }
}
