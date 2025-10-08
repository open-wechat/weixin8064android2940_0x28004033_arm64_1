package zy1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import kotlin.jvm.internal.o;
import wq4.mg3;
import wq4.ng3;

/* loaded from: classes4.dex */
public final class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f448192d;

    /* renamed from: e, reason: collision with root package name */
    public final String f448193e;

    /* renamed from: f, reason: collision with root package name */
    public final String f448194f;

    /* renamed from: g, reason: collision with root package name */
    public final u0 f448195g;

    /* renamed from: h, reason: collision with root package name */
    public u0 f448196h;

    /* renamed from: i, reason: collision with root package name */
    public ng3 f448197i;

    public a(String appid, String packageName, String signature, u0 u0Var) {
        o.g(appid, "appid");
        o.g(packageName, "packageName");
        o.g(signature, "signature");
        this.f448192d = appid;
        this.f448193e = packageName;
        this.f448194f = signature;
        this.f448195g = u0Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f448196h = u0Var;
        l lVar = new l();
        mg3 mg3Var = new mg3();
        mg3Var.f404886d = this.f448192d;
        mg3Var.f404887e = this.f448193e;
        mg3Var.f404888f = this.f448194f;
        lVar.f66574a = mg3Var;
        ng3 ng3Var = new ng3();
        this.f448197i = ng3Var;
        lVar.f66575b = ng3Var;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/getuserauth";
        lVar.f66577d = 2711;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        return dispatch(sVar, lVar.a(), this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2711;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f448195g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        u0 u0Var2 = this.f448196h;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
