package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441499d;

    /* renamed from: e */
    public int f441500e;

    /* renamed from: f */
    public final /* synthetic */ i0 f441501f;

    /* renamed from: g */
    public Object f441502g;

    /* renamed from: h */
    public Object f441503h;

    /* renamed from: i */
    public Object f441504i;

    /* renamed from: m */
    public Object f441505m;

    /* renamed from: n */
    public int f441506n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var, Continuation continuation) {
        super(continuation);
        this.f441501f = i0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441499d = obj;
        this.f441500e |= Integer.MIN_VALUE;
        return this.f441501f.a(this);
    }
}
