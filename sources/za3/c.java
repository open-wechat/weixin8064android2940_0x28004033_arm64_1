package za3;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f443125d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f443126e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f443127f;

    /* renamed from: g, reason: collision with root package name */
    public final xq4.c f443128g;

    public c(LinkedList listenIds, int i16, String str, String cacheKey) {
        kotlin.jvm.internal.o.g(listenIds, "listenIds");
        kotlin.jvm.internal.o.g(cacheKey, "cacheKey");
        this.f443125d = cacheKey;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5950;
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listengetlyric";
        lVar.f66574a = new xq4.c();
        lVar.f66575b = new xq4.d();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443127f = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.mv.MMListenGetLyricRequest");
        this.f443128g = (xq4.c) fVar;
        LinkedList linkedList = new LinkedList();
        Iterator it = listenIds.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            xq4.b bVar = new xq4.b();
            bVar.f427083h = true;
            bVar.f427079d = str2;
            bVar.f427084i = TextUtils.isEmpty(str);
            linkedList.add(bVar);
        }
        xq4.c cVar = this.f443128g;
        cVar.f427085d = linkedList;
        cVar.f427086e = i16;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        stringBuffer.append("listen_ids:" + listenIds);
        m2.j("MicroMsg.Mv.NetSceneMMListenGetLyric", "request music info:%s, mid:" + str, stringBuffer.substring(0, stringBuffer.length() - 1) + ']');
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f443126e = u0Var;
        return dispatch(sVar, this.f443127f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5950;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Mv.NetSceneMMListenGetLyric", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443126e;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443127f.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.mv.MMListenGetLyricResponse");
        u0 u0Var2 = this.f443126e;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
