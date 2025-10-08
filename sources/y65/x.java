package y65;

/* loaded from: classes12.dex */
public final class x extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f432673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f432674e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(int i16, int i17) {
        super(2);
        this.f432673d = i16;
        this.f432674e = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f432674e | 1;
        n0.a(this.f432673d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
