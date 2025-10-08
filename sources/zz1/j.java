package zz1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f448353d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f448354e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f448355f;

    /* renamed from: g, reason: collision with root package name */
    public int f448356g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f448355f = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f448354e = obj;
        this.f448356g |= Integer.MIN_VALUE;
        return this.f448355f.J3(this);
    }
}
