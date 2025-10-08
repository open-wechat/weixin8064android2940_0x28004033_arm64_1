package za3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class d extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f443129d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f443130e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f443131f;

    public d(xq4.g musicInfo, int i16, int i17, String cacheKey) {
        kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
        kotlin.jvm.internal.o.g(cacheKey, "cacheKey");
        this.f443129d = cacheKey;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8167;
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listenitem";
        lVar.f66574a = new xq4.e();
        lVar.f66575b = new xq4.f();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443131f = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.mv.MMListenItemRequest");
        xq4.e eVar = (xq4.e) fVar;
        eVar.f427090f = musicInfo;
        eVar.f427089e = i16;
        eVar.f427091g = i17;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[req_type:");
        stringBuffer.append(i16);
        stringBuffer.append(",scene:");
        stringBuffer.append(i17);
        stringBuffer.append("musicInfo:" + musicInfo);
        m2.j("MicroMsg.Mv.NetSceneMMListenItem", "request music info:%s", stringBuffer.substring(0, stringBuffer.length() + (-1)) + ']');
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f443130e = u0Var;
        return dispatch(sVar, this.f443131f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 8167;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Mv.NetSceneMMListenItem", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443130e;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443131f.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.mv.MMListenItemResponse");
        u0 u0Var2 = this.f443130e;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
