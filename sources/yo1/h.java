package yo1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f438143d;

    /* renamed from: e, reason: collision with root package name */
    public Object f438144e;

    /* renamed from: f, reason: collision with root package name */
    public Object f438145f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f438146g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f438147h;

    /* renamed from: i, reason: collision with root package name */
    public int f438148i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, Continuation continuation) {
        super(continuation);
        this.f438147h = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f438146g = obj;
        this.f438148i |= Integer.MIN_VALUE;
        return this.f438147h.b(null, false, this);
    }
}
