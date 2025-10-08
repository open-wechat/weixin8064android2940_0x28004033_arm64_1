package ys0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public int f439114d;

    /* renamed from: e, reason: collision with root package name */
    public Object f439115e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f439116f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f439117g;

    /* renamed from: h, reason: collision with root package name */
    public int f439118h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, Continuation continuation) {
        super(continuation);
        this.f439117g = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f439116f = obj;
        this.f439118h |= Integer.MIN_VALUE;
        return o.a(this.f439117g, 0, null, this);
    }
}
