package za3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.sg4;
import wq4.tg4;
import wq4.ug4;

/* loaded from: classes8.dex */
public final class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f443135d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f443136e;

    public f(LinkedList reqInfos) {
        kotlin.jvm.internal.o.g(reqInfos, "reqInfos");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6473;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivegetlink";
        lVar.f66574a = new sg4();
        lVar.f66575b = new ug4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443136e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetLinkReq");
        ((sg4) fVar).f409855d = reqInfos;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        Iterator it = reqInfos.iterator();
        while (it.hasNext()) {
            tg4 tg4Var = (tg4) it.next();
            stringBuffer.append("(");
            stringBuffer.append(tg4Var.f410741d);
            stringBuffer.append(",");
            stringBuffer.append(tg4Var.f410742e);
            stringBuffer.append("),");
        }
        m2.j("MicroMsg.Music.NetSceneMusicLiveGetLink", "request music url:%s", stringBuffer.substring(0, stringBuffer.length() - 1) + ']');
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443135d = callback;
        return dispatch(dispatcher, this.f443136e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6473;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Music.NetSceneMusicLiveGetLink", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443135d;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443136e.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetLinkResp");
        u0 u0Var2 = this.f443135d;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
