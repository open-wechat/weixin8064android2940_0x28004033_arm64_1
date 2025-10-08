package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import nd4.d0;
import wq4.s25;
import wq4.t25;
import yy0.j1;

/* loaded from: classes13.dex */
public class l extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440563d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f440564e;

    public l(int i16, long j16, boolean z16) {
        this.f440563d = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new s25();
        lVar.f66575b = new t25();
        lVar.f66577d = 227;
        lVar.f66576c = "/cgi-bin/micromsg-bin/pstnreport";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440563d = oVarA;
        s25 s25Var = (s25) oVarA.f66620a.f66594a;
        s25Var.f409545g = i16;
        s25Var.f409546h = j16;
        s25Var.f409547i = z16 ? 1 : 0;
        vy2.d dVarCa = r.Ca();
        String str = "" + dVarCa.f387189l + "," + dVarCa.f387190m + "," + dVarCa.f387191n + "," + dVarCa.f387192o + "," + dVarCa.f387193p + "," + dVarCa.f387178a + "," + dVarCa.f387179b + "," + dVarCa.f387180c + "," + dVarCa.f387181d + "," + dVarCa.f387182e + "," + dVarCa.f387183f + "," + dVarCa.f387184g + "," + dVarCa.f387185h + "," + dVarCa.f387186i + "," + dVarCa.f387187j + "," + dVarCa.f387194q + "," + d0.e(a3.f181960a) + "," + dVarCa.A + "," + dVarCa.B + "," + dVarCa.C + "," + dVarCa.D + "," + dVarCa.E + dVarCa.f387202y + "," + dVarCa.G;
        m2.j("MicroMsg.IPCallReportHelper", "getPstnClientReportString, result: %s", str);
        s25Var.f409542d = j1.i(str);
        vy2.d dVarCa2 = r.Ca();
        String str2 = "" + dVarCa2.f387189l + "," + dVarCa2.f387190m + "," + dVarCa2.f387191n + dVarCa2.f387201x + "";
        m2.j("MicroMsg.IPCallReportHelper", "getPstnChannelReportString, result: %s", str2);
        s25Var.f409543e = j1.i(str2);
        vy2.d dVarCa3 = r.Ca();
        String str3 = "" + dVarCa3.f387189l + "," + dVarCa3.f387190m + "," + dVarCa3.f387191n + dVarCa3.f387200w + "";
        m2.j("MicroMsg.IPCallReportHelper", "getPstnEngineReport, result: %s", str3);
        s25Var.f409544f = j1.i(str3);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440564e = u0Var;
        return dispatch(sVar, this.f440563d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 227;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallReport", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        u0 u0Var = this.f440564e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
