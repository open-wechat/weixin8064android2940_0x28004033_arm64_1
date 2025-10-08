package z41;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public Object f441902d;

    /* renamed from: e */
    public Object f441903e;

    /* renamed from: f */
    public Object f441904f;

    /* renamed from: g */
    public /* synthetic */ Object f441905g;

    /* renamed from: h */
    public final /* synthetic */ r f441906h;

    /* renamed from: i */
    public int f441907i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Continuation continuation) {
        super(continuation);
        this.f441906h = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441905g = obj;
        this.f441907i |= Integer.MIN_VALUE;
        return this.f441906h.C(null, null, this);
    }
}
