package zp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nq0.f f446576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f446577e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(nq0.f fVar, v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f446576d = fVar;
        this.f446577e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f446576d, this.f446577e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        nq0.f fVar = this.f446576d;
        String str = fVar.f313330b;
        v0 v0Var = this.f446577e;
        v0Var.G3().f4();
        CaptionTimelineView captionTimelineViewM4 = v0Var.m4();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (captionTimelineViewM4 == null) {
            return f0Var;
        }
        captionTimelineViewM4.a();
        BaseTimelineView.l(captionTimelineViewM4, fVar.f313331c, false, 2, null);
        l1.f(v0Var, captionTimelineViewM4);
        l1.h(v0Var);
        return f0Var;
    }
}
