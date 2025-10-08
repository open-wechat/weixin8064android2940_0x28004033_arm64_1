package zk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f445476d;

    /* renamed from: e, reason: collision with root package name */
    public Object f445477e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f445478f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f445479g;

    /* renamed from: h, reason: collision with root package name */
    public int f445480h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(l lVar, Continuation continuation) {
        super(continuation);
        this.f445479g = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445478f = obj;
        this.f445480h |= Integer.MIN_VALUE;
        return this.f445479g.n(null, this);
    }
}
