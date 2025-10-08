package z0;

/* loaded from: classes12.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.b f440908d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(v1.b bVar) {
        super(2);
        this.f440908d = bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long j16 = ((i3.q) obj).f266512a;
        i3.s layoutDirection = (i3.s) obj2;
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        return new i3.m(i3.n.a(((v1.e) this.f440908d).a(0, (int) (j16 >> 32), layoutDirection), 0));
    }
}
