package zp0;

import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Segment f446598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f446599e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Segment segment, v0 v0Var) {
        super(0);
        this.f446598d = segment;
        this.f446599e = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Segment segment = this.f446598d;
        if (segment instanceof FancyTextSegment) {
            kq0.b bVar = kq0.b.f293544e;
            xo0.c cVar = xo0.c.f425693d;
            this.f446599e.u4((FancyTextSegment) segment, bVar, cVar);
        }
        return oh5.f0.f319900a;
    }
}
