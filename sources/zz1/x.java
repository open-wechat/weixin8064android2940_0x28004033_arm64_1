package zz1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class x extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public long f448426d;

    /* renamed from: e, reason: collision with root package name */
    public int f448427e;

    /* renamed from: f, reason: collision with root package name */
    public int f448428f;

    /* renamed from: g, reason: collision with root package name */
    public int f448429g;

    /* renamed from: h, reason: collision with root package name */
    public int f448430h;

    /* renamed from: i, reason: collision with root package name */
    public int f448431i;

    /* renamed from: m, reason: collision with root package name */
    public int f448432m;

    /* renamed from: n, reason: collision with root package name */
    public int f448433n;

    /* renamed from: o, reason: collision with root package name */
    public Object f448434o;

    /* renamed from: p, reason: collision with root package name */
    public Object f448435p;

    /* renamed from: q, reason: collision with root package name */
    public Object f448436q;

    /* renamed from: r, reason: collision with root package name */
    public Object f448437r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f448438s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a0 f448439t;

    /* renamed from: u, reason: collision with root package name */
    public int f448440u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f448439t = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f448438s = obj;
        this.f448440u |= Integer.MIN_VALUE;
        return this.f448439t.Q3(this);
    }
}
