package z0;

/* loaded from: classes12.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.d f440895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(v1.d dVar) {
        super(2);
        this.f440895d = dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long j16 = ((i3.q) obj).f266512a;
        i3.s layoutDirection = (i3.s) obj2;
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        return new i3.m(((v1.g) this.f440895d).a(0L, j16, layoutDirection));
    }
}
