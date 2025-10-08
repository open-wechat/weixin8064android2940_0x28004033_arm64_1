package yf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class ce extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f435458d;

    /* renamed from: e, reason: collision with root package name */
    public int f435459e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f435460f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fe f435461g;

    /* renamed from: h, reason: collision with root package name */
    public int f435462h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(fe feVar, Continuation continuation) {
        super(continuation);
        this.f435461g = feVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f435460f = obj;
        this.f435462h |= Integer.MIN_VALUE;
        return this.f435461g.h(null, this);
    }
}
