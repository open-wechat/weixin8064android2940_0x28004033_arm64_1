package za2;

import ah0.v;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import md2.k4;
import org.json.JSONException;
import qb2.h4;
import v72.e1;
import v72.n1;
import va2.j0;
import va2.k0;
import wa2.m0;
import wa2.n0;
import wa2.o0;
import yc2.f4;

/* loaded from: classes14.dex */
public abstract class f extends gb2.m implements View.OnClickListener {
    public s A;
    public ImageView B;
    public TextView C;
    public TextView D;
    public ViewGroup E;
    public ViewGroup F;
    public Drawable G;
    public final Drawable H;
    public final Drawable I;

    /* renamed from: J */
    public final Drawable f443060J;

    /* renamed from: t */
    public boolean f443061t;

    /* renamed from: u */
    public FrameLayout f443062u;

    /* renamed from: v */
    public WeImageView f443063v;

    /* renamed from: w */
    public ab2.c f443064w;

    /* renamed from: x */
    public ViewGroup f443065x;

    /* renamed from: y */
    public ViewGroup f443066y;

    /* renamed from: z */
    public TextView f443067z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 1);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        this.H = context.getResources().getDrawable(R.color.af4);
        this.I = context.getResources().getDrawable(R.color.af6);
        this.f443060J = context.getResources().getDrawable(R.color.af5);
        k0 k0Var = (k0) this;
        v72.i iVarA = v72.i.a(ad.b(k0Var.getContext()), k0Var, false);
        RipperAnimateView ripperAnimateView = iVarA.f379756k;
        k0Var.K = ripperAnimateView;
        if (ripperAnimateView != null) {
            ripperAnimateView.b(k0Var.getService().a());
        }
        k0Var.setWaveViewCallback(new j0(k0Var));
        FrameLayout finderLiveMicMuteIcon = iVarA.f379750e;
        kotlin.jvm.internal.o.f(finderLiveMicMuteIcon, "finderLiveMicMuteIcon");
        k0Var.setFinderLiveMicMuteIcon(finderLiveMicMuteIcon);
        WeImageView finderLiveMicMuteIconWe = iVarA.f379751f;
        kotlin.jvm.internal.o.f(finderLiveMicMuteIconWe, "finderLiveMicMuteIconWe");
        k0Var.setFinderLiveMicMuteIconWe(finderLiveMicMuteIconWe);
        ImageView finderLiveMicUserAvatar = iVarA.f379755j;
        kotlin.jvm.internal.o.f(finderLiveMicUserAvatar, "finderLiveMicUserAvatar");
        k0Var.setFinderLiveMicUserAvatar(finderLiveMicUserAvatar);
        FinderFixedTextView finderLiveMicNickName = iVarA.f379753h;
        kotlin.jvm.internal.o.f(finderLiveMicNickName, "finderLiveMicNickName");
        k0Var.setFinderLiveMicUserNickText(finderLiveMicNickName);
        FinderFixedTextView finderLiveMicHeartText = iVarA.f379749d;
        kotlin.jvm.internal.o.f(finderLiveMicHeartText, "finderLiveMicHeartText");
        k0Var.setFinderLiveMicHeartText(finderLiveMicHeartText);
        RelativeLayout relativeLayout = iVarA.f379752g.f379672a;
        kotlin.jvm.internal.o.f(relativeLayout, "getRoot(...)");
        k0Var.setFinderLiveMicGiftItemLayout(relativeLayout);
        RoundCornerRelativeLayout roundCornerRelativeLayout = iVarA.f379748c.f379993a;
        kotlin.jvm.internal.o.f(roundCornerRelativeLayout, "getRoot(...)");
        k0Var.setFinderLiveLuckyMoneyBubbleUiRoot(roundCornerRelativeLayout);
        e1 e1Var = iVarA.f379754i;
        RoundCornerRelativeLayout roundCornerRelativeLayout2 = e1Var.f379686a;
        kotlin.jvm.internal.o.f(roundCornerRelativeLayout2, "getRoot(...)");
        k0Var.setMicTagLayout(roundCornerRelativeLayout2);
        TextView tagTextView = e1Var.f379687b;
        kotlin.jvm.internal.o.f(tagTextView, "tagTextView");
        k0Var.setMicTagTextView(tagTextView);
        k0Var.setMicTagLocationWidget(new s(k0Var.getMicTagLayout(), k0Var.getPluginAbility()));
        n1 n1Var = iVarA.f379747b;
        RelativeLayout relativeLayout2 = n1Var.f379894a;
        kotlin.jvm.internal.o.f(relativeLayout2, "getRoot(...)");
        k0Var.L = new wa2.j0(relativeLayout2);
        float fB = is4.a.b(k0Var.getContext(), 14);
        RelativeLayout relativeLayout3 = n1Var.f379894a;
        relativeLayout3.setTranslationY(fB);
        relativeLayout3.setTranslationX(is4.a.b(k0Var.getContext(), -3));
        ConstraintLayout constraintLayout = iVarA.f379746a;
        kotlin.jvm.internal.o.f(constraintLayout, "getRoot(...)");
        k0Var.setRoot(constraintLayout);
        setClipChildren(false);
        setClipToPadding(false);
        addView(getRoot());
        if (pluginAbility.K() == n0.f390170d) {
            getRoot().setOnClickListener(this);
            getFinderLiveMicMuteIcon().setOnClickListener(this);
        }
        pluginAbility.Y().b(new d(this));
    }

    private final Drawable getTeamTagDrawable() {
        l92.h hVar;
        wa2.k0 k0VarY = getPluginAbility().Y();
        l92.a bindMicData = getBindMicData();
        if (k0VarY.d((bindMicData == null || (hVar = bindMicData.f296807b) == null) ? 0 : hVar.f296835e)) {
            Drawable drawable = this.I;
            kotlin.jvm.internal.o.d(drawable);
            return drawable;
        }
        Drawable drawable2 = this.f443060J;
        kotlin.jvm.internal.o.d(drawable2);
        return drawable2;
    }

    @Override // gb2.m
    public void G(boolean z16) {
        if (this.f443061t == z16) {
            ab2.c micAudioWaveViewCallback = getMicAudioWaveViewCallback();
            boolean z17 = false;
            if (micAudioWaveViewCallback != null && micAudioWaveViewCallback.c() == z16) {
                z17 = true;
            }
            if (!z17) {
                return;
            }
        }
        m2.j(getTAG(), "notifyUserVolumeChange notTalking:" + z16 + " lastNotTalking: " + this.f443061t, null);
        this.f443061t = z16;
        v.V(new e(z16, this));
    }

    @Override // gb2.m
    public void H() throws JSONException {
        String str;
        super.H();
        if (k4.f304092a.B1()) {
            qa2.s sVar = qa2.s.f334078a;
            f4 f4Var = f4.f433864e;
            xd2.p bindLinkMicUser = getBindLinkMicUser();
            if (bindLinkMicUser == null || (str = bindLinkMicUser.f422721c) == null) {
                str = "";
            }
            qa2.s.g(sVar, f4Var, str, 0, 0, 12, null);
        }
    }

    @Override // gb2.m
    public void I() {
        if (A()) {
            return;
        }
        super.I();
    }

    @Override // gb2.m
    public void M(TextView textView) {
        if (textView != null) {
            textView.setText("0");
        }
        super.M(textView);
    }

    @Override // cb2.m
    public void a() {
        m2.j(getTAG(), "onGiftAnimationStart", null);
    }

    @Override // cb2.m
    public void d() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
    }

    @Override // gb2.m, wa2.l0
    public void f(boolean z16, int i16, boolean z17) {
        super.f(z16, i16, z17);
        boolean z18 = false;
        if (A() || (E() && getPluginAbility().Y().C())) {
            getMicAudioWaveViewCallback().a();
            getMicMuteIcon().setVisibility(0);
            return;
        }
        getMicMuteIcon().setVisibility(8);
        if (this.f443061t == z16) {
            ab2.c micAudioWaveViewCallback = getMicAudioWaveViewCallback();
            if (micAudioWaveViewCallback != null && micAudioWaveViewCallback.c() == z16) {
                z18 = true;
            }
            if (!z18) {
                return;
            }
        }
        m2.j(getTAG(), "notifyMicUserTalkingState notTalking:" + z16 + " lastNotTalking: " + this.f443061t, null);
        this.f443061t = z16;
        if (z16) {
            getMicAudioWaveViewCallback().a();
        } else {
            getMicAudioWaveViewCallback().b();
        }
    }

    @Override // wa2.l0
    public void g() {
        r(getFinderLiveMicUserAvatar(), getMicTagTextView(), getMicTagLayout());
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    public ImageView getAvatarView() {
        return getFinderLiveMicUserAvatar();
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
        ViewGroup viewGroup = this.F;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveLuckyMoneyBubbleUiRoot");
        throw null;
    }

    public final ViewGroup getFinderLiveMicGiftItemLayout() {
        ViewGroup viewGroup = this.E;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveMicGiftItemLayout");
        throw null;
    }

    public final TextView getFinderLiveMicHeartText() {
        TextView textView = this.D;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicHeartText");
        throw null;
    }

    public final FrameLayout getFinderLiveMicMuteIcon() {
        FrameLayout frameLayout = this.f443062u;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIcon");
        throw null;
    }

    public final WeImageView getFinderLiveMicMuteIconWe() {
        WeImageView weImageView = this.f443063v;
        if (weImageView != null) {
            return weImageView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIconWe");
        throw null;
    }

    public final ImageView getFinderLiveMicUserAvatar() {
        ImageView imageView = this.B;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicUserAvatar");
        throw null;
    }

    public final TextView getFinderLiveMicUserNickText() {
        TextView textView = this.C;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicUserNickText");
        throw null;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        return getFinderLiveMicGiftItemLayout();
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

    public ab2.c getMicAudioWaveViewCallback() {
        return getWaveViewCallback();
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

    public final ViewGroup getMicTagLayout() {
        ViewGroup viewGroup = this.f443066y;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("micTagLayout");
        throw null;
    }

    public final s getMicTagLocationWidget() {
        return this.A;
    }

    public final TextView getMicTagTextView() {
        TextView textView = this.f443067z;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("micTagTextView");
        throw null;
    }

    public TextView getNickTextView() {
        return getFinderLiveMicUserNickText();
    }

    public final ViewGroup getRoot() {
        ViewGroup viewGroup = this.f443065x;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // wa2.i
    public Drawable getTagLayoutBackgroundDrawable() {
        h4 h4VarG = getPluginAbility().Y().G();
        n0 n0VarK = getPluginAbility().K();
        n0 n0Var = n0.f390170d;
        Drawable drawable = this.H;
        if (n0VarK != n0Var && getPluginAbility().K() != n0.f390171e) {
            int iA = getPluginAbility().Y().a();
            if ((iA == 5 || iA == 4) && getCurWidgetMode() == be2.a.f14711r) {
                if (iA == 5) {
                    return getTeamTagDrawable();
                }
                kotlin.jvm.internal.o.d(drawable);
                return drawable;
            }
        } else if (h4VarG != null && getCurWidgetMode() == be2.a.f14711r) {
            if (h4VarG.f334440g == 2) {
                return getTeamTagDrawable();
            }
            kotlin.jvm.internal.o.d(drawable);
            return drawable;
        }
        Drawable drawable2 = this.G;
        if (drawable2 != null) {
            return drawable2;
        }
        Drawable tagLayoutBackgroundDrawable = super.getTagLayoutBackgroundDrawable();
        kotlin.jvm.internal.o.f(tagLayoutBackgroundDrawable, "getTagLayoutBackgroundDrawable(...)");
        return tagLayoutBackgroundDrawable;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    public final ab2.c getWaveViewCallback() {
        ab2.c cVar = this.f443064w;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.o.o("waveViewCallback");
        throw null;
    }

    @Override // cb2.m
    public void h() {
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setVisibility(8);
        }
        ViewGroup giftRootView2 = getGiftRootView();
        if (giftRootView2 == null) {
            return;
        }
        giftRootView2.setTranslationX(0.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveBaseAudioRoomCoverWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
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
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveBaseAudioRoomCoverWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMicAudioWaveViewCallback().a();
    }

    public final void setFinderLiveLuckyMoneyBubbleUiRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.F = viewGroup;
    }

    public final void setFinderLiveMicGiftItemLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.E = viewGroup;
    }

    public final void setFinderLiveMicHeartText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.D = textView;
    }

    public final void setFinderLiveMicMuteIcon(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.f443062u = frameLayout;
    }

    public final void setFinderLiveMicMuteIconWe(WeImageView weImageView) {
        kotlin.jvm.internal.o.g(weImageView, "<set-?>");
        this.f443063v = weImageView;
    }

    public final void setFinderLiveMicUserAvatar(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.B = imageView;
    }

    public final void setFinderLiveMicUserNickText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.C = textView;
    }

    public final void setMicTagLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443066y = viewGroup;
    }

    public final void setMicTagLocationWidget(s sVar) {
        this.A = sVar;
    }

    public final void setMicTagTextView(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.f443067z = textView;
    }

    public final void setRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443065x = viewGroup;
    }

    public final void setWaveViewCallback(ab2.c cVar) {
        kotlin.jvm.internal.o.g(cVar, "<set-?>");
        this.f443064w = cVar;
    }
}
