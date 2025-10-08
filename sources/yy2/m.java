package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.pn5;
import wq4.qn5;

/* loaded from: classes4.dex */
public class m extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440565d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f440566e;

    public m(int i16, int i17, LinkedList linkedList) {
        this.f440565d = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pn5();
        lVar.f66575b = new qn5();
        lVar.f66577d = 871;
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendwcofeedback";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440565d = oVarA;
        pn5 pn5Var = (pn5) oVarA.f66620a.f66594a;
        pn5Var.f407533d = i17;
        pn5Var.f407535f = linkedList;
        pn5Var.f407534e = linkedList.size();
        pn5Var.f407536g = i16;
        m2.j("MicroMsg.NetSceneIPCallSendFeedback", "NetSceneIPCallSendFeedback roomid=%d, level=%d, feedbackCount=%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(linkedList.size()));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440566e = u0Var;
        return dispatch(sVar, this.f440565d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 871;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallSendFeedback", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        u0 u0Var = this.f440566e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
