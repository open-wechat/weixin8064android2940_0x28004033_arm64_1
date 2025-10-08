package zl2;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;

/* loaded from: classes2.dex */
public final class s0 extends po2.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new p0(this);
    }

    @Override // po2.h, com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        androidx.appcompat.app.b supportActionBar = getActivity().getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        ViewPager viewPager = this.f125650h;
        if (viewPager instanceof FinderViewPager) {
            ((FinderViewPager) viewPager).setEnableViewPagerScroll(true);
        }
        if (M3().size() <= 1) {
            FinderTabLayout finderTabLayout = this.f329202v;
            if (finderTabLayout != null) {
                finderTabLayout.setSelectedTabIndicatorColor(getColor(R.color.a9e));
            }
            FinderTabLayout finderTabLayout2 = this.f329202v;
            if (finderTabLayout2 != null) {
                finderTabLayout2.setSelectedTabIndicatorHeight(0);
            }
        }
        this.f125647e = false;
    }
}
