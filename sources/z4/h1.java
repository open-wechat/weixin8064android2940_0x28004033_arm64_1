package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441535d;

    /* renamed from: e */
    public int f441536e;

    /* renamed from: f */
    public final /* synthetic */ i1 f441537f;

    /* renamed from: g */
    public Object f441538g;

    /* renamed from: h */
    public Object f441539h;

    /* renamed from: i */
    public Object f441540i;

    /* renamed from: m */
    public Object f441541m;

    /* renamed from: n */
    public Object f441542n;

    /* renamed from: o */
    public Object f441543o;

    /* renamed from: p */
    public Object f441544p;

    /* renamed from: q */
    public Object f441545q;

    /* renamed from: r */
    public Object f441546r;

    /* renamed from: s */
    public Object f441547s;

    /* renamed from: t */
    public Object f441548t;

    /* renamed from: u */
    public int f441549u;

    /* renamed from: v */
    public int f441550v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(i1 i1Var, Continuation continuation) {
        super(continuation);
        this.f441537f = i1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441535d = obj;
        this.f441536e |= Integer.MIN_VALUE;
        return this.f441537f.a(null, this);
    }
}
