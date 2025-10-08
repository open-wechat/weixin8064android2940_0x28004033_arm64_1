package z0;

/* loaded from: classes10.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.c f440841d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v1.c cVar) {
        super(2);
        this.f440841d = cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        kotlin.jvm.internal.o.g((i3.s) obj2, "<anonymous parameter 1>");
        return Integer.valueOf(((v1.f) this.f440841d).a(0, iIntValue));
    }
}
