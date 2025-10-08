package za3;

import android.content.Context;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.mv.ui.uic.c3;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import g32.i4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.i72;
import wq4.rq0;
import wq4.wg4;
import wq4.xg4;

/* loaded from: classes2.dex */
public final class k extends a {

    /* renamed from: i, reason: collision with root package name */
    public u0 f443152i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f443153m;

    /* renamed from: n, reason: collision with root package name */
    public xg4 f443154n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, com.tencent.mm.protobuf.g gVar) throws JSONException {
        super(0, 1, null);
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6860;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivegetrelatedlist";
        lVar.f66574a = new wg4();
        lVar.f66575b = new xg4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443153m = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetRelatedListReq");
        wg4 wg4Var = (wg4) fVar;
        wg4Var.f413367o = 101;
        wg4Var.f413372t = i4.f235504a.m();
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c3 c3Var = (c3) zVar.a((AppCompatActivity) context).a(c3.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bgmid", c3Var.f142260e.getString(5));
        jSONObject.put("songname", c3Var.f142260e.getString(0));
        jSONObject.put("singername", c3Var.f142260e.getString(1));
        jSONObject.put("songdesc", "");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", 1);
        jSONObject2.put("bgmquery", jSONObject);
        i72 songInfo = c3Var.f142260e;
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        byte[] bArrEncode = Base64.encode(songInfo.toByteArray(), 2);
        kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
        jSONObject2.put("songinfobufferbase64", new String(bArrEncode, wk5.c.f393260a));
        wg4Var.f413368p = jSONObject2.toString();
        m2.j("MicroMsg.Mv.NetSceneMusicMvGetMVRecommendList", "create NetSceneMusicMvGetFeedRecommendList songId:" + c3Var.f142260e.getString(5), null);
        rq0 rq0Var = new rq0();
        wg4Var.f413359d = rq0Var;
        rq0Var.set(1, 93);
        rq0 rq0Var2 = wg4Var.f413359d;
        if (rq0Var2 != null) {
            rq0Var2.set(5, Long.valueOf(kc.c()));
        }
        wg4Var.f413360e = gVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443152i = callback;
        return dispatch(dispatcher, this.f443153m, this);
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
            u0 u0Var = this.f443152i;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443153m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetRelatedListResp");
        this.f443154n = (xg4) fVar;
        u0 u0Var2 = this.f443152i;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
