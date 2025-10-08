package zu1;

import oh5.f0;

/* loaded from: classes10.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f447537d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar) {
        super(0);
        this.f447537d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f447537d;
        boolean z16 = zVar.f447550j > 0;
        f fVar = zVar.f447552l;
        if (fVar != null) {
            fVar.f447481b.post(new e(fVar, new r(zVar, z16)));
        }
        hv1.j jVar = zVar.f447549i;
        if (jVar != null) {
            jVar.f265281k.post(new hv1.i(new hv1.e(jVar)));
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("mixPixelBuffer");
        throw null;
    }
}
