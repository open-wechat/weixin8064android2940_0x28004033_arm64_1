package z0;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.t f440860d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f440861e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v1.t tVar, int i16) {
        super(2);
        this.f440860d = tVar;
        this.f440861e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f440861e | 1;
        y.a(this.f440860d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
