package zu1;

import oh5.f0;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f447533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(z zVar) {
        super(1);
        this.f447533d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        byte[] it = (byte[]) obj;
        kotlin.jvm.internal.o.g(it, "it");
        z zVar = this.f447533d;
        a0 a0Var = zVar.f447548h;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("videoDecoder");
            throw null;
        }
        a0Var.b(false);
        f fVar = zVar.f447552l;
        if (fVar != null) {
            fVar.f447481b.post(new d(fVar, it, -1L));
        }
        return f0.f319900a;
    }
}
