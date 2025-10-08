package yr2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.di5;
import wq4.ei5;

/* loaded from: classes2.dex */
public final class e extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final String f438950m;

    public e(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f438950m = "MicroMsg.CgiGetForceNotifyInfoList";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        di5 di5Var = new di5();
        di5Var.f397373d = data;
        lVar.f66574a = di5Var;
        lVar.f66575b = new ei5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/scanappforcepush";
        lVar.f66577d = 3538;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ei5 resp = (ei5) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        boolean zA = j1.a();
        String str2 = this.f438950m;
        if (!zA) {
            m2.e(str2, "account nor ready", null);
            return;
        }
        m2.j(str2, "CgiGetForceNotifyAcceptInfo errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            return;
        }
        m2.e(str2, "report fail", null);
    }
}
