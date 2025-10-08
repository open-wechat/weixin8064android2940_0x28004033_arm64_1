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
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import md2.k4;
import qb2.nc;
import wa2.k0;
import wa2.m0;
import wa2.n0;
import wa2.o0;
import wq4.ji1;
import zd2.z0;

/* loaded from: classes14.dex */
public abstract class l extends gb2.m implements View.OnClickListener {
    public TextView A;
    public ImageView B;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f443078t;

    /* renamed from: u, reason: collision with root package name */
    public ViewGroup f443079u;

    /* renamed from: v, reason: collision with root package name */
    public ViewGroup f443080v;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f443081w;

    /* renamed from: x, reason: collision with root package name */
    public ViewGroup f443082x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f443083y;

    /* renamed from: z, reason: collision with root package name */
    public ViewGroup f443084z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 3);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        T();
        if (pluginAbility.K() == n0.f390170d) {
            getClickView().setOnClickListener(new g(pluginAbility, this, service));
        }
        addView(getRoot());
    }

    @Override // gb2.m
    public void L() {
        TextView micHeartText;
        M(getMicHeartText());
        s(getMicTagText());
        S(this.f390133h);
        if (!z() || (micHeartText = getMicHeartText()) == null) {
            return;
        }
        setTouchDelegate(micHeartText);
        micHeartText.setOnClickListener(this);
    }

    public final void S(boolean z16) {
        String url;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        i2 i2Var;
        FinderObjectDesc objectDesc3;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia2;
        FinderObjectDesc objectDesc4;
        ji1 liveDesc2;
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("checkAudioMode isAudioMode:");
        sb6.append(z16);
        sb6.append(" business(LiveCommonSlice::class.java).audioModeHolderBm:");
        sb6.append(getPluginAbility().Y().f());
        sb6.append(" liveDesc.cover:");
        FinderObject finderObjectY = getPluginAbility().Y().y();
        String string = null;
        sb6.append((finderObjectY == null || (objectDesc4 = finderObjectY.getObjectDesc()) == null || (liveDesc2 = objectDesc4.getLiveDesc()) == null) ? null : liveDesc2.getString(0));
        sb6.append(" media.url:");
        FinderObject finderObjectY2 = getPluginAbility().Y().y();
        sb6.append((finderObjectY2 == null || (objectDesc3 = finderObjectY2.getObjectDesc()) == null || (media2 = objectDesc3.getMedia()) == null || (finderMedia2 = (FinderMedia) ph5.n0.X(media2)) == null) ? null : finderMedia2.getUrl());
        m2.j(tag, sb6.toString(), null);
        if (C()) {
            ImageView imageView = this.B;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(4);
            return;
        }
        if (k4.f304092a.B1()) {
            if (!z16) {
                ImageView imageView2 = this.B;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setVisibility(4);
                return;
            }
            k0 k0VarY = getPluginAbility().Y();
            z0 z0Var = (z0) nc.f334681a.i(z0.class);
            if (z0Var != null && (i2Var = z0Var.f444369p) != null) {
                string = (String) ((g3) i2Var).getValue();
            }
            v.V(new j(this, k0VarY.z(string)));
            return;
        }
        if (!z16) {
            ImageView imageView3 = this.B;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(4);
            return;
        }
        FinderObject finderObjectY3 = getPluginAbility().Y().y();
        if (finderObjectY3 != null && (objectDesc2 = finderObjectY3.getObjectDesc()) != null && (liveDesc = objectDesc2.getLiveDesc()) != null) {
            string = liveDesc.getString(0);
        }
        if (string == null || string.length() == 0) {
            FinderObject finderObjectY4 = getPluginAbility().Y().y();
            if (finderObjectY4 == null || (objectDesc = finderObjectY4.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null || (url = finderMedia.getUrl()) == null) {
                url = "";
            }
            string = url;
        }
        v.V(new j(this, getPluginAbility().Y().z(string)));
    }

    public abstract void T();

    public void a() {
        m2.j(getTAG(), "onGiftAnimationStart", null);
    }

    @Override // wa2.l0
    public void b(boolean z16, boolean z17) {
        if (this.f390133h != z16 || z17) {
            setAnchorAudioMode(z16);
            m2.j(getTAG(), "notifyAnchorAudioModeChange " + z16 + " isForce: " + z17, null);
            v.V(new k(this, z16));
        }
    }

    public void d() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
    }

    public void e() {
        M(getMicHeartText());
    }

    @Override // wa2.l0
    public void g() {
        s(getMicTagText());
    }

    public final ImageView getAnchorAudioCoverView() {
        return this.B;
    }

    @Override // gb2.m, wa2.l0
    public ViewGroup getAnchorAudioModeLayout() {
        return getFinderLiveMicAnchorAudioLayout();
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

    public View getClickView() {
        return getRoot();
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    public final ViewGroup getFinderLiveLotteryBubbleRoot() {
        ViewGroup viewGroup = this.f443082x;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveLotteryBubbleRoot");
        throw null;
    }

    public final ViewGroup getFinderLiveLuckyMoneyBubbleUiRoot() {
        ViewGroup viewGroup = this.f443080v;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveLuckyMoneyBubbleUiRoot");
        throw null;
    }

    public final ViewGroup getFinderLiveMicAnchorAudioLayout() {
        ViewGroup viewGroup = this.f443078t;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveMicAnchorAudioLayout");
        throw null;
    }

    public final TextView getFinderLiveMicHeartText() {
        TextView textView = this.f443083y;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicHeartText");
        throw null;
    }

    public final ViewGroup getFinderLiveMicNewNormalMicGiftItemLayout() {
        ViewGroup viewGroup = this.f443079u;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveMicNewNormalMicGiftItemLayout");
        throw null;
    }

    public final TextView getFinderLiveMicTagText() {
        return this.A;
    }

    public final ViewGroup getFinderLiveVoteBubbleRoot() {
        ViewGroup viewGroup = this.f443081w;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveVoteBubbleRoot");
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
    public ViewGroup getLotteryBubbleRootView() {
        return getFinderLiveLotteryBubbleRoot();
    }

    @Override // gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        return getFinderLiveLuckyMoneyBubbleUiRoot();
    }

    @Override // gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    public TextView getMicHeartText() {
        return getFinderLiveMicHeartText();
    }

    public TextView getMicTagText() {
        return this.A;
    }

    public final ViewGroup getRoot() {
        ViewGroup viewGroup = this.f443084z;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // gb2.m, wa2.l0
    public ViewGroup getVoteBubbleRootView() {
        return getFinderLiveVoteBubbleRoot();
    }

    public void h() {
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView == null) {
            return;
        }
        giftRootView.setVisibility(8);
    }

    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveMicBaseCoverAnchorWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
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
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveMicBaseCoverAnchorWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setAnchorAudioCoverView(ImageView imageView) {
        this.B = imageView;
    }

    public final void setFinderLiveLotteryBubbleRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443082x = viewGroup;
    }

    public final void setFinderLiveLuckyMoneyBubbleUiRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443080v = viewGroup;
    }

    public final void setFinderLiveMicAnchorAudioLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443078t = viewGroup;
    }

    public final void setFinderLiveMicHeartText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.f443083y = textView;
    }

    public final void setFinderLiveMicNewNormalMicGiftItemLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443079u = viewGroup;
    }

    public final void setFinderLiveMicTagText(TextView textView) {
        this.A = textView;
    }

    public final void setFinderLiveVoteBubbleRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443081w = viewGroup;
    }

    public final void setRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f443084z = viewGroup;
    }
}
