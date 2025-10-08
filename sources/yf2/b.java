package yf2;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes9.dex */
public abstract class b implements ViewPager.OnPageChangeListener, a {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f435353d;

    /* renamed from: e, reason: collision with root package name */
    public final List f435354e;

    /* renamed from: f, reason: collision with root package name */
    public int f435355f;

    /* renamed from: g, reason: collision with root package name */
    public int f435356g;

    public b(MMActivity activity, List fragments) {
        o.g(activity, "activity");
        o.g(fragments, "fragments");
        this.f435353d = activity;
        this.f435354e = fragments;
        this.f435355f = -1;
        this.f435356g = -1;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        m2.j(FinderFragmentChangeObserver.TAG, "onPageScrollStateChanged position:" + i16, null);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        int i17 = this.f435355f;
        List list = this.f435354e;
        if (i17 != i16) {
            int i18 = 0;
            AbsNearByFragment absNearByFragment = null;
            for (Object obj : list) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                AbsNearByFragment absNearByFragment2 = (AbsNearByFragment) obj;
                if (i16 == i18) {
                    absNearByFragment = absNearByFragment2;
                } else if (this.f435355f == i18) {
                    absNearByFragment2.U();
                    a(false, i18, absNearByFragment2);
                }
                i18 = i19;
            }
            i(this.f435355f, i16, this.f435356g, ((AbsNearByFragment) list.get(i16)).f114546p);
            if (absNearByFragment != null) {
                absNearByFragment.T();
                a(true, i16, absNearByFragment);
            }
        }
        this.f435355f = i16;
        this.f435356g = ((AbsNearByFragment) list.get(i16)).f114546p;
    }
}
