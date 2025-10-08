package ya5;

import bb5.g;
import com.tencent.mm.zoomimage.subsampling.internal.y1;
import eb5.a1;
import eb5.o0;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes14.dex */
public final class b implements y1 {

    /* renamed from: a */
    public final /* synthetic */ e f433471a;

    public b(e eVar) {
        this.f433471a = eVar;
    }

    public void a(long j16) {
        g gVar = this.f433471a.f433474a;
        ((g3) gVar.f14112f).i(new wa5.g(j16));
        a1 a1Var = gVar.f14109c;
        a1Var.getClass();
        wa5.b.d();
        if (wa5.g.a(a1Var.f220157g, j16)) {
            return;
        }
        a1Var.f220157g = j16;
        a1Var.f220151a.a(new o0(a1Var, j16));
        a1.e(a1Var, "contentOriginSizeChanged", false, 2, null);
    }
}
