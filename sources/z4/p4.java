package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441693d;

    /* renamed from: e, reason: collision with root package name */
    public int f441694e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r4 f441695f;

    /* renamed from: g, reason: collision with root package name */
    public Object f441696g;

    /* renamed from: h, reason: collision with root package name */
    public Object f441697h;

    /* renamed from: i, reason: collision with root package name */
    public Object f441698i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(r4 r4Var, Continuation continuation) {
        super(continuation);
        this.f441695f = r4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441693d = obj;
        this.f441694e |= Integer.MIN_VALUE;
        return this.f441695f.a(null, this);
    }
}
