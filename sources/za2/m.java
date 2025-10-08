package za2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.AssetManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import ba2.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import org.json.JSONException;
import s65.i2;
import s65.k2;
import s65.x5;
import wa2.m0;
import wa2.n0;
import wa2.o0;
import x52.nl;

/* loaded from: classes14.dex */
public abstract class m extends gb2.m implements View.OnClickListener {
    public TextView A;
    public ImageView B;
    public TextView C;
    public TextView D;
    public ViewGroup E;
    public TextView F;

    /* renamed from: t */
    public boolean f443085t;

    /* renamed from: u */
    public MMPAGView f443086u;

    /* renamed from: v */
    public FrameLayout f443087v;

    /* renamed from: w */
    public WeImageView f443088w;

    /* renamed from: x */
    public ViewGroup f443089x;

    /* renamed from: y */
    public ViewGroup f443090y;

    /* renamed from: z */
    public ImageView f443091z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 1);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        S();
        setClipChildren(false);
        setClipToPadding(false);
        k2 k2Var = k2.f352543a;
        getFinderLiveMicStateAudioWaveIcon();
        i2[] i2VarArr = i2.f352507d;
        getFinderLiveMicStateAudioWaveIcon().o(nl.f420402a.a(x5.f352710y0));
        MMPAGView finderLiveMicStateAudioWaveIcon = getFinderLiveMicStateAudioWaveIcon();
        AssetManager assets = context.getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        finderLiveMicStateAudioWaveIcon.k(assets, "finder_live_link_mic_wave.pag");
        getFinderLiveMicStateAudioWaveIcon().setRepeatCount(-1);
        addView(getRoot());
        if (pluginAbility.K() == n0.f390170d) {
            getRoot().setOnClickListener(this);
            getFinderLiveMicMuteIcon().setOnClickListener(this);
        }
    }

    private final TextView getMicTagTextView() {
        return this.F;
    }

    @Override // gb2.m
    public void I() {
        if (A()) {
            return;
        }
        super.I();
    }

    @Override // gb2.m
    public void L() throws Throwable {
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            v(getNickTextView());
            t(getAvatarView());
            q(getAudioBgView());
            f(bindLinkMicUser.f422732n, bindLinkMicUser.f422740v, false);
            M(getMicHeartTextView());
            s(getMicTagTextView());
            u(getMicUserLevelTextView(), ud2.i2.f372284g);
        }
        if (z()) {
            getMicHeartTextView().setOnClickListener(this);
            setTouchDelegate(getMicHeartTextView());
        }
    }

    public abstract void S();

    @Override // cb2.m
    public void a() {
        m2.j(getTAG(), "onGiftgiAnimationStart", null);
    }

    @Override // cb2.m
    public void d() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
    }

    public void e() {
        M(getMicHeartTextView());
    }

    @Override // gb2.m, wa2.l0
    public void f(boolean z16, int i16, boolean z17) {
        super.f(z16, i16, z17);
        if (A() || (E() && getPluginAbility().Y().C())) {
            getMicAudioWaveIcon().setVisibility(8);
            getMicAudioWaveIcon().n();
            getMicMuteIcon().setVisibility(0);
            return;
        }
        getMicMuteIcon().setVisibility(8);
        if (this.f443085t != z16) {
            m2.j(getTAG(), "notifyMicUserTalkingState notTalking:" + z16 + " lastNotTalking: " + this.f443085t, null);
            this.f443085t = z16;
            if (z16) {
                getMicAudioWaveIcon().n();
                getMicAudioWaveIcon().setVisibility(8);
            } else {
                getMicAudioWaveIcon().setVisibility(0);
                getMicAudioWaveIcon().g();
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

    public ImageView getAudioBgView() {
        return getFinderLiveMicStateAudioBg();
    }

    public ImageView getAvatarView() {
        return getFinderLiveMicStateAudioAvatar();
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    public final ViewGroup getFinderLiveLuckyMoneyBubbleUiRoot() {
        ViewGroup viewGroup = this.E;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveLuckyMoneyBubbleUiRoot");
        throw null;
    }

    public final TextView getFinderLiveMicHeartText() {
        TextView textView = this.C;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicHeartText");
        throw null;
    }

    public final FrameLayout getFinderLiveMicMuteIcon() {
        FrameLayout frameLayout = this.f443087v;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIcon");
        throw null;
    }

    public final WeImageView getFinderLiveMicMuteIconWe() {
        WeImageView weImageView = this.f443088w;
        if (weImageView != null) {
            return weImageView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIconWe");
        throw null;
    }

    public final ViewGroup getFinderLiveMicNewNormalMicGiftItemLayout() {
        ViewGroup viewGroup = this.f443090y;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveMicNewNormalMicGiftItemLayout");
        throw null;
    }

    public final ImageView getFinderLiveMicStateAudioAvatar() {
        ImageView imageView = this.f443091z;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicStateAudioAvatar");
        throw null;
    }

    public final ImageView getFinderLiveMicStateAudioBg() {
        ImageView imageView = this.B;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicStateAudioBg");
        throw null;
    }

    public final TextView getFinderLiveMicStateAudioName() {
        TextView textView = this.A;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicStateAudioName");
        throw null;
    }

    public final MMPAGView getFinderLiveMicStateAudioWaveIcon() {
        MMPAGView mMPAGView = this.f443086u;
        if (mMPAGView != null) {
            return mMPAGView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicStateAudioWaveIcon");
        throw null;
    }

    public final TextView getFinderLiveMicTagText() {
        return this.F;
    }

    public final TextView getFinderLiveMicUserLevel() {
        TextView textView = this.D;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicUserLevel");
        throw null;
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

    public MMPAGView getMicAudioWaveIcon() {
        return getFinderLiveMicStateAudioWaveIcon();
    }

    @Override // gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    public TextView getMicHeartTextView() {
        return getFinderLiveMicHeartText();
    }

    public FrameLayout getMicMuteIcon() {
        return getFinderLiveMicMuteIcon();
    }

    public TextView getMicUserLevelTextView() {
        return getFinderLiveMicUserLevel();
    }

    public TextView getNickTextView() {
        return getFinderLiveMicStateAudioName();
    }

    public final ViewGroup getRoot() {
        ViewGroup viewGroup = this.f443089x;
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveMicBaseCoverAudioWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            H();
        } else {
            int id7 = getFinderLiveMicMuteIcon().getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                J();
            } else {
                int id8 = getMicHeartTextView().getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    if (getMicHeartTextView().getVisibility() == 0) {
                        F();
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveMicBaseCoverAudioWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMicAudioWaveIcon().setVisibility(8);
        getMicAudioWaveIcon().n();
    }

    public final void setFinderLiveLuckyMoneyBubbleUiRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.E = viewGroup;
    }

    public final void setFinderLiveMicHeartText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.C = textView;
    }

    public final void setFinderLiveMicMuteIcon(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.f443087v = frameLayout;
    }

    public final void setFinderLiveMicMuteIconWe(WeImageView weImageView) {
        kotlin.jvm.internal.o.g(weImageView, "<set-?>");
        this.f443088w = weImageView;
    }

    public final void setFinderLiveMicNewNormalMicGiftItemLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443090y = viewGroup;
    }

    public final void setFinderLiveMicStateAudioAvatar(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.f443091z = imageView;
    }

    public final void setFinderLiveMicStateAudioBg(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.B = imageView;
    }

    public final void setFinderLiveMicStateAudioName(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.A = textView;
    }

    public final void setFinderLiveMicStateAudioWaveIcon(MMPAGView mMPAGView) {
        kotlin.jvm.internal.o.g(mMPAGView, "<set-?>");
        this.f443086u = mMPAGView;
    }

    public final void setFinderLiveMicTagText(TextView textView) {
        this.F = textView;
    }

    public final void setFinderLiveMicUserLevel(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.D = textView;
    }

    public final void setRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443089x = viewGroup;
    }
}
