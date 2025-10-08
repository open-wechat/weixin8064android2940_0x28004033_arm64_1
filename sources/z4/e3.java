package z4;

/* loaded from: classes12.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f441474d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(d3 d3Var) {
        super(3);
        this.f441474d = d3Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        a1 type = (a1) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        y0 state = (y0) obj3;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(state, "state");
        ((p3) this.f441474d).d(type, zBooleanValue, state);
        return oh5.f0.f319900a;
    }
}
