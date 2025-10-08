package zs;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f447244d;

    /* renamed from: e, reason: collision with root package name */
    public Object f447245e;

    /* renamed from: f, reason: collision with root package name */
    public Object f447246f;

    /* renamed from: g, reason: collision with root package name */
    public Object f447247g;

    /* renamed from: h, reason: collision with root package name */
    public Object f447248h;

    /* renamed from: i, reason: collision with root package name */
    public long f447249i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f447250m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ l f447251n;

    /* renamed from: o, reason: collision with root package name */
    public int f447252o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Continuation continuation) {
        super(continuation);
        this.f447251n = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f447250m = obj;
        this.f447252o |= Integer.MIN_VALUE;
        return this.f447251n.a(this);
    }
}
