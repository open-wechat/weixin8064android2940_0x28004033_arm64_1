package zk3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.dc6;
import wq4.ec6;

/* loaded from: classes8.dex */
public class j extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final o f445918d;

    /* renamed from: e, reason: collision with root package name */
    public ec6 f445919e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f445920f;

    public j(String str, String str2, String str3, String str4, long j16, String str5, String str6, String str7) {
        l lVar = new l();
        lVar.f66574a = new dc6();
        lVar.f66575b = new ec6();
        lVar.f66577d = 2817;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphonepaycheck";
        o oVarA = lVar.a();
        this.f445918d = oVarA;
        dc6 dc6Var = (dc6) oVarA.f66620a.f66594a;
        dc6Var.f397275d = str;
        dc6Var.f397276e = str2;
        dc6Var.f397277f = str3;
        dc6Var.f397278g = str4;
        dc6Var.f397279h = j16;
        dc6Var.f397280i = str5;
        dc6Var.f397281m = str6;
        dc6Var.f397282n = str7;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecord", "do scene NetSceneMobileRemitPayCheck reqKey:%s transferId:%s transactionId:%s receiverOpenid:%s fee:%s extendStr:%s rcvrToken:%s placeorderToken:%s", str, str2, str3, str4, Long.valueOf(j16), str5, str6, str7);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f445920f = u0Var;
        return dispatch(sVar, this.f445918d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2817;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecord", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ec6 ec6Var = (ec6) ((o) v0Var).f66621b.f66604a;
        this.f445919e = ec6Var;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecord", "ret_code: %s, ret_msg: %s", Integer.valueOf(ec6Var.f398105d), this.f445919e.f398106e);
        u0 u0Var = this.f445920f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
