package ys1;

import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.downloader_app.ui.BottomEntranceView;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;

/* loaded from: classes9.dex */
public class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ BottomEntranceView f439146d;

    public a(BottomEntranceView bottomEntranceView) {
        this.f439146d = bottomEntranceView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i16 = BottomEntranceView.f91982i;
        BottomEntranceView bottomEntranceView = this.f439146d;
        if (bottomEntranceView.getVisibility() == 8) {
            return;
        }
        for (ViewParent parent = bottomEntranceView.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TaskListView) {
                int iComputeVerticalScrollRange = ((TaskListView) parent).computeVerticalScrollRange();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) bottomEntranceView.getLayoutParams();
                int i17 = bottomEntranceView.f91987h;
                if (iComputeVerticalScrollRange < i17) {
                    layoutParams.topMargin += i17 - iComputeVerticalScrollRange;
                    bottomEntranceView.setLayoutParams(layoutParams);
                } else if (iComputeVerticalScrollRange > i17) {
                    int i18 = layoutParams.topMargin;
                    int i19 = bottomEntranceView.f91986g;
                    if (i18 > i19) {
                        layoutParams.topMargin = i18 - (iComputeVerticalScrollRange - i17);
                        bottomEntranceView.setLayoutParams(layoutParams);
                    } else if (i18 < i19) {
                        layoutParams.topMargin = i19;
                        bottomEntranceView.setLayoutParams(layoutParams);
                    }
                }
                int i26 = layoutParams.topMargin;
                return;
            }
        }
    }
}
