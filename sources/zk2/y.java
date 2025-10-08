package zk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f445860d;

    /* renamed from: e, reason: collision with root package name */
    public Object f445861e;

    /* renamed from: f, reason: collision with root package name */
    public Object f445862f;

    /* renamed from: g, reason: collision with root package name */
    public Object f445863g;

    /* renamed from: h, reason: collision with root package name */
    public long f445864h;

    /* renamed from: i, reason: collision with root package name */
    public long f445865i;

    /* renamed from: m, reason: collision with root package name */
    public long f445866m;

    /* renamed from: n, reason: collision with root package name */
    public int f445867n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f445868o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ z f445869p;

    /* renamed from: q, reason: collision with root package name */
    public int f445870q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, Continuation continuation) {
        super(continuation);
        this.f445869p = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445868o = obj;
        this.f445870q |= Integer.MIN_VALUE;
        return this.f445869p.e(null, 0L, null, null, this);
    }
}
