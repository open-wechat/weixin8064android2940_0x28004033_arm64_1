package za2;

import ah0.v;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import ba2.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import org.json.JSONException;
import wa2.m0;
import wa2.n0;
import wa2.o0;

/* loaded from: classes14.dex */
public abstract class o extends gb2.m implements View.OnClickListener {
    public ViewGroup A;
    public TextView B;

    /* renamed from: t */
    public FrameLayout f443093t;

    /* renamed from: u */
    public WeImageView f443094u;

    /* renamed from: v */
    public ViewGroup f443095v;

    /* renamed from: w */
    public ViewGroup f443096w;

    /* renamed from: x */
    public TextView f443097x;

    /* renamed from: y */
    public TextView f443098y;

    /* renamed from: z */
    public TextView f443099z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 2);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        U();
        addView(getRoot());
        if (pluginAbility.K() == n0.f390170d) {
            getFinderLiveVideoLinkBottomBarName().setOnClickListener(this);
            getClickRoot().setOnClickListener(this);
            getFinderLiveMicMuteIcon().setOnClickListener(this);
        }
    }

    public final TextView getMicTagTextView() {
        return this.B;
    }

    @Override // gb2.m
    public boolean B() {
        return true;
    }

    @Override // gb2.m
    public void L() {
        v.V(new n(this));
    }

    public void T() {
        TextView textView = this.f443099z;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public abstract void U();

    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V() {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: za2.o.V():void");
    }

    public void a() {
        m2.j(getTAG(), "onGiftAnimationStart", null);
    }

    public void d() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
    }

    public void e() {
        M(this.f443098y);
    }

    @Override // gb2.m, wa2.l0
    public void f(boolean z16, int i16, boolean z17) {
        ViewParent parent;
        super.f(z16, i16, z17);
        if (A() || (E() && getPluginAbility().Y().C())) {
            getFinderLiveMicMuteIcon().setVisibility(0);
        } else {
            getFinderLiveMicMuteIcon().setVisibility(8);
            T();
        }
        TextView textView = this.f443099z;
        if ((textView != null && textView.getVisibility() == 0) && getFinderLiveMicMuteIcon().getVisibility() == 0) {
            measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            if (getMeasuredWidth() >= getWidth()) {
                getFinderLiveMicMuteIcon().setVisibility(0);
                TextView textView2 = this.f443099z;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                TextView textView3 = this.f443099z;
                if (textView3 == null || (parent = textView3.getParent()) == null) {
                    return;
                }
                parent.requestLayout();
            }
        }
    }

    @Override // wa2.l0
    public void g() {
        s(getMicTagTextView());
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    public ViewGroup getClickRoot() {
        return getRoot();
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    public final ViewGroup getFinderLiveLuckyMoneyBubbleUiRoot() {
        ViewGroup viewGroup = this.A;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveLuckyMoneyBubbleUiRoot");
        throw null;
    }

    public final TextView getFinderLiveMicHeartText() {
        return this.f443098y;
    }

    public final FrameLayout getFinderLiveMicMuteIcon() {
        FrameLayout frameLayout = this.f443093t;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIcon");
        throw null;
    }

    public final WeImageView getFinderLiveMicMuteIconWe() {
        WeImageView weImageView = this.f443094u;
        if (weImageView != null) {
            return weImageView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIconWe");
        throw null;
    }

    public final ViewGroup getFinderLiveMicNewNormalMicGiftItemLayout() {
        ViewGroup viewGroup = this.f443096w;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveMicNewNormalMicGiftItemLayout");
        throw null;
    }

    public final TextView getFinderLiveMicTagText() {
        return this.B;
    }

    public final TextView getFinderLiveVideoLinkBottomBarName() {
        TextView textView = this.f443097x;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveVideoLinkBottomBarName");
        throw null;
    }

    public final TextView getFinderLiveVideoLinkBottomBarUserLevel() {
        return this.f443099z;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        return getFinderLiveMicNewNormalMicGiftItemLayout();
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        m2.j(getTAG(), "getLuckyMoneyRootView", null);
        return getFinderLiveLuckyMoneyBubbleUiRoot();
    }

    @Override // gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    public final ViewGroup getRoot() {
        ViewGroup viewGroup = this.f443095v;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    public void h() {
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView == null) {
            return;
        }
        giftRootView.setVisibility(8);
    }

    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveMicBaseCoverVideoWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = getFinderLiveVideoLinkBottomBarName().getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            V();
        } else {
            int id7 = getClickRoot().getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                H();
            } else {
                int id8 = getFinderLiveMicMuteIcon().getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    J();
                } else {
                    TextView textView = this.f443098y;
                    if (kotlin.jvm.internal.o.b(numValueOf, textView != null ? Integer.valueOf(textView.getId()) : null)) {
                        TextView textView2 = this.f443098y;
                        boolean z16 = false;
                        if (textView2 != null) {
                            if (textView2.getVisibility() == 0) {
                                z16 = true;
                            }
                        }
                        if (z16) {
                            F();
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveMicBaseCoverVideoWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setFinderLiveLuckyMoneyBubbleUiRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.A = viewGroup;
    }

    public final void setFinderLiveMicHeartText(TextView textView) {
        this.f443098y = textView;
    }

    public final void setFinderLiveMicMuteIcon(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.f443093t = frameLayout;
    }

    public final void setFinderLiveMicMuteIconWe(WeImageView weImageView) {
        kotlin.jvm.internal.o.g(weImageView, "<set-?>");
        this.f443094u = weImageView;
    }

    public final void setFinderLiveMicNewNormalMicGiftItemLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443096w = viewGroup;
    }

    public final void setFinderLiveMicTagText(TextView textView) {
        this.B = textView;
    }

    public final void setFinderLiveVideoLinkBottomBarName(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.f443097x = textView;
    }

    public final void setFinderLiveVideoLinkBottomBarUserLevel(TextView textView) {
        this.f443099z = textView;
    }

    public final void setRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443095v = viewGroup;
    }
}
