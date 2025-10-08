package yw3;

import com.tencent.mm.memory.r;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.m0;
import com.tencent.mm.plugin.sns.model.w7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import pw3.q0;
import pw3.x0;
import wq4.q84;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f440120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f440121e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dm.g f440122f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f440123g;

    public c(d dVar, String str, int i16, dm.g gVar) {
        this.f440123g = dVar;
        this.f440120d = str;
        this.f440121e = i16;
        this.f440122f = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase$1$1");
        d dVar = this.f440123g;
        if (9 == dVar.f440126f.f440131f.f440089f) {
            dm.h hVar = (dm.h) dVar.f440124d;
            if (hVar.K1 == hVar.M1) {
                f.g().remove(this.f440123g.f440126f.f440131f.f());
            }
        } else {
            f.g().remove(this.f440123g.f440126f.f440131f.f());
        }
        q0 q0Var = this.f440123g.f440126f.f440131f.f440091h;
        int iA = q0Var == null ? -1 : q0Var.a();
        String str = this.f440120d;
        Integer numValueOf = Integer.valueOf(this.f440121e);
        a aVar = this.f440123g.f440126f.f440131f;
        m2.j("MicroMsg.SnsCdnDownloadBase", "[%s][media:%s]download done result: %d, url:%s, mediaID:%s, totalSize: %d, runningTasksSize: %d decodetype:%d", "[image-flow]", str, numValueOf, aVar.f440086c, aVar.f440085b, Long.valueOf(this.f440122f.field_fileLength), Integer.valueOf(f.g().size()), Integer.valueOf(iA));
        a aVar2 = this.f440123g.f440126f.f440131f;
        boolean z16 = aVar2.f440087d;
        if (!z16 || this.f440121e == 2) {
            if (!z16 && ((i16 = aVar2.f440089f) == 4 || i16 == 6)) {
                l4.Na().L(this.f440123g.f440126f.f440131f.f440085b, this.f440123g.f440126f.f440131f.d() + x0.T(this.f440123g.f440126f.f440132g));
            }
        } else if (9 == aVar2.f440089f) {
            w7.e(((q84) aVar2.f440099p.get(this.f440122f.f214930h)).f408099d, this.f440123g.f440126f.f440131f.f440097n);
            f fVar = this.f440123g.f440126f;
            int i17 = this.f440122f.f214930h;
            fVar.getClass();
            SnsMethodCalculate.markStartTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
            if (l4.Fd()) {
                SnsMethodCalculate.markEndTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
            } else {
                a aVar3 = fVar.f440131f;
                q0 q0Var2 = (q0) aVar3.f440100q.get(i17);
                q84 q84Var = (q84) aVar3.f440099p.get(i17);
                m2.j("MicroMsg.SnsCdnDownloadBase", "thumbAddDecode index: %d decodeType: %d.", Integer.valueOf(i17), Integer.valueOf(q0Var2.a()));
                l4.Na().K(q84Var.f408099d, (r) fVar.f440130e.get(i17), q0Var2.a());
                String strY = q0Var2.a() == 0 ? x0.y(0, q0Var2.c()) : null;
                m2.j("MicroMsg.SnsCdnDownloadBase", "[%s][media:%s]thumbAddDecode cacheName2: %s.", "[image-flow]", q84Var.f408099d, strY);
                i1 i1VarNa = l4.Na();
                String str2 = q84Var.f408099d;
                i1VarNa.getClass();
                SnsMethodCalculate.markStartTimeMs("setRefImageView", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                i1VarNa.t0(str2, strY, null);
                SnsMethodCalculate.markEndTimeMs("setRefImageView", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                SnsMethodCalculate.markEndTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
            }
        } else {
            w7.e(aVar2.f440085b, aVar2.f440097n);
            this.f440123g.f440126f.s();
        }
        a aVar4 = this.f440123g.f440126f.f440131f;
        int i18 = aVar4.f440089f;
        if (9 == i18) {
            q84 q84Var2 = (q84) aVar4.f440099p.get(this.f440122f.f214930h);
            dm.h hVar2 = (dm.h) this.f440123g.f440124d;
            if ((hVar2.K1 == hVar2.M1) && !hVar2.N1) {
                hVar2.N1 = true;
                long j16 = this.f440123g.f440125e;
                boolean z17 = x8.f182599a;
                long jCurrentTimeMillis = System.currentTimeMillis() - j16;
                m2.j("MicroMsg.SnsCdnDownloadBase", "[%s][media:%s]group download, feed cost: %d.", "[image-flow]", this.f440120d, Long.valueOf(jCurrentTimeMillis));
                g0 g0Var = g0.INSTANCE;
                g0Var.B(1040L, 3L, jCurrentTimeMillis);
                g0Var.y(1040, 4);
                g0Var.B(1040L, 9L, jCurrentTimeMillis);
                g0Var.B(1040L, 10L, hVar2.K1);
            }
            f fVar2 = this.f440123g.f440126f;
            e eVar = fVar2.f440128c;
            int i19 = this.f440121e;
            int iE = fVar2.f440131f.e();
            a aVar5 = this.f440123g.f440126f.f440131f;
            boolean z18 = aVar5.f440087d;
            String strF = aVar5.f();
            dm.g gVar = this.f440122f;
            ((m0) eVar).v(i19, q84Var2, iE, z18, strF, (int) gVar.field_fileLength, gVar.f214930h, hVar2.K1 == hVar2.M1);
        } else {
            if (1 == i18) {
                m0 m0VarZb = l4.Zb();
                String str3 = this.f440123g.f440126f.f440131f.f440085b;
                m0VarZb.getClass();
                SnsMethodCalculate.markStartTimeMs("removeMediaId", "com.tencent.mm.plugin.sns.model.DownloadManager");
                boolean zRemove = m0VarZb.f154698s.remove(str3);
                SnsMethodCalculate.markEndTimeMs("removeMediaId", "com.tencent.mm.plugin.sns.model.DownloadManager");
                if (zRemove) {
                    long j17 = this.f440123g.f440125e;
                    boolean z19 = x8.f182599a;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j17;
                    m2.j("MicroMsg.SnsCdnDownloadBase", "[%s][media:%s]single download cost: %d.", "[image-flow]", this.f440120d, Long.valueOf(jCurrentTimeMillis2));
                    g0 g0Var2 = g0.INSTANCE;
                    g0Var2.B(1040L, 6L, jCurrentTimeMillis2);
                    g0Var2.y(1040, 7);
                }
            }
            if (this.f440123g.f440126f.f440131f.f440089f == 4) {
                StringBuilder sb6 = new StringBuilder("[%s][media:%s]sight download cost=");
                long j18 = this.f440123g.f440125e;
                boolean z26 = x8.f182599a;
                sb6.append(System.currentTimeMillis() - j18);
                m2.j("MicroMsg.SnsCdnDownloadBase", sb6.toString(), "[image-flow]", this.f440123g.f440126f.f440131f.f440085b);
            }
            f fVar3 = this.f440123g.f440126f;
            e eVar2 = fVar3.f440128c;
            int i26 = this.f440121e;
            q84 q84Var3 = fVar3.f440132g;
            int iE2 = fVar3.f440131f.e();
            a aVar6 = this.f440123g.f440126f.f440131f;
            ((m0) eVar2).v(i26, q84Var3, iE2, aVar6.f440087d, aVar6.f(), (int) this.f440122f.field_fileLength, -1, true);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase$1$1");
    }
}
