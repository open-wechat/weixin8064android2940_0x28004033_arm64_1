package z65;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v1.t f442136d;

    /* renamed from: e */
    public final /* synthetic */ String f442137e;

    /* renamed from: f */
    public final /* synthetic */ int f442138f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(v1.t tVar, String str, int i16) {
        super(2);
        this.f442136d = tVar;
        this.f442137e = str;
        this.f442138f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f442138f | 1;
        p.c(this.f442136d, this.f442137e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
