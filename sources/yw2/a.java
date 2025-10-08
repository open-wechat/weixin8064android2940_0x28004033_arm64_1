package yw2;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.data_report.c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.p5;
import xw2.f;
import xw2.h;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lyw2/a;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-generic-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class a implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        byte[] byteArray;
        Bundle bundle = (Bundle) obj;
        if (bundle != null && (byteArray = bundle.getByteArray("finderReportAffFinderTask")) != null) {
            p5 p5Var = new p5();
            p5Var.parseFrom(byteArray);
            boolean z16 = p5Var.f407092m;
            b bVar = b.f440082a;
            if (z16) {
                int i16 = p5Var.f407089g;
                int i17 = p5Var.f407088f;
                String targetPageName = p5Var.f407093n;
                o.f(targetPageName, "targetPageName");
                String pageSimpleName = p5Var.f407086d;
                o.f(pageSimpleName, "pageSimpleName");
                long j16 = p5Var.f407090h;
                String params = p5Var.f407091i;
                o.f(params, "params");
                if (bVar.c() && a3.q()) {
                    com.tencent.wechat.aff.data_report.b bVarA = bVar.a();
                    if (bVarA != null) {
                        c cVar = new c();
                        cVar.f202682d = pageSimpleName;
                        cVar.f202684f = i17;
                        cVar.f202686h = j16;
                        Map map = h.f427964a;
                        f fVar = (f) h.f427964a.get(targetPageName);
                        cVar.f202687i = fVar != null ? fVar.f427962b : false ? com.tencent.wechat.aff.data_report.a.PAGE_OUT : com.tencent.wechat.aff.data_report.a.DEFAULT;
                        cVar.f202688m = params;
                        cVar.f202685g = i16;
                        bVarA.d(cVar);
                    }
                    m2.j("MicroMsg.AffFinderReport", "onPageAppear: taskId: " + i16 + ", targetPageHC: " + i17 + ", targetPageName: " + targetPageName + ", targetSimpleName: " + pageSimpleName + ", timestamp: " + j16 + ", params: " + params, null);
                }
            } else {
                int i18 = p5Var.f407089g;
                int i19 = p5Var.f407088f;
                String targetPageName2 = p5Var.f407093n;
                o.f(targetPageName2, "targetPageName");
                bVar.d(i18, i19, targetPageName2, p5Var.f407090h);
            }
        }
        return new IPCVoid();
    }
}
