package yl3;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f437682d;

    /* renamed from: e, reason: collision with root package name */
    public Object f437683e;

    /* renamed from: f, reason: collision with root package name */
    public Object f437684f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f437685g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s f437686h;

    /* renamed from: i, reason: collision with root package name */
    public int f437687i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar, Continuation continuation) {
        super(continuation);
        this.f437686h = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437685g = obj;
        this.f437687i |= Integer.MIN_VALUE;
        return this.f437686h.c(null, this);
    }
}
