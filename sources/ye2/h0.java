package ye2;

import android.app.Activity;
import com.tencent.mm.autogen.events.MegaVideoSeeLaterDeletedEvent;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import s65.q1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f435146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MegaVideoSeeLaterDeletedEvent f435147e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(p0 p0Var, MegaVideoSeeLaterDeletedEvent megaVideoSeeLaterDeletedEvent) {
        super(0);
        this.f435146d = p0Var;
        this.f435147e = megaVideoSeeLaterDeletedEvent;
    }

    @Override // di5.a
    public Object invoke() {
        p0 p0Var = this.f435146d;
        boolean zI = p0Var.i();
        MegaVideoSeeLaterDeletedEvent megaVideoSeeLaterDeletedEvent = this.f435147e;
        if (zI) {
            we2.u0 u0Var = we2.u0.f391426a;
            String str = p0Var.f435182c;
            Activity activity = p0Var.f435180a;
            al2 al2VarL = p0Var.l();
            b bVar = p0Var.f435184e;
            q1 q1VarA = bVar != null ? ((f1) bVar).a() : null;
            MegaVideoFlowLoader megaVideoFlowLoaderJ = p0Var.j();
            BaseFinderFeed finderFeed = megaVideoSeeLaterDeletedEvent.f51840g.f213996a;
            kotlin.jvm.internal.o.f(finderFeed, "finderFeed");
            u0Var.d(str, activity, al2VarL, q1VarA, megaVideoFlowLoaderJ, 0, finderFeed, true, false);
        } else {
            BaseFinderFeed finderFeed2 = megaVideoSeeLaterDeletedEvent.f51840g.f213996a;
            kotlin.jvm.internal.o.f(finderFeed2, "finderFeed");
            p0.b(p0Var, finderFeed2, false);
        }
        return oh5.f0.f319900a;
    }
}
