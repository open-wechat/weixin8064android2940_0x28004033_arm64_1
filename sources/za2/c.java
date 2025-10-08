package za2;

import ah0.v;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import ba2.s1;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import wa2.m0;
import wa2.n0;
import wa2.o0;

/* loaded from: classes14.dex */
public abstract class c extends gb2.m implements View.OnClickListener {

    /* renamed from: t */
    public TextView f443052t;

    /* renamed from: u */
    public ImageView f443053u;

    /* renamed from: v */
    public RipperAnimateView f443054v;

    /* renamed from: w */
    public Boolean f443055w;

    /* renamed from: x */
    public ViewGroup f443056x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 3);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        S();
        RipperAnimateView ripperAnimateView = this.f443054v;
        if (ripperAnimateView != null) {
            ripperAnimateView.b(service.a());
        }
        if (pluginAbility.K() == n0.f390170d) {
            getRoot().setOnClickListener(new a(this, pluginAbility));
        }
        addView(getRoot());
        setClipChildren(false);
    }

    @Override // gb2.m
    public void L() {
        TextView micHeartText;
        RipperAnimateView ripperAnimateView = this.f443054v;
        if (ripperAnimateView != null) {
            ripperAnimateView.b(getService().a());
        }
        t(getAvatarView());
        M(getMicHeartText());
        if (z() && (micHeartText = getMicHeartText()) != null) {
            setTouchDelegate(micHeartText);
            micHeartText.setOnClickListener(this);
        }
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            if (d3.L3(bindLinkMicUser.f422721c)) {
                RipperAnimateView ripperAnimateView2 = this.f443054v;
                if (ripperAnimateView2 != null) {
                    ripperAnimateView2.setAnimateMode(ua2.e.f371652d);
                    return;
                }
                return;
            }
            RipperAnimateView ripperAnimateView3 = this.f443054v;
            if (ripperAnimateView3 != null) {
                ripperAnimateView3.setAnimateMode(ua2.e.f371653e);
            }
        }
    }

    public abstract void S();

    public final void T(boolean z16) {
        if (kotlin.jvm.internal.o.b(this.f443055w, Boolean.valueOf(z16))) {
            RipperAnimateView ripperAnimateView = this.f443054v;
            boolean z17 = false;
            if (ripperAnimateView != null && ripperAnimateView.c() == z16) {
                z17 = true;
            }
            if (z17) {
                return;
            }
        }
        this.f443055w = Boolean.valueOf(z16);
        v.V(new b(z16, this));
    }

    @Override // cb2.m
    public void a() {
    }

    @Override // cb2.m
    public void d() {
    }

    public void e() {
        M(getMicHeartText());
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
        return this.f443053u;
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

    public final TextView getFinderLiveMicHeartText() {
        return this.f443052t;
    }

    public final ImageView getFinderLiveMicUserAvatar() {
        return this.f443053u;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    public TextView getMicHeartText() {
        return this.f443052t;
    }

    public final ViewGroup getRoot() {
        ViewGroup viewGroup = this.f443056x;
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

    public final RipperAnimateView getWaveView() {
        return this.f443054v;
    }

    @Override // cb2.m
    public void h() {
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView == null) {
            return;
        }
        giftRootView.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveBaseAudioRoomAnchorWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        TextView micHeartText = getMicHeartText();
        if (kotlin.jvm.internal.o.b(numValueOf, micHeartText != null ? Integer.valueOf(micHeartText.getId()) : null)) {
            TextView micHeartText2 = getMicHeartText();
            boolean z16 = false;
            if (micHeartText2 != null) {
                if (micHeartText2.getVisibility() == 0) {
                    z16 = true;
                }
            }
            if (z16) {
                F();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveBaseAudioRoomAnchorWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setFinderLiveMicHeartText(TextView textView) {
        this.f443052t = textView;
    }

    public final void setFinderLiveMicUserAvatar(ImageView imageView) {
        this.f443053u = imageView;
    }

    public final void setRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443056x = viewGroup;
    }

    public final void setWaveView(RipperAnimateView ripperAnimateView) {
        this.f443054v = ripperAnimateView;
    }
}
