package yl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class t extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f437602d;

    /* renamed from: e, reason: collision with root package name */
    public Object f437603e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f437604f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f437605g;

    /* renamed from: h, reason: collision with root package name */
    public int f437606h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z zVar, Continuation continuation) {
        super(continuation);
        this.f437605g = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437604f = obj;
        this.f437606h |= Integer.MIN_VALUE;
        return this.f437605g.p(null, this);
    }
}
