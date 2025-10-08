package y65;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.t f432582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f432583e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f432584f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f432585g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f432586h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f432587i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(v1.t tVar, String str, Long l16, String str2, int i16, int i17) {
        super(2);
        this.f432582d = tVar;
        this.f432583e = str;
        this.f432584f = l16;
        this.f432585g = str2;
        this.f432586h = i16;
        this.f432587i = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        n0.c(this.f432582d, this.f432583e, this.f432584f, this.f432585g, (j1.o) obj, this.f432586h | 1, this.f432587i);
        return oh5.f0.f319900a;
    }
}
