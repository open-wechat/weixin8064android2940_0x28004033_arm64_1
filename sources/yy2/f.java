package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import wq4.ai3;
import wq4.zh3;

/* loaded from: classes2.dex */
public class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440542d;

    /* renamed from: e, reason: collision with root package name */
    public ai3 f440543e = null;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f440544f;

    /* renamed from: g, reason: collision with root package name */
    public u0 f440545g;

    public f(String str, String str2) {
        this.f440542d = null;
        this.f440544f = true;
        if (x8.K0(str2)) {
            this.f440544f = true;
            str2 = "";
        } else {
            this.f440544f = false;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new zh3();
        lVar.f66575b = new ai3();
        lVar.f66577d = v2helper.EMethodGetNetworkQuality;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getwcoproductlist";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440542d = oVarA;
        zh3 zh3Var = (zh3) oVarA.f66620a.f66594a;
        zh3Var.f416018d = str;
        zh3Var.f416019e = str2;
        m2.j("MicroMsg.NetSceneIPCallGetProductList", "NetSceneIPCallGetProductList", null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440545g = u0Var;
        return dispatch(sVar, this.f440542d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v2helper.EMethodGetNetworkQuality;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallGetProductList", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f440543e = (ai3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f440545g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
