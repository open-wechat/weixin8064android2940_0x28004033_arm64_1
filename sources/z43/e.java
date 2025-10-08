package z43;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.e0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f441926a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f441927b;

    public e(g gVar, d dVar) {
        this.f441926a = gVar;
        this.f441927b = dVar;
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void a(ArrayList srcDataList, ImageQBarDataBean info, boolean z16) {
        o.g(srcDataList, "srcDataList");
        o.g(info, "info");
        g gVar = this.f441926a;
        gVar.K3().a().a();
        a aVar = (a) gVar.J3(a.class);
        if (aVar != null) {
            aVar.e3(this.f441927b, info, z16);
        }
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void b(ArrayList srcDataList) {
        o.g(srcDataList, "srcDataList");
    }
}
