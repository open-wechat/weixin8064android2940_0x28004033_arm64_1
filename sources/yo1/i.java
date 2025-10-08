package yo1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class i extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f438149d;

    /* renamed from: e, reason: collision with root package name */
    public Object f438150e;

    /* renamed from: f, reason: collision with root package name */
    public Object f438151f;

    /* renamed from: g, reason: collision with root package name */
    public Object f438152g;

    /* renamed from: h, reason: collision with root package name */
    public Object f438153h;

    /* renamed from: i, reason: collision with root package name */
    public Object f438154i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f438155m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ j f438156n;

    /* renamed from: o, reason: collision with root package name */
    public int f438157o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f438156n = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f438155m = obj;
        this.f438157o |= Integer.MIN_VALUE;
        return this.f438156n.c(null, this);
    }
}
