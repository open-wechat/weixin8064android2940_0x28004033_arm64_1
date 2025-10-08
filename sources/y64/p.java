package y64;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes14.dex */
public final class p implements s64.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f432444a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s64.r f432445b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r64.a f432446c;

    public p(v vVar, s64.r rVar, r64.a aVar) {
        this.f432444a = vVar;
        this.f432445b = rVar;
        this.f432446c = aVar;
    }

    @Override // s64.w
    public void a(int i16, dm.n nVar) {
        b74.r rVar;
        di5.p pVar;
        v vVar = this.f432444a;
        m2.j(vVar.f432459b, "startCdnDownload()#onStart " + vVar.w() + ' ' + i16, null);
        boolean zNa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_text_status_avoid_video_leak, true);
        boolean z16 = vVar.f432465h;
        r64.a aVar = this.f432446c;
        if (!z16 && zNa) {
            String mediaId = aVar.f342883s;
            kotlin.jvm.internal.o.f(mediaId, "mediaId");
            s64.r rVar2 = this.f432445b;
            rVar2.getClass();
            m2.j("MicroMsg.TP.CdnTaskController", "stopStreamDownloadTaskForAvoidLeak ".concat(mediaId), null);
            ah0.v.N("MicroMsg.Cdn.ThreadName", new s64.q(rVar2, mediaId));
            return;
        }
        if (i16 == 0) {
            vVar.S(true);
            q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
            if (bVar == null || (rVar = vVar.f432471n) == null) {
                return;
            }
            b74.r.b(rVar, new b74.b(bVar.U1, SystemClock.uptimeMillis()), null, 2, null);
            return;
        }
        if (i16 != 1) {
            return;
        }
        h hVar = vVar.f432463f;
        vVar.O = w6.l(hVar != null ? hVar.f432427e : null);
        q64.b bVar2 = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar2 != null) {
            h hVar2 = vVar.f432463f;
            long jL = w6.l(hVar2 != null ? hVar2.f432427e : null);
            bVar2.f333497g2 = jL;
            bVar2.f333498h2 = jL;
        }
        h hVar3 = vVar.f432463f;
        if (hVar3 != null) {
            hVar3.f432429g = true;
        }
        if (hVar3 != null) {
            hVar3.f432428f = true;
        }
        if (hVar3 != null && (pVar = hVar3.f432432m) != null) {
            pVar.invoke(aVar.f342883s, 0);
        }
        vVar.y(4);
    }

    @Override // s64.w
    public void b(int i16, dm.n nVar, dm.g gVar) {
        String str = this.f432444a.f432459b;
        StringBuilder sb6 = new StringBuilder("startCdnDownload() #onStop:");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(nVar != null ? nVar.field_mediaId : null);
        m2.j(str, sb6.toString(), null);
    }
}
