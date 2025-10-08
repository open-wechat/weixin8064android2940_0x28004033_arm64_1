package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class yv extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f432284d;

    /* renamed from: e, reason: collision with root package name */
    public Object f432285e;

    /* renamed from: f, reason: collision with root package name */
    public Object f432286f;

    /* renamed from: g, reason: collision with root package name */
    public Object f432287g;

    /* renamed from: h, reason: collision with root package name */
    public Object f432288h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f432289i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ cw f432290m;

    /* renamed from: n, reason: collision with root package name */
    public int f432291n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv(cw cwVar, Continuation continuation) {
        super(continuation);
        this.f432290m = cwVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f432289i = obj;
        this.f432291n |= Integer.MIN_VALUE;
        return this.f432290m.X3(null, this);
    }
}
