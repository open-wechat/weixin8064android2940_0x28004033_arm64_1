package zx4;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f448122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f448123e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, int i16) {
        super(2);
        this.f448122d = tVar;
        this.f448123e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i action = (i) obj;
        i targetAction = (i) obj2;
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(targetAction, "targetAction");
        if (action.priority() < targetAction.priority()) {
            int i16 = this.f448123e;
            t tVar = this.f448122d;
            if (tVar.e(i16) == null) {
                targetAction.getType();
                tVar.i(targetAction.getType(), 4);
            }
        }
        return oh5.f0.f319900a;
    }
}
