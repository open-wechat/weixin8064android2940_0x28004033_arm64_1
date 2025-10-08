package zk2;

import android.view.View;

/* loaded from: classes12.dex */
public final class o2 implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ r2 f445708d;

    public o2(r2 r2Var) {
        this.f445708d = r2Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this);
        sb6.append(" on attach, start scroll, pageType = ");
        r2 r2Var = this.f445708d;
        sb6.append(r2Var.f445757b);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShoppingAutoScrollCommentView", sb6.toString(), null);
        r2Var.g();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this);
        sb6.append(" on detach, stop scroll, pageType = ");
        r2 r2Var = this.f445708d;
        sb6.append(r2Var.f445757b);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShoppingAutoScrollCommentView", sb6.toString(), null);
        r2Var.h();
    }
}
