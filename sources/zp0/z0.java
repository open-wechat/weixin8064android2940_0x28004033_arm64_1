package zp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f446651d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f446652e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f446653f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f446654g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CaptionTimelineView f446655h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(v0 v0Var, double d16, pq0.a0 a0Var, CaptionTimelineView captionTimelineView, Continuation continuation) {
        super(2, continuation);
        this.f446652e = v0Var;
        this.f446653f = d16;
        this.f446654g = a0Var;
        this.f446655h = captionTimelineView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f446652e, this.f446653f, this.f446654g, this.f446655h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f446651d;
        v0 v0Var = this.f446652e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = v0Var.G3();
            this.f446651d = 1;
            if (y8VarG3.j4(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mq0.i timelineLayoutType = this.f446655h.getTimelineLayoutType();
        pq0.a0 a0Var = this.f446654g;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f446653f / a0Var.s(timelineLayoutType));
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        v0Var.v4(mJTimeFromSeconds);
        v0Var.G3().h4(a0Var.a(mJTimeFromSeconds), false, 16L);
        return oh5.f0.f319900a;
    }
}
