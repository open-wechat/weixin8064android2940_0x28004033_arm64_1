package y92;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.panel.FinderLiveMicGiftMemberPanelTabView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.TopRoundCornerConstraintLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import md2.k4;
import md2.n4;
import org.json.JSONException;
import x52.nl;
import yc2.a4;

/* loaded from: classes3.dex */
public final class w extends com.tencent.mm.plugin.finder.live.widget.f implements q2 {

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f433204h;

    /* renamed from: i, reason: collision with root package name */
    public v72.e0 f433205i;

    /* renamed from: m, reason: collision with root package name */
    public TabLayout f433206m;

    /* renamed from: n, reason: collision with root package name */
    public ViewPager f433207n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f433208o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f433209p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f433210q;

    /* renamed from: r, reason: collision with root package name */
    public final int f433211r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(context, false, n4.f304135e, false, 8, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f433204h = basePlugin;
        this.f433210q = oh5.h.a(new s(this));
        int iN = ((int) (nk.b(a3.f181960a).y * (nl.f420402a.n() / 100.0f))) - nk.c(context);
        this.f433211r = iN;
        v72.e0 e0Var = this.f433205i;
        if (e0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = e0Var.f379681a.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iN;
        }
        this.f111735g.c(null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void a() {
        m92.h memberAdapter;
        super.a();
        ViewPager viewPager = this.f433207n;
        if (viewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        g4.w1 w1Var = new g4.w1(viewPager);
        while (w1Var.hasNext()) {
            View view = (View) w1Var.next();
            FinderLiveMicGiftMemberPanelTabView finderLiveMicGiftMemberPanelTabView = view instanceof FinderLiveMicGiftMemberPanelTabView ? (FinderLiveMicGiftMemberPanelTabView) view : null;
            if (finderLiveMicGiftMemberPanelTabView != null && (memberAdapter = finderLiveMicGiftMemberPanelTabView.getMemberAdapter()) != null) {
                memberAdapter.f303644p.clear();
                memberAdapter.notifyDataSetChanged();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.deu;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.f6b;
        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.f6b);
        if (weImageView != null) {
            i16 = R.id.f6c;
            FrameLayout frameLayout = (FrameLayout) q5.b.a(rootView, R.id.f6c);
            if (frameLayout != null) {
                TopRoundCornerConstraintLayout topRoundCornerConstraintLayout = (TopRoundCornerConstraintLayout) rootView;
                i16 = R.id.f8x;
                TextView textView = (TextView) q5.b.a(rootView, R.id.f8x);
                if (textView != null) {
                    i16 = R.id.qz6;
                    ImageView imageView = (ImageView) q5.b.a(rootView, R.id.qz6);
                    if (imageView != null) {
                        i16 = R.id.r1b;
                        TabLayout tabLayout = (TabLayout) q5.b.a(rootView, R.id.r1b);
                        if (tabLayout != null) {
                            i16 = R.id.r1p;
                            ViewPager viewPager = (ViewPager) q5.b.a(rootView, R.id.r1p);
                            if (viewPager != null) {
                                this.f433205i = new v72.e0(topRoundCornerConstraintLayout, weImageView, frameLayout, topRoundCornerConstraintLayout, textView, imageView, tabLayout, viewPager);
                                weImageView.setOnClickListener(new t(this));
                                v72.e0 e0Var = this.f433205i;
                                if (e0Var == null) {
                                    kotlin.jvm.internal.o.o("uiBinding");
                                    throw null;
                                }
                                TabLayout tlLinkMicContributor = e0Var.f379684d;
                                kotlin.jvm.internal.o.f(tlLinkMicContributor, "tlLinkMicContributor");
                                this.f433206m = tlLinkMicContributor;
                                v72.e0 e0Var2 = this.f433205i;
                                if (e0Var2 == null) {
                                    kotlin.jvm.internal.o.o("uiBinding");
                                    throw null;
                                }
                                ViewPager vpLinkMicContributor = e0Var2.f379685e;
                                kotlin.jvm.internal.o.f(vpLinkMicContributor, "vpLinkMicContributor");
                                this.f433207n = vpLinkMicContributor;
                                v72.e0 e0Var3 = this.f433205i;
                                if (e0Var3 == null) {
                                    kotlin.jvm.internal.o.o("uiBinding");
                                    throw null;
                                }
                                TextView finderLiveMainTitleText = e0Var3.f379682b;
                                kotlin.jvm.internal.o.f(finderLiveMainTitleText, "finderLiveMainTitleText");
                                this.f433208o = finderLiveMainTitleText;
                                v72.e0 e0Var4 = this.f433205i;
                                if (e0Var4 == null) {
                                    kotlin.jvm.internal.o.o("uiBinding");
                                    throw null;
                                }
                                ImageView ivBgPkRanklist = e0Var4.f379683c;
                                kotlin.jvm.internal.o.f(ivBgPkRanklist, "ivBgPkRanklist");
                                this.f433209p = ivBgPkRanklist;
                                TextView textView2 = this.f433208o;
                                if (textView2 != null) {
                                    sj.a(textView2);
                                    return;
                                } else {
                                    kotlin.jvm.internal.o.o("tvTitle");
                                    throw null;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    public final void w(xd2.p pVar, boolean z16) {
        String strConcat;
        String str = pVar.f422722d;
        if (str == null) {
            str = "";
        }
        if (!(str.length() > 10)) {
            str = null;
        }
        if (str == null || (strConcat = wk5.p0.y0(str, 10).concat("...")) == null) {
            strConcat = pVar.f422722d;
        }
        TabLayout tabLayout = this.f433206m;
        if (tabLayout == null) {
            kotlin.jvm.internal.o.o("tabLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(tabLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicGiftMemberPanelWidget", "openPanelForSingleUser", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/FinderLiveLinkMicUser;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        tabLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(tabLayout, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicGiftMemberPanelWidget", "openPanelForSingleUser", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/FinderLiveLinkMicUser;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView = this.f433209p;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("ivBgPkRanklist");
            throw null;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(imageView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicGiftMemberPanelWidget", "openPanelForSingleUser", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/FinderLiveLinkMicUser;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(imageView, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicGiftMemberPanelWidget", "openPanelForSingleUser", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/FinderLiveLinkMicUser;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Context context = this.f111732d;
        if (z16) {
            TextView textView = this.f433208o;
            if (textView == null) {
                kotlin.jvm.internal.o.o("tvTitle");
                throw null;
            }
            textView.setText(context.getString(R.string.m3f, strConcat));
        } else {
            TextView textView2 = this.f433208o;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("tvTitle");
                throw null;
            }
            textView2.setText(context.getString(R.string.m3b, strConcat));
        }
        y(pVar, ph5.p0.f327427d, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x022d, code lost:
    
        if ((!r2.isEmpty()) != false) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Type inference failed for: r12v1, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.tencent.mm.plugin.finder.live.widget.f, y92.w] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(qa2.k r26, xd2.p r27) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.w.x(qa2.k, xd2.p):void");
    }

    public final void y(xd2.p pVar, List list, xd2.p pVar2) throws JSONException, Resources.NotFoundException {
        ViewPager viewPager = this.f433207n;
        if (viewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        viewPager.setAdapter(new k(this.f433204h, pVar, list, this));
        ViewPager viewPager2 = this.f433207n;
        if (viewPager2 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        viewPager2.setOffscreenPageLimit(list.size() - 1);
        TabLayout tabLayout = this.f433206m;
        if (tabLayout == null) {
            kotlin.jvm.internal.o.o("tabLayout");
            throw null;
        }
        ViewPager viewPager3 = this.f433207n;
        if (viewPager3 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        tabLayout.setupWithViewPager(viewPager3);
        if (pVar2 != null) {
            Iterator it = list.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                } else if (kotlin.jvm.internal.o.b(((xd2.p) it.next()).f422719a, pVar2.f422719a)) {
                    break;
                } else {
                    i16++;
                }
            }
            Integer numValueOf = Integer.valueOf(i16);
            if (!(numValueOf.intValue() != -1)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                ViewPager viewPager4 = this.f433207n;
                if (viewPager4 == null) {
                    kotlin.jvm.internal.o.o("viewPager");
                    throw null;
                }
                viewPager4.setCurrentItem(iIntValue);
            }
        }
        ViewPager viewPager5 = this.f433207n;
        if (viewPager5 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        viewPager5.addOnPageChangeListener(new v(this));
        if (k4.f304092a.A1()) {
            yc2.m2 m2Var = yc2.m2.F;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 33 ", null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var, "", -1, -1);
            return;
        }
        a4 a4Var = a4.G;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportLink21084 action: 30", null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Xd((yc2.p0) mVarC, a4Var, null, 0, 6, null);
    }
}
