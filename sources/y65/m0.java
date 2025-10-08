package y65;

/* loaded from: classes12.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f432608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f432609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f432610f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v1.t f432611g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f432612h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(String str, String str2, String str3, v1.t tVar, int i16) {
        super(2);
        this.f432608d = str;
        this.f432609e = str2;
        this.f432610f = str3;
        this.f432611g = tVar;
        this.f432612h = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        n0.g(this.f432608d, this.f432609e, this.f432610f, this.f432611g, (j1.o) obj, this.f432612h | 1);
        return oh5.f0.f319900a;
    }
}
