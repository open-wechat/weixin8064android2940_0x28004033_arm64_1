package zk2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPanel;

/* loaded from: classes3.dex */
public final class c5 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingPanel f445449d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f445450e;

    public c5(FinderLiveShoppingPanel finderLiveShoppingPanel, di5.a aVar) {
        this.f445449d = finderLiveShoppingPanel;
        this.f445450e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderLiveShoppingPanel finderLiveShoppingPanel = this.f445449d;
        finderLiveShoppingPanel.setShowing(false);
        di5.l onVisibilityListener = finderLiveShoppingPanel.getOnVisibilityListener();
        if (onVisibilityListener != null) {
            onVisibilityListener.invoke(Boolean.FALSE);
        }
        di5.a aVar = this.f445450e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
