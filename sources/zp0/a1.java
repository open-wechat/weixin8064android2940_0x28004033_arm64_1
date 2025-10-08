package zp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f446542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f446543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CaptionTimelineView f446544f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f446545g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(double d16, pq0.a0 a0Var, CaptionTimelineView captionTimelineView, v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f446542d = d16;
        this.f446543e = a0Var;
        this.f446544f = captionTimelineView;
        this.f446545g = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f446542d, this.f446543e, this.f446544f, this.f446545g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a1 a1Var = (a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f446542d / this.f446543e.s(this.f446544f.getTimelineLayoutType()));
        y8 y8VarG3 = this.f446545g.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, true, 0L);
        return oh5.f0.f319900a;
    }
}
