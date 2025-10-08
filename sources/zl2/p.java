package zl2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import pp2.ia;

/* loaded from: classes2.dex */
public final class p extends po2.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new m(this);
    }

    @Override // po2.h, com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void g4(int i16, boolean z16) {
        super.g4(i16, z16);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        l lVar = (l) d05.z.f207384a.a(activity).e(l.class);
        if (lVar != null) {
            boolean z17 = (i16 == 0 || i16 == 1 || i16 == 2 || i16 == 3) && ((Number) ((o32.g) ((oh5.n) a20.W7).getValue()).p()).intValue() == 1;
            boolean zIsTeenMode = ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
            m2.j("Finder.FinderMixCellSearchUIC", "enableSearch: isEnable=" + z17 + ", isInTeenMode=" + zIsTeenMode, null);
            View view = lVar.f446099d;
            if (view == null) {
                return;
            }
            int i17 = (!z17 || zIsTeenMode) ? 8 : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/uic/FinderMixCellSearchUIC", "enableSearch", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/uic/FinderMixCellSearchUIC", "enableSearch", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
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
            ((FinderViewPager) viewPager).setEnableSrollHorizontally(false);
        }
        this.f125647e = false;
        TextView textView = (TextView) findViewById(R.id.qll);
        if (textView != null) {
            sj.a(textView);
        }
        FinderTabUIC.h4(this, 0, false, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
