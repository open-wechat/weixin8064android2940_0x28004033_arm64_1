package zd2;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o6 extends e {

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f443975f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f443976g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443975f = new LinkedList();
    }

    public final Object A3(Continuation continuation) {
        Object objF;
        com.tencent.mm.sdk.platformtools.m2.j("LiveToastManagerSlice", "runState isStateDoing: " + this.f443976g, null);
        boolean z16 = this.f443976g;
        oh5.f0 f0Var = oh5.f0.f319900a;
        return (!z16 && (objF = kotlinx.coroutines.y0.f(new n6(this, null), continuation)) == uh5.a.f373049d) ? objF : f0Var;
    }
}
