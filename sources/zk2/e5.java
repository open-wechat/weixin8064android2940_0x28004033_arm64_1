package zk2;

import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPanel;

/* loaded from: classes3.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingPanel f445490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(FinderLiveShoppingPanel finderLiveShoppingPanel) {
        super(0);
        this.f445490d = finderLiveShoppingPanel;
    }

    @Override // di5.a
    public Object invoke() {
        return ObjectAnimator.ofFloat(this.f445490d.getMaskView(), "alpha", 1.0f, 0.0f);
    }
}
