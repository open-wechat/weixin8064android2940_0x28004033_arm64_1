package z42;

import android.app.Activity;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.storage.e0;
import com.tencent.mm.plugin.lite.r;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.fz;
import gf5.qz;
import gf5.sy;
import gf5.vc0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import pa0.f2;
import vj.ca;
import vj.d8;
import vj.j8;

/* loaded from: classes2.dex */
public final class g implements r {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f441919a;

    public g(Activity activity) {
        o.g(activity, "activity");
        this.f441919a = activity;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public boolean onDispatch(long j16, String str, Object obj, int i16) {
        if (o.b(str, "finderAuthorRecommendMusicLikeAction")) {
            if (obj instanceof JSONObject) {
                try {
                    m2.j("FinderMusicOrAudioLiteAppStoreCallback", "[finderAuthorRecommendMusicLikeAction] data:" + obj, null);
                    qz qzVar = new qz();
                    boolean[] zArr = qzVar.f243837v;
                    qzVar.f243822d = ((JSONObject) obj).optString("listen_id");
                    zArr[2] = true;
                    vc0 vc0Var = vc0.TingScene_UnDefined;
                    qzVar.f243832q = 1604;
                    zArr[12] = true;
                    qzVar.f243824f = ((JSONObject) obj).optInt("like_state") == 0;
                    zArr[3] = true;
                    qzVar.f243826h = 2;
                    zArr[6] = true;
                    qzVar.f243831p = 3;
                    zArr[11] = true;
                    qzVar.f243825g = false;
                    zArr[5] = true;
                    ((f2) ((j8) n0.c(j8.class))).ma(new ca(this.f441919a, qzVar, true, null, f.f441918d, 8, null), null);
                } catch (JSONException e16) {
                    m2.e("FinderMusicOrAudioLiteAppStoreCallback", String.valueOf(e16.getMessage()), null);
                }
            }
        } else if (o.b(str, "finderAudioListenLaterAction") && (obj instanceof JSONObject)) {
            try {
                m2.j("FinderMusicOrAudioLiteAppStoreCallback", "[finderAudioListenLaterAction] data:" + obj, null);
                fz fzVar = new fz();
                fzVar.x(((JSONObject) obj).optString("listen_id"));
                fzVar.A(((JSONObject) obj).optInt("type"));
                fzVar.z(((JSONObject) obj).optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
                fzVar.r(((JSONObject) obj).optString("author"));
                fzVar.s(((JSONObject) obj).optString("cover"));
                fzVar.t(((JSONObject) obj).optInt("duration"));
                sy syVar = new sy();
                boolean[] zArr2 = syVar.E;
                syVar.i(fzVar.getTitle());
                syVar.f(((JSONObject) obj).optString("nonce_id"));
                syVar.g(((JSONObject) obj).optString("tid"));
                syVar.d(fzVar.c());
                syVar.f244421i = fzVar.f240160v;
                zArr2[6] = true;
                syVar.e(fzVar.f());
                syVar.f244424o = true;
                zArr2[9] = true;
                fzVar.u(syVar);
                vc0 vc0Var2 = vc0.TingScene_FinderFeed;
                m mVarC = n0.c(d8.class);
                o.f(mVarC, "getService(...)");
                d8.F7((d8) mVarC, this.f441919a, vc0Var2, fzVar, null, 0, 0, null, null, null, e0.CTRL_INDEX, null);
            } catch (JSONException e17) {
                m2.e("FinderMusicOrAudioLiteAppStoreCallback", String.valueOf(e17.getMessage()), null);
            }
        }
        return true;
    }
}
