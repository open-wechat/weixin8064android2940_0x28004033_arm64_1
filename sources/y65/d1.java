package y65;

/* loaded from: classes12.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f432525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f432526e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f432527f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(String str, di5.a aVar, int i16) {
        super(2);
        this.f432525d = str;
        this.f432526e = aVar;
        this.f432527f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f432527f | 1;
        i1.d(this.f432525d, this.f432526e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
