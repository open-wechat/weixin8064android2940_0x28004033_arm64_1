package zz1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public long f448369d;

    /* renamed from: e, reason: collision with root package name */
    public Object f448370e;

    /* renamed from: f, reason: collision with root package name */
    public Object f448371f;

    /* renamed from: g, reason: collision with root package name */
    public Object f448372g;

    /* renamed from: h, reason: collision with root package name */
    public Object f448373h;

    /* renamed from: i, reason: collision with root package name */
    public int f448374i;

    /* renamed from: m, reason: collision with root package name */
    public int f448375m;

    /* renamed from: n, reason: collision with root package name */
    public int f448376n;

    /* renamed from: o, reason: collision with root package name */
    public int f448377o;

    /* renamed from: p, reason: collision with root package name */
    public int f448378p;

    /* renamed from: q, reason: collision with root package name */
    public int f448379q;

    /* renamed from: r, reason: collision with root package name */
    public int f448380r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f448381s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a0 f448382t;

    /* renamed from: u, reason: collision with root package name */
    public int f448383u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f448382t = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f448381s = obj;
        this.f448383u |= Integer.MIN_VALUE;
        return this.f448382t.M3(0L, this);
    }
}
