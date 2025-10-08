package ye2;

import com.tencent.mm.autogen.events.FinderTimelineRefreshEvent;

/* loaded from: classes2.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineRefreshEvent f435116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f435117e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderTimelineRefreshEvent finderTimelineRefreshEvent, p0 p0Var) {
        super(0);
        this.f435116d = finderTimelineRefreshEvent;
        this.f435117e = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderTimelineRefreshEvent finderTimelineRefreshEvent = this.f435116d;
        if (finderTimelineRefreshEvent.f51679g.f213585a == 23) {
            we2.u0 u0Var = we2.u0.f391426a;
            p0 p0Var = this.f435117e;
            u0Var.m(p0Var.f435182c, "autoRefreshEventListener: trigger refresh tabType = " + finderTimelineRefreshEvent.f51679g.f213585a);
            b bVar = p0Var.f435184e;
            if (bVar != null) {
                b.m(bVar, 150L, false, false, 4, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
