package yl3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f437725d;

    /* renamed from: e */
    public final /* synthetic */ boolean f437726e;

    /* renamed from: f */
    public final /* synthetic */ z f437727f;

    /* renamed from: g */
    public final /* synthetic */ int f437728g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(boolean z16, z zVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f437726e = z16;
        this.f437727f = zVar;
        this.f437728g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y yVar = new y(this.f437726e, this.f437727f, this.f437728g, continuation);
        yVar.f437725d = obj;
        return yVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return kotlinx.coroutines.l.b((x0) this.f437725d, null, null, new x(this.f437726e, this.f437727f, this.f437728g, null), 3, null);
    }
}
