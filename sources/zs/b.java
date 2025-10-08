package zs;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public long f447212d;

    /* renamed from: e */
    public Object f447213e;

    /* renamed from: f */
    public /* synthetic */ Object f447214f;

    /* renamed from: g */
    public final /* synthetic */ l f447215g;

    /* renamed from: h */
    public int f447216h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar, Continuation continuation) {
        super(continuation);
        this.f447215g = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f447214f = obj;
        this.f447216h |= Integer.MIN_VALUE;
        return this.f447215g.d(null, this);
    }
}
