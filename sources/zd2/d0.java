package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.yl;

/* loaded from: classes3.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f443680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f443681e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f443682f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f443683g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(String str, e0 e0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f443681e = str;
        this.f443682f = e0Var;
        this.f443683g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f443681e, this.f443682f, this.f443683g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        yd2.j0 j0VarC;
        yl ylVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443680d;
        e0 e0Var = this.f443682f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("LiveBoxSlice prepareBox, groupId:");
            String str = this.f443681e;
            sb6.append(str);
            String str2 = sb6.toString();
            kotlin.jvm.internal.o.g(str2, "str");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveBoxSlice", "mainFlowLog ".concat(str2), null);
            yd2.h0 h0Var = e0Var.f443740s;
            if (h0Var != null) {
                this.f443680d = 1;
                if (h0Var.f(str, this.f443683g, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        yd2.h0 h0Var2 = e0Var.f443740s;
        if (h0Var2 == null || (j0VarC = h0Var2.c()) == null || (ylVar = j0VarC.f434923d) == null) {
            return null;
        }
        com.tencent.mm.plugin.finder.assist.p0 p0Var = com.tencent.mm.plugin.finder.assist.p0.f96971a;
        p0Var.c("Finder.LiveBoxSlice", "LiveBoxSlice startPollingRedDot, boxContext:" + p0Var.b(ylVar));
        yd2.h0 h0Var3 = e0Var.f443740s;
        if (h0Var3 == null) {
            return null;
        }
        al2 al2Var = e0Var.f443741t;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxDataStore", "startPollingRedDot", null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxDataStore", "stopPollingRedDot", null);
        xd2.l0 l0Var = h0Var3.f434913h;
        if (l0Var != null) {
            kotlinx.coroutines.q2 q2Var = l0Var.f422688d;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            l0Var.f422688d = null;
        }
        xd2.l0 l0Var2 = new xd2.l0(new yd2.x(h0Var3, ylVar, al2Var), kotlinx.coroutines.p1.f293216c, 1000L);
        h0Var3.f434913h = l0Var2;
        l0Var2.f422688d = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(l0Var2.f422686b), null, null, new xd2.k0(l0Var2, null), 3, null);
        return oh5.f0.f319900a;
    }
}
