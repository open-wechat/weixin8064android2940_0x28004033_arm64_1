package ys0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f439111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f439112e;

    /* renamed from: f, reason: collision with root package name */
    public int f439113f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o oVar, Continuation continuation) {
        super(continuation);
        this.f439112e = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f439111d = obj;
        this.f439113f |= Integer.MIN_VALUE;
        return this.f439112e.c(0, null, this);
    }
}
