package zv4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.List;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f447709d;

    public g(h hVar) {
        this.f447709d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr;
        int i16;
        boolean z16;
        this.f447709d.getClass();
        Object[] objArr2 = null;
        m2.j("MicroMsg.UDRCheckerListener", "call doCleanUDR", null);
        j jVar = j.f447715a;
        m2.j("MicroMsg.UDRCleaner", "doCleanResource start", null);
        List<WxUdrResource> listF = t.g().f();
        if (listF != null && (!listF.isEmpty())) {
            for (WxUdrResource wxUdrResource : listF) {
                if (wxUdrResource != null) {
                    synchronized (jVar) {
                        r4 r4VarDa = ((v0) ((c0) n0.c(c0.class))).da("UDRClean");
                        if (r4VarDa != null) {
                            int iAa = ((v0) ((c0) n0.c(c0.class))).aa(wxUdrResource.g(), wxUdrResource.getName());
                            long j16 = r4VarDa.getLong(wxUdrResource.f(), 0L);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long j17 = jCurrentTimeMillis - j16;
                            m2.j("MicroMsg.UDRCleaner", "resourceStillValid:%s,currentTime:%d,lastTime:%d,duration:%d,interval:%d", wxUdrResource.f(), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(iAa));
                            if (iAa < 0) {
                                iAa = 14;
                            }
                            if (j17 < iAa * 86400000) {
                                m2.j("MicroMsg.UDRCleaner", "resourceStillValid It's not time to clean", null);
                                z16 = true;
                            } else {
                                m2.j("MicroMsg.UDRCleaner", "resourceStillValid could clean", null);
                                z16 = false;
                            }
                        } else {
                            z16 = false;
                        }
                    }
                    if (!z16) {
                        String strA = u.f447749a.a(wxUdrResource.g(), wxUdrResource.getName());
                        if (strA != null) {
                            String strI = w6.i(strA, true);
                            kotlin.jvm.internal.o.d(strI);
                            r6 r6Var = new r6(z7.a(strI));
                            if (r6Var.m()) {
                                r6[] r6VarArrE = r6Var.E();
                                if (r6VarArrE != null) {
                                    for (r6 r6Var2 : r6VarArrE) {
                                        m2.j("MicroMsg.UDRCleaner", "local path:%s,resource md5:%s", r6Var2.t(), wxUdrResource.getMd5());
                                        if (!kotlin.jvm.internal.o.b(r6Var2.t(), w6.i(wxUdrResource.getPath(), true)) && !kotlin.jvm.internal.o.b(r6Var2.t(), w6.i(wxUdrResource.postPath, true))) {
                                            m2.j("MicroMsg.UDRCleaner", "delete old version folder.", null);
                                            w6.f(r6Var2.t());
                                            w6.h(r6Var2.t());
                                        }
                                    }
                                    aw4.b bVar = aw4.b.f10191a;
                                    String strG = wxUdrResource.g();
                                    String name = wxUdrResource.getName();
                                    int i17 = wxUdrResource.version;
                                    float fFa = ((v0) ((c0) n0.c(c0.class))).fa(strG, name);
                                    if (fFa <= 0.0f) {
                                        fFa = 0.01f;
                                    }
                                    bVar.b(strG, name, i17, i17, UDRConstants$UDRResourceScene.Clean, 0, 0, 0, 0, fFa);
                                } else {
                                    objArr = null;
                                    m2.j("MicroMsg.UDRCleaner", "files is empty", null);
                                    objArr2 = objArr;
                                }
                            } else {
                                m2.j("MicroMsg.UDRCleaner", "resource %s dir not exist", wxUdrResource.f());
                            }
                        }
                        objArr2 = null;
                    }
                }
                objArr = null;
                m2.j("MicroMsg.UDRCleaner", "resource is busy now", null);
                objArr2 = objArr;
            }
        }
        m2.j("MicroMsg.UDRCleaner", "doCleanResource end", objArr2);
    }
}
