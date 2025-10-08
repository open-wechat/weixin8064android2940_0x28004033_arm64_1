package zz1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f448397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f448398e;

    /* renamed from: f, reason: collision with root package name */
    public int f448399f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f448398e = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f448397d = obj;
        this.f448399f |= Integer.MIN_VALUE;
        return this.f448398e.O3(this);
    }
}
