package yy;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f440342d;

    /* renamed from: e */
    public Object f440343e;

    /* renamed from: f */
    public Object f440344f;

    /* renamed from: g */
    public Object f440345g;

    /* renamed from: h */
    public /* synthetic */ Object f440346h;

    /* renamed from: i */
    public final /* synthetic */ g f440347i;

    /* renamed from: m */
    public int f440348m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(continuation);
        this.f440347i = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f440346h = obj;
        this.f440348m |= Integer.MIN_VALUE;
        return this.f440347i.b(null, null, null, this);
    }
}
