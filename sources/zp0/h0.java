package zp0;

import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public final class h0 implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f446582a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Segment f446583b;

    public h0(v0 v0Var, Segment segment) {
        this.f446582a = v0Var;
        this.f446583b = segment;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        if (kotlin.jvm.internal.o.b(result instanceof Boolean ? (Boolean) result : null, Boolean.TRUE)) {
            MJTimeRange mJTimeRangeB = this.f446583b.B();
            kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
            ao0.t.a(this.f446582a, mJTimeRangeB);
        }
    }
}
