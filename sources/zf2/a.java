package zf2;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.finder.view.FinderViewPager;

/* loaded from: classes9.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f444593a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderViewPager f444594b;

    public a(LinearLayout linearLayout, LinearLayout linearLayout2, FinderViewPager finderViewPager) {
        this.f444593a = linearLayout;
        this.f444594b = finderViewPager;
    }

    @Override // q5.a
    public View h() {
        return this.f444593a;
    }
}
