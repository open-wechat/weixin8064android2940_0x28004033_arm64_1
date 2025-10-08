package y65;

/* loaded from: classes12.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.t f432589d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f432590e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f432591f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(v1.t tVar, String str, int i16) {
        super(2);
        this.f432589d = tVar;
        this.f432590e = str;
        this.f432591f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f432591f | 1;
        n0.d(this.f432589d, this.f432590e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
