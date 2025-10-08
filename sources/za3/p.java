package za3;

import android.os.SystemClock;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g32.i4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.i72;
import wq4.rq0;
import wq4.vh4;
import wq4.wg4;
import wq4.xg4;
import xa3.a0;
import xa3.b0;
import xa3.y;

/* loaded from: classes2.dex */
public final class p extends a {

    /* renamed from: i */
    public final String f443171i;

    /* renamed from: m */
    public u0 f443172m;

    /* renamed from: n */
    public final com.tencent.mm.modelbase.o f443173n;

    /* renamed from: o */
    public xg4 f443174o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(vh4 vh4Var, i72 songInfo, String songInfoBase64, int i16, boolean z16) throws JSONException {
        super(i16);
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        kotlin.jvm.internal.o.g(songInfoBase64, "songInfoBase64");
        this.f443171i = songInfoBase64;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6860;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivegetrelatedlist";
        lVar.f66574a = new wg4();
        lVar.f66575b = new xg4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443173n = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetRelatedListReq");
        wg4 wg4Var = (wg4) fVar;
        if (z16) {
            wg4Var.f413367o = 102;
        } else {
            wg4Var.f413367o = 103;
        }
        rq0 rq0Var = new rq0();
        if (vh4Var != null) {
            rq0Var.set(1, Integer.valueOf(vh4Var.f412526f));
        }
        rq0Var.set(5, Long.valueOf(kc.c()));
        wg4Var.f413359d = rq0Var;
        wg4Var.f413372t = i4.f235504a.m();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("songid", songInfo.getString(5));
        jSONObject.put("mvquery", jSONObject2);
        jSONObject.put("songinfobufferbase64", songInfoBase64);
        m2.j("MicroMsg.Mv.NetSceneMusicMvGetMVRecommendList", "songId:%s", songInfo.getString(5));
        wg4Var.f413368p = jSONObject.toString();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443172m = callback;
        return dispatch(dispatcher, this.f443173n, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6860;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("MicroMsg.Mv.NetSceneMusicMvGetMVRecommendList", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443172m;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443173n.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetRelatedListResp");
        this.f443174o = (xg4) fVar;
        xg4 xg4Var = new xg4();
        xg4 xg4Var2 = this.f443174o;
        xg4Var.parseFrom(xg4Var2 != null ? xg4Var2.toByteArray() : null);
        y yVar = y.f422004a;
        String songInfoBase64 = this.f443171i;
        kotlin.jvm.internal.o.g(songInfoBase64, "songInfoBase64");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.Mv.MusicMvCgiRetCache", "putMvRecommendList, songInfoBase64:" + songInfoBase64.hashCode() + ", response:" + xg4Var.hashCode() + ", timestamp:" + jElapsedRealtime, null);
        y.f422006c.put(new b0(songInfoBase64), new a0(xg4Var, jElapsedRealtime));
        yVar.a(jElapsedRealtime);
        u0 u0Var2 = this.f443172m;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
