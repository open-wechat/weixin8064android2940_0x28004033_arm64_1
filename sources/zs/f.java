package zs;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public long f447230d;

    /* renamed from: e */
    public Object f447231e;

    /* renamed from: f */
    public /* synthetic */ Object f447232f;

    /* renamed from: g */
    public final /* synthetic */ l f447233g;

    /* renamed from: h */
    public int f447234h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, Continuation continuation) {
        super(continuation);
        this.f447233g = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f447232f = obj;
        this.f447234h |= Integer.MIN_VALUE;
        return this.f447233g.e(this);
    }
}
