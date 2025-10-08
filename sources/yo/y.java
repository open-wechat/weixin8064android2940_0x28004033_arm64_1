package yo;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f438100d;

    /* renamed from: e, reason: collision with root package name */
    public Object f438101e;

    /* renamed from: f, reason: collision with root package name */
    public Object f438102f;

    /* renamed from: g, reason: collision with root package name */
    public Object f438103g;

    /* renamed from: h, reason: collision with root package name */
    public Object f438104h;

    /* renamed from: i, reason: collision with root package name */
    public int f438105i;

    /* renamed from: m, reason: collision with root package name */
    public int f438106m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f438107n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r0 f438108o;

    /* renamed from: p, reason: collision with root package name */
    public int f438109p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f438108o = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f438107n = obj;
        this.f438109p |= Integer.MIN_VALUE;
        return r0.a(this.f438108o, null, this);
    }
}
