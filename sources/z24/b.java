package z24;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.go6;
import wq4.n55;
import wq4.ph3;
import wq4.qh3;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d */
    public String f441279d;

    /* renamed from: e */
    public o f441280e;

    /* renamed from: f */
    public u0 f441281f;

    /* renamed from: g */
    public int f441282g = -1;

    /* renamed from: h */
    public go6 f441283h;

    public b(String str) {
        nh5.a.g(null, !x8.K0(str));
        this.f441279d = str;
        l lVar = new l();
        lVar.f66574a = new ph3();
        lVar.f66575b = new qh3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getvoicetransres";
        lVar.f66577d = 548;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f441280e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f441281f = u0Var;
        o oVar = this.f441280e;
        ((ph3) oVar.f66620a.f66594a).f407377d = this.f441279d;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 548;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            qh3 qh3Var = (qh3) this.f441280e.f66621b.f66604a;
            n55 n55Var = qh3Var.f408274e;
            if (n55Var != null) {
                this.f441282g = n55Var.f405406d;
            }
            this.f441283h = qh3Var.f408273d;
        } else {
            m2.j("MicroMsg.NetSceneGetVoiceTransRes", "error get: errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        }
        this.f441281f.onSceneEnd(i17, i18, str, this);
    }
}
