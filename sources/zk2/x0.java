package zk2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;

/* loaded from: classes3.dex */
public final class x0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f445850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGiftTextView f445851e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f445852f;

    public x0(TextView textView, FinderLiveGiftTextView finderLiveGiftTextView, View view) {
        this.f445850d = textView;
        this.f445851e = finderLiveGiftTextView;
        this.f445852f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShopHotSellView", "sellDescContainer dismiss anim onAnimationEnd!", null);
        this.f445850d.setVisibility(8);
        this.f445851e.setVisibility(8);
        this.f445852f.animate().setListener(null);
    }
}
