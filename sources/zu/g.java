package zu;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f447445d;

    /* renamed from: e */
    public /* synthetic */ Object f447446e;

    /* renamed from: f */
    public final /* synthetic */ l f447447f;

    /* renamed from: g */
    public int f447448g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, Continuation continuation) {
        super(continuation);
        this.f447447f = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f447446e = obj;
        this.f447448g |= Integer.MIN_VALUE;
        Object objA = this.f447447f.a(this);
        return objA == uh5.a.f373049d ? objA : Result.m310boximpl(objA);
    }
}
