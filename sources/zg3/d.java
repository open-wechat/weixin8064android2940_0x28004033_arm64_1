package zg3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import rg0.j1;
import xg3.i1;

/* loaded from: classes4.dex */
public class d extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f444707d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f444708e;

    /* renamed from: f, reason: collision with root package name */
    public final String f444709f;

    public d(String str) {
        this.f444709f = str;
        l lVar = new l();
        lVar.f66577d = 11016;
        lVar.f66576c = "/cgi-bin/xmmailbroker/mb_searchmailaddr";
        i1 i1Var = new i1();
        i1Var.f423456d = j1.b().h();
        i1Var.f423457e = str;
        lVar.f66574a = i1Var;
        lVar.f66575b = new xg3.j1();
        this.f444707d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f444708e = u0Var;
        return dispatch(sVar, this.f444707d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11016;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f444708e.onSceneEnd(i17, i18, str, this);
    }
}
