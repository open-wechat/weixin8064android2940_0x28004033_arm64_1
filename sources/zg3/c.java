package zg3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import rg0.j1;
import xg3.f1;
import xg3.g1;

/* loaded from: classes4.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f444704d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f444705e;

    /* renamed from: f, reason: collision with root package name */
    public final String f444706f;

    public c(String str) {
        l lVar = new l();
        lVar.f66577d = 11312;
        lVar.f66576c = "/cgi-bin/xmmailbroker/mb_readmail";
        f1 f1Var = new f1();
        f1Var.f423438e = str;
        f1Var.f423437d = j1.b().h();
        lVar.f66574a = f1Var;
        lVar.f66575b = new g1();
        this.f444704d = lVar.a();
        this.f444706f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f444705e = u0Var;
        return dispatch(sVar, this.f444704d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11312;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f444705e.onSceneEnd(i17, i18, str, this);
    }
}
