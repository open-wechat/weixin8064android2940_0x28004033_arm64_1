package zd2;

/* loaded from: classes3.dex */
public final class u5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f444113d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(sf2.j5 j5Var) {
        super(1);
        this.f444113d = j5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j5 local = (sf2.j5) obj;
        kotlin.jvm.internal.o.g(local, "local");
        return Boolean.valueOf((local instanceof qd2.m0) && ((qd2.m0) local).f335607w == ((qd2.m0) this.f444113d).f335607w);
    }
}
