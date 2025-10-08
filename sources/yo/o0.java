package yo;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f438026d;

    /* renamed from: e, reason: collision with root package name */
    public Object f438027e;

    /* renamed from: f, reason: collision with root package name */
    public Object f438028f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f438029g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r0 f438030h;

    /* renamed from: i, reason: collision with root package name */
    public int f438031i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f438030h = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f438029g = obj;
        this.f438031i |= Integer.MIN_VALUE;
        return this.f438030h.l(this);
    }
}
