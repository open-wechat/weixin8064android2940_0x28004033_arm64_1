package yy2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.io.IOException;
import nt0.n8;
import wq4.hi3;
import wq4.ii3;

/* loaded from: classes10.dex */
public class g extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f440546d;

    /* renamed from: e */
    public ii3 f440547e = null;

    /* renamed from: f */
    public u0 f440548f;

    public g(int i16) {
        this.f440546d = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hi3();
        lVar.f66575b = new ii3();
        lVar.f66577d = CdnLogic.kAppTypeFestivalImage;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getwechatoutcoupons";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440546d = oVarA;
        hi3 hi3Var = (hi3) oVarA.f66620a.f66594a;
        hi3Var.f400812d = i16;
        hi3Var.f400813e = ((Integer) n8.b().q().m(y2.USERFINO_IPCALL_REDDOT_RECHARGE_VERSION_INT, 0)).intValue();
        hi3Var.f400814f = ((Integer) n8.b().q().m(y2.USERINFO_IPCALL_ADDRESS_ACCOUNT_ACTIVITY_TYPE_VERSION_INT, 0)).intValue();
        m2.j("MicroMsg.NetSceneIPCallGetWeChatOutCoupons", "NetSceneIPCallGetWeChatOutCoupons Scene:%d, RechargeWordingVersion:%d,AccountActivityWordingVersion:%d", Integer.valueOf(hi3Var.f400812d), Integer.valueOf(hi3Var.f400813e), Integer.valueOf(hi3Var.f400814f));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440548f = u0Var;
        return dispatch(sVar, this.f440546d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return CdnLogic.kAppTypeFestivalImage;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallGetWeChatOutCoupons", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        ii3 ii3Var = (ii3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f440547e = ii3Var;
        if ((i17 == 0 || i18 == 0) && i17 == 0 && i18 == 0 && ii3Var != null) {
            m2.j("MicroMsg.IPCallUtil", "[royle]begin save response,Balance:%s,PVWording:%s,Coupons:%s,Wording:%s,Title:%s,Desc:%s,ImgPath:%s,UrlPath:%s,SmsDesc:%s,PackageMsg:%s", ii3Var.f401612m, ii3Var.f401613n, ii3Var.f401606d, ii3Var.f401607e, ii3Var.f401608f, ii3Var.f401609g, ii3Var.f401610h, ii3Var.f401611i, ii3Var.f401614o, ii3Var.f401620u);
            try {
                n8.b().q().x(y2.USERINFO_IPCALL_ACCOUNT_CACHE_STRING, x8.l(ii3Var.toByteArray()));
            } catch (IOException e16) {
                m2.j("MicroMsg.IPCallUtil", "[royle]save exception:%s", e16.getMessage());
            }
        }
        u0 u0Var = this.f440548f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
