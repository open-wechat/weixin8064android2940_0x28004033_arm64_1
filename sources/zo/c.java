package zo;

import wq4.al2;

/* loaded from: classes9.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f446417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(0);
        this.f446417d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar = this.f446417d;
        sp2.i iVar = new sp2.i(dVar);
        al2 al2Var = dVar.f446419m;
        iVar.f357904i = al2Var != null ? al2Var.getInteger(7) : 0;
        return iVar;
    }
}
