package zk2;

import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPanel;

/* loaded from: classes3.dex */
public final class f5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingPanel f445510d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(FinderLiveShoppingPanel finderLiveShoppingPanel) {
        super(0);
        this.f445510d = finderLiveShoppingPanel;
    }

    @Override // di5.a
    public Object invoke() {
        return ObjectAnimator.ofFloat(this.f445510d.getMaskView(), "alpha", 0.0f, 1.0f);
    }
}
