package zd2;

/* loaded from: classes3.dex */
public final class v5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f444272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(sf2.j5 j5Var) {
        super(1);
        this.f444272d = j5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j5 local = (sf2.j5) obj;
        kotlin.jvm.internal.o.g(local, "local");
        return Boolean.valueOf((local instanceof qd2.h0) && ((qd2.h0) local).f335587w == ((qd2.h0) this.f444272d).f335587w);
    }
}
