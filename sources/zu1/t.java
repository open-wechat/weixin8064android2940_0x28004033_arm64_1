package zu1;

import oh5.f0;

/* loaded from: classes10.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f447534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z zVar) {
        super(1);
        this.f447534d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        z zVar = this.f447534d;
        if (zBooleanValue) {
            a0 a0Var = zVar.f447548h;
            if (a0Var == null) {
                kotlin.jvm.internal.o.o("videoDecoder");
                throw null;
            }
            a0Var.b(false);
        } else {
            hv1.j jVar = zVar.f447549i;
            if (jVar == null) {
                kotlin.jvm.internal.o.o("mixPixelBuffer");
                throw null;
            }
            s sVar = new s(zVar);
            hv1.k kVar = jVar.f265279i;
            if (kVar == null) {
                kotlin.jvm.internal.o.o("renderer");
                throw null;
            }
            byte[] bArr = new byte[kVar.f265287c * kVar.f265288d * 4];
            kVar.f265284J.position(0);
            kVar.f265284J.get(bArr);
            sVar.invoke(bArr);
        }
        return f0.f319900a;
    }
}
