package zv4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;
import java.io.IOException;
import java.util.List;

/* loaded from: classes8.dex */
public final class e implements y20.q {
    @Override // y20.q
    public void a(y20.l info) throws ClassNotFoundException, IOException {
        kotlin.jvm.internal.o.g(info, "info");
        t tVarG = t.g();
        tVarG.getClass();
        oy2.b bVar = (oy2.b) info;
        m2.j("MicroMsg.UDRLogic", "processBugFixCDNMessage projectId:%s,name:%s,localVersion:%d,newVersion:%d,", bVar.R0(), bVar.V0(), Integer.valueOf(bVar.field_baseVersion), Integer.valueOf(bVar.field_resourceVersion));
        if (x8.K0(bVar.R0()) || x8.K0(bVar.V0())) {
            m2.e("MicroMsg.UDRLogic", "processBugFixCDNMessage invalid argc", null);
            return;
        }
        WxUdrResource wxUdrResourceH = tVarG.h(bVar.R0(), bVar.V0());
        if (wxUdrResourceH == null || bVar.field_baseVersion != wxUdrResourceH.version) {
            m2.j("MicroMsg.UDRLogic", "processMagicBootsCmd version not match ", null);
        } else {
            n.f447731f.b(bVar, wxUdrResourceH, null, UDRConstants$UDRResourceScene.BugFixCDN, null, false);
        }
    }

    @Override // y20.q
    public void b(String projectId, List nameList) throws ClassNotFoundException, IOException {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(nameList, "nameList");
        m2.j("MicroMsg.UDRCheckerListener", "receiveCheckUpdateBackendMessage projectId:".concat(projectId), null);
        wv4.h hVarGa = ((v0) ((c0) n0.c(c0.class))).ga(projectId);
        t.g().d(projectId, nameList, 0, hVarGa != null ? hVarGa.getParameter() : null, null);
    }

    @Override // y20.q
    public void c(String projectId, List list) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
    }

    @Override // y20.q
    public void d(String projectId, String name, int i16, String str) throws ClassNotFoundException, IOException {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        t tVarG = t.g();
        tVarG.getClass();
        m2.j("MicroMsg.UDRLogic", "processGetSpecifiedResourceMessage projectId:%s,name:%s,version:%d,extInfo:%s", projectId, name, Integer.valueOf(i16), str);
        if (x8.K0(projectId) || x8.K0(name)) {
            m2.e("MicroMsg.UDRLogic", "processGetSpecifiedResourceMessage invalid argc", null);
        } else {
            tVarG.n(projectId, name, i16, str);
        }
    }
}
