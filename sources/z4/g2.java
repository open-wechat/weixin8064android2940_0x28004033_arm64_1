package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441507d;

    /* renamed from: e, reason: collision with root package name */
    public int f441508e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f441509f;

    /* renamed from: g, reason: collision with root package name */
    public Object f441510g;

    /* renamed from: h, reason: collision with root package name */
    public Object f441511h;

    /* renamed from: i, reason: collision with root package name */
    public Object f441512i;

    /* renamed from: m, reason: collision with root package name */
    public Object f441513m;

    /* renamed from: n, reason: collision with root package name */
    public Object f441514n;

    /* renamed from: o, reason: collision with root package name */
    public Object f441515o;

    /* renamed from: p, reason: collision with root package name */
    public Object f441516p;

    /* renamed from: q, reason: collision with root package name */
    public Object f441517q;

    /* renamed from: r, reason: collision with root package name */
    public Object f441518r;

    /* renamed from: s, reason: collision with root package name */
    public Object f441519s;

    /* renamed from: t, reason: collision with root package name */
    public Object f441520t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(y2 y2Var, Continuation continuation) {
        super(continuation);
        this.f441509f = y2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441507d = obj;
        this.f441508e |= Integer.MIN_VALUE;
        return this.f441509f.e(null, null, this);
    }
}
