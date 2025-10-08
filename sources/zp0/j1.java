package zp0;

import android.view.ViewTreeObserver;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;

/* loaded from: classes6.dex */
public final class j1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptionTimelineView f446595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f446596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f446597f;

    public j1(CaptionTimelineView captionTimelineView, v0 v0Var, pq0.a0 a0Var) {
        this.f446595d = captionTimelineView;
        this.f446596e = v0Var;
        this.f446597f = a0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f446595d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        l1.d(this.f446596e, this.f446595d, this.f446597f, null, 4, null);
    }
}
