package ym2;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.video.autoplay.FinderMultiFlowVideoAutoPlayManager;

/* loaded from: classes2.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderMultiFlowVideoAutoPlayManager f437838d;

    /* renamed from: e */
    public final /* synthetic */ FrameLayout.LayoutParams f437839e;

    public s(FinderMultiFlowVideoAutoPlayManager finderMultiFlowVideoAutoPlayManager, FrameLayout.LayoutParams layoutParams) {
        this.f437838d = finderMultiFlowVideoAutoPlayManager;
        this.f437839e = layoutParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderMultiFlowVideoAutoPlayManager finderMultiFlowVideoAutoPlayManager = this.f437838d;
        finderMultiFlowVideoAutoPlayManager.f122997u.setEmpty();
        finderMultiFlowVideoAutoPlayManager.f122987h.getGlobalVisibleRect(finderMultiFlowVideoAutoPlayManager.f122997u);
        this.f437839e.topMargin = (int) (finderMultiFlowVideoAutoPlayManager.f122997u.top + (finderMultiFlowVideoAutoPlayManager.f122987h.getHeight() * 0.3f));
    }
}
