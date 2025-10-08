package zv4;

import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public final class m implements g1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f447730d;

    public m(n nVar) {
        this.f447730d = nVar;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        n nVar = this.f447730d;
        if (nVar.f447733d.contains(Long.valueOf(j16))) {
            m2.e("MicroMsg.UDRDownload", "down fail, id:%d,errCode:%d", Long.valueOf(j16), Integer.valueOf(i16));
            k kVar = (k) ((ConcurrentHashMap) nVar.f447734e).get(Long.valueOf(j16));
            if (kVar != null) {
                z zVar = z.f447768a;
                y20.l lVar = kVar.f447719d;
                zVar.a(2001, i16, ((oy2.b) lVar).R0(), ((oy2.b) lVar).V0(), ((oy2.b) lVar).field_resourceVersion, kVar.f447722g, kVar.f447723h);
                aw4.b.f10191a.e(kVar.f447719d, 2, 2001, i16, kVar.f447725j, kVar.f447724i);
            }
            nVar.f447733d.remove(Long.valueOf(j16));
            ((ConcurrentHashMap) nVar.f447734e).remove(Long.valueOf(j16));
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String savedFilePath, boolean z16) {
        y20.l lVar;
        y20.l lVar2;
        kotlin.jvm.internal.o.g(savedFilePath, "savedFilePath");
        if (this.f447730d.f447733d.contains(Long.valueOf(j16))) {
            m2.j("MicroMsg.UDRDownload", "onTaskFinished id:%s savedFilePath:%s", Long.valueOf(j16), savedFilePath);
            k kVar = (k) ((ConcurrentHashMap) this.f447730d.f447734e).get(Long.valueOf(j16));
            u0 u0Var = t0.f344539d;
            l lVar3 = new l(this.f447730d, kVar, j16, savedFilePath);
            StringBuilder sb6 = new StringBuilder("UDRDownload#");
            String strV0 = null;
            sb6.append((kVar == null || (lVar2 = kVar.f447719d) == null) ? null : ((oy2.b) lVar2).R0());
            sb6.append('#');
            if (kVar != null && (lVar = kVar.f447719d) != null) {
                strV0 = ((oy2.b) lVar).V0();
            }
            sb6.append(strV0);
            ((t0) u0Var).h(lVar3, sb6.toString());
            this.f447730d.f447733d.remove(Long.valueOf(j16));
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String url, long j17, long j18) {
        kotlin.jvm.internal.o.g(url, "url");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String savedFilePath) {
        kotlin.jvm.internal.o.g(savedFilePath, "savedFilePath");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String savedFilePath) {
        kotlin.jvm.internal.o.g(savedFilePath, "savedFilePath");
        if (this.f447730d.f447733d.contains(Long.valueOf(j16))) {
            m2.j("MicroMsg.UDRDownload", "onTaskStarted id:%s savedFilePath:%s", Long.valueOf(j16), savedFilePath);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        n nVar = this.f447730d;
        nVar.f447733d.remove(Long.valueOf(j16));
        ((ConcurrentHashMap) nVar.f447734e).remove(Long.valueOf(j16));
    }
}
