package y65;

/* loaded from: classes12.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ d f432598d;

    /* renamed from: e */
    public final /* synthetic */ d f432599e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f432600f;

    /* renamed from: g */
    public final /* synthetic */ int f432601g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(d dVar, d dVar2, di5.l lVar, int i16) {
        super(2);
        this.f432598d = dVar;
        this.f432599e = dVar2;
        this.f432600f = lVar;
        this.f432601g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f432601g | 1;
        d dVar = this.f432599e;
        di5.l lVar = this.f432600f;
        p1.a(this.f432598d, dVar, lVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
