package zg3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import rg0.j1;
import xg3.o1;

/* loaded from: classes4.dex */
public class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f444713d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f444714e;

    /* renamed from: f, reason: collision with root package name */
    public final long f444715f;

    public f(long j16) {
        this.f444715f = j16;
        l lVar = new l();
        lVar.f66577d = 14418;
        lVar.f66576c = "/cgi-bin/xmmailbroker/mb_syncconact";
        xg3.n1 n1Var = new xg3.n1();
        n1Var.f423494e = j16;
        n1Var.f423493d = j1.b().h();
        lVar.f66574a = n1Var;
        lVar.f66575b = new o1();
        this.f444713d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f444714e = u0Var;
        return dispatch(sVar, this.f444713d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 14418;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f444714e.onSceneEnd(i17, i18, str, this);
    }
}
