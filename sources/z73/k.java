package z73;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f442370d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f442371e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f442372f;

    /* renamed from: g, reason: collision with root package name */
    public int f442373g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, Continuation continuation) {
        super(continuation);
        this.f442372f = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f442371e = obj;
        this.f442373g |= Integer.MIN_VALUE;
        return this.f442372f.b(this);
    }
}
