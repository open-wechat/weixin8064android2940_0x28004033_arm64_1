package zx4;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ t f448113d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar) {
        super(2);
        this.f448113d = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i action = (i) obj;
        i targetAction = (i) obj2;
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(targetAction, "targetAction");
        if (action.priority() > targetAction.priority()) {
            action.getType();
            targetAction.getType();
            this.f448113d.b(targetAction.getType());
        }
        return oh5.f0.f319900a;
    }
}
