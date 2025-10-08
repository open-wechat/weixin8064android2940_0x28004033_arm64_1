package zd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f444380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f444381e;

    /* renamed from: f, reason: collision with root package name */
    public int f444382f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f444381e = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f444380d = obj;
        this.f444382f |= Integer.MIN_VALUE;
        return this.f444381e.O3(null, false, this);
    }
}
