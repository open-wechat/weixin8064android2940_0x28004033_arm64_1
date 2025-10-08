package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441781d;

    /* renamed from: e */
    public int f441782e;

    /* renamed from: f */
    public final /* synthetic */ x1 f441783f;

    /* renamed from: g */
    public Object f441784g;

    /* renamed from: h */
    public Object f441785h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(x1 x1Var, Continuation continuation) {
        super(continuation);
        this.f441783f = x1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441781d = obj;
        this.f441782e |= Integer.MIN_VALUE;
        return this.f441783f.a(null, this);
    }
}
