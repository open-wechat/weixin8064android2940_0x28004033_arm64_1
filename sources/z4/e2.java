package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441468d;

    /* renamed from: e, reason: collision with root package name */
    public int f441469e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f441470f;

    /* renamed from: g, reason: collision with root package name */
    public Object f441471g;

    /* renamed from: h, reason: collision with root package name */
    public Object f441472h;

    /* renamed from: i, reason: collision with root package name */
    public Object f441473i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(y2 y2Var, Continuation continuation) {
        super(continuation);
        this.f441470f = y2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441468d = obj;
        this.f441469e |= Integer.MIN_VALUE;
        return this.f441470f.c(this);
    }
}
