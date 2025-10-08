package yy;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f440331d;

    /* renamed from: e */
    public Object f440332e;

    /* renamed from: f */
    public Object f440333f;

    /* renamed from: g */
    public Object f440334g;

    /* renamed from: h */
    public Object f440335h;

    /* renamed from: i */
    public /* synthetic */ Object f440336i;

    /* renamed from: m */
    public final /* synthetic */ g f440337m;

    /* renamed from: n */
    public int f440338n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, Continuation continuation) {
        super(continuation);
        this.f440337m = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f440336i = obj;
        this.f440338n |= Integer.MIN_VALUE;
        return this.f440337m.a(null, null, null, this);
    }
}
