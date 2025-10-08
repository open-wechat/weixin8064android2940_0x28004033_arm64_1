package zk3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.rb6;
import wq4.sb6;

/* loaded from: classes8.dex */
public class b extends a {

    /* renamed from: t, reason: collision with root package name */
    public sb6 f445906t;

    /* renamed from: u, reason: collision with root package name */
    public final int f445907u;

    public b(int i16, String str, String str2, String str3, String str4, String str5) {
        l lVar = new l();
        lVar.f66574a = new rb6();
        lVar.f66575b = new sb6();
        lVar.f66577d = 2694;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphonecheckname";
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f445904r = oVarA;
        rb6 rb6Var = (rb6) oVarA.f66620a.f66594a;
        rb6Var.f408942d = i16;
        rb6Var.f408943e = str;
        rb6Var.f408944f = str2;
        rb6Var.f408945g = str3;
        rb6Var.f408946h = str4;
        rb6Var.f408947i = str5;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecord", "do scene NetSceneMobileRemitCheckName reason:%s rcvrOpenid:%s rcvrToken:%s inputName:%s getRcvrExt:%s", Integer.valueOf(i16), str, str2, str3, str4);
        this.f445907u = i16;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecord", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        sb6 sb6Var = (sb6) ((o) v0Var).f66621b.f66604a;
        this.f445906t = sb6Var;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecord", "ret_code: %s, ret_msg: %s", Integer.valueOf(sb6Var.f409775d), this.f445906t.f409776e);
        u0 u0Var = this.f445905s;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        sb6 sb6Var = (sb6) ((o) v0Var).f66621b.f66604a;
        this.f200671f = sb6Var.f409775d;
        this.f200673h = sb6Var.f409776e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2694;
    }
}
