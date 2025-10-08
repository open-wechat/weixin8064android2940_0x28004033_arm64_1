package zg3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import rg0.j1;
import xg3.c1;
import xg3.d1;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f444702d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f444703e;

    public b() {
        l lVar = new l();
        lVar.f66577d = 12213;
        lVar.f66576c = "/cgi-bin/xmmailbroker/mb_getunreadcount";
        c1 c1Var = new c1();
        c1Var.f423417d = j1.b().h();
        lVar.f66574a = c1Var;
        lVar.f66575b = new d1();
        this.f444702d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f444703e = u0Var;
        return dispatch(sVar, this.f444702d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 12213;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f444703e.onSceneEnd(i17, i18, str, this);
    }
}
