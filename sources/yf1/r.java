package yf1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class r extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f435324d;

    /* renamed from: e, reason: collision with root package name */
    public Object f435325e;

    /* renamed from: f, reason: collision with root package name */
    public Object f435326f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f435327g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f435328h;

    /* renamed from: i, reason: collision with root package name */
    public int f435329i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, Continuation continuation) {
        super(continuation);
        this.f435328h = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f435327g = obj;
        this.f435329i |= Integer.MIN_VALUE;
        o oVar = u.f435343f;
        return this.f435328h.l(null, null, this);
    }
}
