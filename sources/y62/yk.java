package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class yk extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f432259d;

    /* renamed from: e */
    public final /* synthetic */ fl f432260e;

    /* renamed from: f */
    public int f432261f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(fl flVar, Continuation continuation) {
        super(continuation);
        this.f432260e = flVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f432259d = obj;
        this.f432261f |= Integer.MIN_VALUE;
        return this.f432260e.O3(null, false, this);
    }
}
