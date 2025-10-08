package z0;

/* loaded from: classes10.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.b f440837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v1.b bVar) {
        super(2);
        this.f440837d = bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        i3.s layoutDirection = (i3.s) obj2;
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        return Integer.valueOf(((v1.e) this.f440837d).a(0, iIntValue, layoutDirection));
    }
}
