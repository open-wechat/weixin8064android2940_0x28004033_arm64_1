package ys2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ql3.f;
import rq.c;
import vj.l6;
import wq4.xn;
import wq4.y63;
import wq4.z63;
import zs2.m;

/* loaded from: classes8.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public final o f439212d;

    /* renamed from: e */
    public y63 f439213e;

    /* renamed from: f */
    public z63 f439214f;

    /* renamed from: g */
    public m f439215g;

    /* renamed from: i */
    public final xs2.a f439217i;

    /* renamed from: h */
    public u0 f439216h = null;

    /* renamed from: m */
    public String f439218m = null;

    public a(xs2.a aVar, m mVar) {
        this.f439215g = null;
        if (aVar == null) {
            return;
        }
        this.f439215g = mVar;
        this.f439217i = aVar;
        l6 l6Var = (l6) aVar;
        m2.j("MicroMsg.NetSceneGetFuncMsg", "new NetSceneGetFuncMsg, cgi: %s, cmdId: %s, functionMsgId: %s", l6Var.field_cgi, Integer.valueOf(l6Var.field_cmdid), l6Var.field_functionmsgid);
        l lVar = new l();
        lVar.f66574a = new y63();
        lVar.f66575b = new z63();
        lVar.f66577d = 825;
        lVar.f66576c = l6Var.field_cgi;
        lVar.f66578e = l6Var.field_cmdid;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f439212d = oVarA;
        y63 y63Var = (y63) oVarA.f66620a.f66594a;
        this.f439213e = y63Var;
        String str = l6Var.field_functionmsgid;
        y63Var.f414950d = str;
        String str2 = l6Var.field_custombuff;
        if (str2 != null) {
            y63Var.f414951e = str2;
        }
        xn xnVar = l6Var.field_businessInfo;
        y63Var.f414953g = xnVar;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Long.valueOf(xnVar.f414488d);
        g gVar = this.f439213e.f414953g.f414489e;
        objArr[2] = Integer.valueOf(gVar != null ? gVar.f181696a.length : 0);
        m2.j("MicroMsg.NetSceneGetFuncMsg", "NetSceneGetFuncMsg request FunctionMsgID[%s] BusinessId[%d, %d]", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        xs2.a aVar = this.f439217i;
        if (aVar != null) {
            m2.j("MicroMsg.NetSceneGetFuncMsg", "doScene, functionMsgId: %s", ((l6) aVar).field_functionmsgid);
            ((l6) aVar).field_status = 1;
        }
        this.f439216h = u0Var;
        return dispatch(sVar, this.f439212d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 825;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        z63 z63Var = (z63) ((o) v0Var).f66621b.f66604a;
        this.f439214f = z63Var;
        this.f439218m = z63Var.f415761g;
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i18);
        Integer numValueOf3 = Integer.valueOf(this.f439214f.f415758d);
        Boolean boolValueOf = Boolean.valueOf(x8.K0(this.f439218m));
        Long lValueOf = Long.valueOf(this.f439214f.f415759e);
        xs2.a aVar = this.f439217i;
        m2.j("MicroMsg.NetSceneGetFuncMsg", "onGYNetEnd, errType: %s, errCode: %s, errMsg: %s, opCode: %s, responseCustomBuff==null: %s, response.version: %s, functionMsgId: %s", numValueOf, numValueOf2, str, numValueOf3, boolValueOf, lValueOf, ((l6) aVar).field_functionmsgid);
        if (!x8.K0(this.f439218m)) {
            y63 y63Var = (y63) this.f439212d.f66620a.f66594a;
            this.f439213e = y63Var;
            y63Var.f414951e = this.f439218m;
        }
        if (i17 == 0 || i18 == 0) {
            if (((l6) aVar).field_reportid != 0) {
                f.INSTANCE.idkeyStat(((l6) aVar).field_reportid, ((l6) aVar).field_successkey, 1L, false);
            } else {
                m2.s("MicroMsg.NetSceneGetFuncMsg", "fetchItem.getReportId() is 0!", null);
            }
            this.f439216h.onSceneEnd(i17, i18, str, this);
            m mVar = this.f439215g;
            if (mVar != null) {
                ((c) mVar).d(i17, i18, str, this);
            }
        } else if (i17 == 4) {
            m2.j("MicroMsg.NetSceneGetFuncMsg", "server error", null);
            this.f439216h.onSceneEnd(i17, i18, str, this);
            m mVar2 = this.f439215g;
            if (mVar2 != null) {
                ((c) mVar2).d(i17, i18, str, this);
            }
        } else {
            m2.j("MicroMsg.NetSceneGetFuncMsg", "onGYNetEnd, local error", null);
            this.f439216h.onSceneEnd(i17, i18, str, this);
            m mVar3 = this.f439215g;
            if (mVar3 != null) {
                ((c) mVar3).d(i17, i18, str, this);
            }
        }
        this.f439215g = null;
    }
}
