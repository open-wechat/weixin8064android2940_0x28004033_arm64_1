package yf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class wd extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f436056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fe f436057e;

    /* renamed from: f, reason: collision with root package name */
    public int f436058f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(fe feVar, Continuation continuation) {
        super(continuation);
        this.f436057e = feVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f436056d = obj;
        this.f436058f |= Integer.MIN_VALUE;
        return this.f436057e.b(null, null, null, this);
    }
}
