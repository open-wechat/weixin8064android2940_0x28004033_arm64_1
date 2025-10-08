package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441724d;

    /* renamed from: e, reason: collision with root package name */
    public int f441725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r4 f441726f;

    /* renamed from: g, reason: collision with root package name */
    public Object f441727g;

    /* renamed from: h, reason: collision with root package name */
    public Object f441728h;

    /* renamed from: i, reason: collision with root package name */
    public Object f441729i;

    /* renamed from: m, reason: collision with root package name */
    public int f441730m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(r4 r4Var, Continuation continuation) {
        super(continuation);
        this.f441726f = r4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441724d = obj;
        this.f441725e |= Integer.MIN_VALUE;
        return this.f441726f.b(0, null, this);
    }
}
