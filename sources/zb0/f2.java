package zb0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.util.Map;

/* loaded from: classes4.dex */
public class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f443280d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.webview.modeltools.j1 f443281e;

    public f2(g2 g2Var, String str, com.tencent.mm.plugin.webview.modeltools.j1 j1Var) {
        this.f443280d = str;
        this.f443281e = j1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map mapC = da.c(this.f443280d, "sysmsg", null);
        long jU = x8.U((String) mapC.get(".sysmsg.hijackconfig.expiretime"), Database.DictDefaultMatchValue);
        int i16 = 0;
        String str = ".sysmsg.hijackconfig.domainlist.domain";
        while (true) {
            if (i16 > 0) {
                str = ".sysmsg.hijackconfig.domainlist.domain" + i16;
            }
            i16++;
            String str2 = (String) mapC.get(str);
            if (x8.K0(str2)) {
                return;
            }
            com.tencent.mm.plugin.webview.modeltools.g0 g0Var = new com.tencent.mm.plugin.webview.modeltools.g0();
            g0Var.field_expireTime = jU;
            g0Var.field_host = str2;
            this.f443281e.insert(g0Var);
        }
    }
}
