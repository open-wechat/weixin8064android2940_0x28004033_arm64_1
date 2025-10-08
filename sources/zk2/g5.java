package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPanel;

/* loaded from: classes3.dex */
public final class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingPanel f445535d;

    public g5(FinderLiveShoppingPanel finderLiveShoppingPanel) {
        this.f445535d = finderLiveShoppingPanel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveShoppingPanel finderLiveShoppingPanel = this.f445535d;
        finderLiveShoppingPanel.setEnableNestScrolled(finderLiveShoppingPanel.f118893u);
    }
}
