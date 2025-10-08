package zg3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import rg0.j1;
import xg3.p1;
import xg3.q1;

/* loaded from: classes.dex */
public class g extends n1 implements l0 {

    /* renamed from: d */
    public final o f444716d;

    /* renamed from: e */
    public u0 f444717e;

    /* renamed from: f */
    public final String f444718f;

    public g(String str, int i16) {
        l lVar = new l();
        lVar.f66577d = 11480;
        lVar.f66576c = "/cgi-bin/xmmailbroker/mb_updatemailstatus";
        p1 p1Var = new p1();
        p1Var.f423504e.add(str);
        p1Var.f423503d = j1.b().h();
        p1Var.f423505f = i16;
        lVar.f66574a = p1Var;
        lVar.f66575b = new q1();
        this.f444716d = lVar.a();
        this.f444718f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f444717e = u0Var;
        return dispatch(sVar, this.f444716d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11480;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f444717e.onSceneEnd(i17, i18, str, this);
    }
}
