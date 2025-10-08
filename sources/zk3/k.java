package zk3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fc6;
import wq4.gc6;

/* loaded from: classes10.dex */
public class k extends a {

    /* renamed from: t, reason: collision with root package name */
    public gc6 f445921t;

    /* renamed from: u, reason: collision with root package name */
    public final int f445922u;

    /* renamed from: v, reason: collision with root package name */
    public final int f445923v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f445924w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f445925x;

    public k(String str, String str2, String str3, double d16, String str4, int i16, String str5, String str6, boolean z16, String str7, boolean z17) {
        l lVar = new l();
        lVar.f66574a = new fc6();
        lVar.f66575b = new gc6();
        lVar.f66577d = 2878;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphoneplaceorder";
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f445904r = oVarA;
        fc6 fc6Var = (fc6) oVarA.f66620a.f66594a;
        fc6Var.f398969d = str;
        fc6Var.f398970e = str2;
        fc6Var.f398971f = str3;
        fc6Var.f398972g = (int) Math.round(100.0d * d16);
        fc6Var.f398973h = str4;
        fc6Var.f398974i = i16;
        fc6Var.f398975m = str5;
        fc6Var.f398976n = str6;
        if (z16) {
            fc6Var.f398977o = str7 == null ? "" : str7;
        }
        Object[] objArr = new Object[10];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = str3;
        objArr[3] = Double.valueOf(d16);
        objArr[4] = str4;
        objArr[5] = Integer.valueOf(i16);
        objArr[6] = str5;
        objArr[7] = str6;
        objArr[8] = Boolean.valueOf(z16);
        objArr[9] = str7 == null ? "null" : str7;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitPlaceOrder", "do scene NetSceneMobileRemitGetRecord rcvr_openid:%s rcvr_token:%s get_rcvr_ext%s amount:%s desc:%s delay_code:%s real_name_token:%s timestamp_ms:%s isFromForceCheckName:%s replaceorder_token:%s", objArr);
        this.f445922u = fc6Var.f398972g;
        this.f445923v = fc6Var.f398974i;
        this.f445924w = z16;
        this.f445925x = z17;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitPlaceOrder", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        gc6 gc6Var = (gc6) ((o) v0Var).f66621b.f66604a;
        this.f445921t = gc6Var;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitPlaceOrder", "ret_code: %s, ret_msg: %s", Integer.valueOf(gc6Var.f399799d), this.f445921t.f399800e);
        u0 u0Var = this.f445905s;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        gc6 gc6Var = (gc6) ((o) v0Var).f66621b.f66604a;
        this.f200671f = gc6Var.f399799d;
        this.f200673h = gc6Var.f399800e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2878;
    }
}
