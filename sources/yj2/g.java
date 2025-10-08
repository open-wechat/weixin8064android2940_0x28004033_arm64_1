package yj2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f437311d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m mVar) {
        super(0);
        this.f437311d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f437311d.f437342f;
        if (oVar != null) {
            e eVar = (e) oVar;
            if (eVar.f437301g) {
                String strJ = eVar.j();
                StringBuilder sb6 = new StringBuilder("resume: ");
                FinderObject finderObject = ((zd2.v0) eVar.f437296b.a(zd2.v0.class)).f444180m;
                sb6.append(finderObject != null ? qd2.a.f335566a.x(finderObject, -1) : null);
                m2.j(strJ, sb6.toString(), null);
                if (!eVar.i().f()) {
                    eVar.i().f366092d.L.b(2);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
