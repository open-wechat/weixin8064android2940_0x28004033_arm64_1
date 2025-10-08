package y65;

/* loaded from: classes12.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f432602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f432603e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(String str, int i16) {
        super(2);
        this.f432602d = str;
        this.f432603e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f432603e | 1;
        n0.f(this.f432602d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
