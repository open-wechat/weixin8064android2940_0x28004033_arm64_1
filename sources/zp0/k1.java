package zp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;

/* loaded from: classes6.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v0 f446601d;

    /* renamed from: e */
    public final /* synthetic */ CaptionTimelineView f446602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(v0 v0Var, CaptionTimelineView captionTimelineView) {
        super(0);
        this.f446601d = v0Var;
        this.f446602e = captionTimelineView;
    }

    @Override // di5.a
    public Object invoke() {
        l1.h(this.f446601d);
        BaseTimelineView.i(this.f446602e, false, 1, null);
        return oh5.f0.f319900a;
    }
}
