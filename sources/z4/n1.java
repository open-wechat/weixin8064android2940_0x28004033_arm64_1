package z4;

/* loaded from: classes12.dex */
public final class n1 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final y2 f441656a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x1 f441657b;

    public n1(x1 x1Var, y2 pageFetcherSnapshot, e0 retryEventBus) {
        kotlin.jvm.internal.o.g(pageFetcherSnapshot, "pageFetcherSnapshot");
        kotlin.jvm.internal.o.g(retryEventBus, "retryEventBus");
        this.f441657b = x1Var;
        this.f441656a = pageFetcherSnapshot;
    }

    @Override // z4.y4
    public void a() {
        this.f441657b.f441808a.a(Boolean.TRUE);
    }

    @Override // z4.y4
    public void b(b5 viewportHint) {
        kotlin.jvm.internal.o.g(viewportHint, "viewportHint");
        y2 y2Var = this.f441656a;
        y2Var.getClass();
        if (viewportHint instanceof z4) {
            y2Var.f441833b = (z4) viewportHint;
        }
        ((kotlinx.coroutines.flow.p2) y2Var.f441832a).e(viewportHint);
    }
}
