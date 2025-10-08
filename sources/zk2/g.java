package zk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f445512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f445513e;

    /* renamed from: f, reason: collision with root package name */
    public int f445514f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, Continuation continuation) {
        super(continuation);
        this.f445513e = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445512d = obj;
        this.f445514f |= Integer.MIN_VALUE;
        return this.f445513e.o(null, null, this);
    }
}
