package yy0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.k84;
import wq4.l84;

/* loaded from: classes8.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final x0 f440511a = new x0();

    /* renamed from: b, reason: collision with root package name */
    public static final String f440512b;

    /* renamed from: c, reason: collision with root package name */
    public static final mn0.i f440513c;

    static {
        String str = vj0.b.e() + "media_export.proto";
        f440512b = str;
        mn0.i iVar = new mn0.i(500);
        f440513c = iVar;
        m2.j("MicroMsg.MediaExportLogic", "readFromCache", null);
        byte[] bArrO = w6.O(str, 0, -1);
        iVar.clear();
        if (bArrO != null) {
            if (!(bArrO.length == 0)) {
                try {
                    k84 k84Var = new k84();
                    k84Var.parseFrom(bArrO);
                    LinkedList<l84> exportInfoList = k84Var.f402975d;
                    kotlin.jvm.internal.o.f(exportInfoList, "exportInfoList");
                    for (l84 l84Var : exportInfoList) {
                        iVar.put(l84Var.f403846d, l84Var);
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.MediaExportLogic", e16, "", new Object[0]);
                    w6.h(str);
                }
            }
        }
    }

    public final String a(String str) {
        if (str == null) {
            return null;
        }
        l84 l84Var = (l84) f440513c.get(str);
        String str2 = l84Var != null ? l84Var.f403847e : null;
        c();
        m2.j("MicroMsg.MediaExportLogic", "getExportUUID " + str + ", " + str2, null);
        return str2;
    }

    public final void b(String str, String str2) {
        if (str != null && str2 != null) {
            l84 l84Var = new l84();
            l84Var.f403846d = str;
            l84Var.f403847e = str2;
            f440513c.put(str, l84Var);
            c();
        }
        m2.j("MicroMsg.MediaExportLogic", "saveExportUUID " + str + ", " + str2, null);
    }

    public final void c() {
        Map mapL = f440513c.l();
        m2.j("MicroMsg.MediaExportLogic", "saveToCache " + mapL.size(), null);
        k84 k84Var = new k84();
        Iterator it = mapL.entrySet().iterator();
        while (it.hasNext()) {
            k84Var.f402975d.add(((Map.Entry) it.next()).getValue());
        }
        try {
            w6.S(f440512b, k84Var.toByteArray());
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaExportLogic", e16, "", new Object[0]);
        }
    }
}
