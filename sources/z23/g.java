package z23;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0;
import com.tencent.mm.vfs.w6;
import gx.p1;
import hx.f1;
import hx.q1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l23.a0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lz23/g;", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/d;", "<init>", "()V", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
@w23.a(name = m0.NAME)
/* loaded from: classes.dex */
public final class g extends com.tencent.mm.plugin.magicbrush.jsapi.base.d {
    @Override // com.tencent.mm.plugin.magicbrush.jsapi.base.d
    public void c(a0 data) {
        o.g(data, "data");
        long jOptLong = data.optLong("downloadId", -1L);
        ((p1) ((q1) n0.c(q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jOptLong);
        if (aVarC != null && aVarC.field_status == 3 && w6.k(aVarC.field_filePath)) {
            f1 f1Var = (f1) n0.c(f1.class);
            long j16 = aVarC.field_downloadId;
            f fVar = new f(this);
            ((gx.a) f1Var).getClass();
            rs1.l.a(j16, false, fVar);
        }
    }
}
