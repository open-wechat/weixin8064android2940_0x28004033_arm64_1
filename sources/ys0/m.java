package ys0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f439129d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f439130e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f439131f;

    /* renamed from: g, reason: collision with root package name */
    public int f439132g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Continuation continuation) {
        super(continuation);
        this.f439131f = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f439130e = obj;
        this.f439132g |= Integer.MIN_VALUE;
        return this.f439131f.g(null, 0, this);
    }
}
