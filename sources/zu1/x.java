package zu1;

import oh5.f0;

/* loaded from: classes10.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f447538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar) {
        super(0);
        this.f447538d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f447538d;
        hv1.j jVar = zVar.f447549i;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mixPixelBuffer");
            throw null;
        }
        jVar.f265281k.post(new hv1.i(new w(zVar)));
        return f0.f319900a;
    }
}
