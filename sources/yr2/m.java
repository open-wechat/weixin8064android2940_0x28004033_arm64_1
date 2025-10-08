package yr2;

import oh5.f0;

/* loaded from: classes7.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f438967d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(1);
        this.f438967d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p it = (p) obj;
        kotlin.jvm.internal.o.g(it, "it");
        n nVar = this.f438967d;
        nVar.f438970a.offer(it);
        nVar.f438971b.add(it.f438946d);
        return f0.f319900a;
    }
}
