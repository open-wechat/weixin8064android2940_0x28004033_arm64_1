package zg3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import rg0.j1;
import xg3.k1;
import xg3.l1;
import xg3.z0;

/* loaded from: classes6.dex */
public class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f444710d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f444711e;

    /* renamed from: f, reason: collision with root package name */
    public final String f444712f;

    public e(String str, z0 z0Var) {
        l lVar = new l();
        lVar.f66577d = 11166;
        lVar.f66576c = "/cgi-bin/xmmailbroker/mb_sendmail";
        k1 k1Var = new k1();
        k1Var.f423479d = j1.b().h();
        k1Var.f423480e = z0Var;
        lVar.f66574a = k1Var;
        lVar.f66575b = new l1();
        this.f444710d = lVar.a();
        this.f444712f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f444711e = u0Var;
        return dispatch(sVar, this.f444710d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11166;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f444711e.onSceneEnd(i17, i18, str, this);
    }
}
