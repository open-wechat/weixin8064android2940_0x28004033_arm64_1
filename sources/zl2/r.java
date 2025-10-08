package zl2;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.view.pb;
import com.tencent.mm.ui.component.UIComponent;
import pp2.e8;

/* loaded from: classes2.dex */
public final class r extends UIComponent implements e8 {

    /* renamed from: d, reason: collision with root package name */
    public FinderLikeDrawer f446134d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        FinderLikeDrawer finderLikeDrawer = this.f446134d;
        boolean z16 = false;
        if (finderLikeDrawer != null && finderLikeDrawer.q()) {
            z16 = true;
        }
        if (!z16) {
            return super.onBackPressed();
        }
        FinderLikeDrawer finderLikeDrawer2 = this.f446134d;
        if (finderLikeDrawer2 != null) {
            finderLikeDrawer2.u();
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        int iIndexOfChild;
        pb pbVar = FinderLikeDrawer.D;
        FinderLikeDrawer finderLikeDrawer = this.f446134d;
        if (finderLikeDrawer == null) {
            Activity context = getContext();
            Activity context2 = getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            Window window = ((AppCompatActivity) context2).getWindow();
            kotlin.jvm.internal.o.f(window, "getWindow(...)");
            FinderLikeDrawer finderLikeDrawerA = pbVar.a(context, window, 2, true);
            this.f446134d = finderLikeDrawerA;
            finderLikeDrawerA.setChangeBackgroundAlpha(true);
            FinderLikeDrawer finderLikeDrawer2 = this.f446134d;
            if (finderLikeDrawer2 == null) {
                return;
            }
            finderLikeDrawer2.setBackgroundColorRes(R.color.UN_BW_0_Alpha_0_5);
            return;
        }
        Activity context3 = getContext();
        kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Window window2 = ((AppCompatActivity) context3).getWindow();
        if (window2 != null) {
            View decorView = window2.getDecorView();
            FrameLayout frameLayout = decorView instanceof FrameLayout ? (FrameLayout) decorView : null;
            if (frameLayout == null || (iIndexOfChild = frameLayout.indexOfChild(finderLikeDrawer)) <= 0 || iIndexOfChild == frameLayout.getChildCount() - 1) {
                return;
            }
            frameLayout.removeView(finderLikeDrawer);
            frameLayout.addView(finderLikeDrawer);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        FinderLikeDrawer finderLikeDrawer = this.f446134d;
        if (finderLikeDrawer != null) {
            finderLikeDrawer.u();
        }
        this.f446134d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
