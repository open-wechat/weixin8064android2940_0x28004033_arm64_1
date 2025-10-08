package z41;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class x extends vh5.d {

    /* renamed from: d */
    public Object f441910d;

    /* renamed from: e */
    public Object f441911e;

    /* renamed from: f */
    public Object f441912f;

    /* renamed from: g */
    public /* synthetic */ Object f441913g;

    /* renamed from: h */
    public final /* synthetic */ y f441914h;

    /* renamed from: i */
    public int f441915i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, Continuation continuation) {
        super(continuation);
        this.f441914h = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441913g = obj;
        this.f441915i |= Integer.MIN_VALUE;
        return this.f441914h.C(null, null, this);
    }
}
