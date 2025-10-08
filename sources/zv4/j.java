package zv4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f447715a = new j();

    public final void a(WxUdrResource curResource, WxUdrResource wxUdrResource) {
        kotlin.jvm.internal.o.g(curResource, "curResource");
        m2.j("MicroMsg.UDRCleaner", "doCleanResource start key:%s", curResource.f());
        if (wxUdrResource == null || x8.K0(wxUdrResource.f())) {
            m2.j("MicroMsg.UDRCleaner", "doCleanResource invaild resource", null);
            return;
        }
        String strA = u.f447749a.a(curResource.g(), curResource.getName());
        if (strA == null) {
            return;
        }
        String strI = w6.i(strA, true);
        kotlin.jvm.internal.o.d(strI);
        r6 r6Var = new r6(z7.a(strI));
        if (r6Var.m()) {
            m2.j("MicroMsg.UDRCleaner", "resource md5:%s,last resource md5:%s", curResource.getMd5(), wxUdrResource.getMd5());
            r6[] r6VarArrE = r6Var.E();
            if (r6VarArrE != null) {
                for (r6 r6Var2 : r6VarArrE) {
                    m2.j("MicroMsg.UDRCleaner", "local path:%s", r6Var2.t());
                    if (!kotlin.jvm.internal.o.b(r6Var2.t(), w6.i(curResource.getPath(), true)) && !kotlin.jvm.internal.o.b(r6Var2.t(), w6.i(curResource.postPath, true)) && !kotlin.jvm.internal.o.b(r6Var2.t(), w6.i(wxUdrResource.getPath(), true)) && !kotlin.jvm.internal.o.b(r6Var2.t(), w6.i(wxUdrResource.postPath, true))) {
                        m2.j("MicroMsg.UDRCleaner", "delete old version folder.", null);
                        w6.f(r6Var2.t());
                        w6.h(r6Var2.t());
                    }
                }
            } else {
                m2.j("MicroMsg.UDRCleaner", "files is empty", null);
            }
        } else {
            m2.j("MicroMsg.UDRCleaner", "resource %s dir not exist", curResource.f());
        }
        m2.j("MicroMsg.UDRCleaner", "doCleanResource end", null);
    }
}
