package yr0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f438921d;

    /* renamed from: e */
    public /* synthetic */ Object f438922e;

    /* renamed from: f */
    public final /* synthetic */ d f438923f;

    /* renamed from: g */
    public int f438924g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Continuation continuation) {
        super(continuation);
        this.f438923f = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f438922e = obj;
        this.f438924g |= Integer.MIN_VALUE;
        Object objE = this.f438923f.e(null, null, this);
        return objE == uh5.a.f373049d ? objE : Result.m310boximpl(objE);
    }
}
