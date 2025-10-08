package zz1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class z extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f448446d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f448447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f448448f;

    /* renamed from: g, reason: collision with root package name */
    public int f448449g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f448448f = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f448447e = obj;
        this.f448449g |= Integer.MIN_VALUE;
        return this.f448448f.S3(0, 0, this);
    }
}
