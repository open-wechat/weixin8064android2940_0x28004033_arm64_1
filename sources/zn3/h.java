package zn3;

import android.content.Context;
import bv4.w;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import rw.r;
import wk5.n0;

@cv4.b
/* loaded from: classes.dex */
public final class h extends w {

    /* renamed from: f */
    public int f446384f;

    /* renamed from: d */
    public final l f446382d = new l(0);

    /* renamed from: e */
    public final ConcurrentHashMap f446383e = new ConcurrentHashMap();

    /* renamed from: g */
    public int f446385g = -1;

    /* JADX WARN: Removed duplicated region for block: B:145:0x01e2 A[Catch: all -> 0x0264, TRY_ENTER, TryCatch #1 {, blocks: (B:95:0x000f, B:97:0x0037, B:99:0x007f, B:100:0x0083, B:102:0x0089, B:145:0x01e2, B:155:0x0224, B:156:0x0227, B:147:0x01ec, B:154:0x021c, B:160:0x0230, B:163:0x0258, B:164:0x025b, B:162:0x023e, B:165:0x025c), top: B:171:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ec A[Catch: all -> 0x0264, TRY_LEAVE, TryCatch #1 {, blocks: (B:95:0x000f, B:97:0x0037, B:99:0x007f, B:100:0x0083, B:102:0x0089, B:145:0x01e2, B:155:0x0224, B:156:0x0227, B:147:0x01ec, B:154:0x021c, B:160:0x0230, B:163:0x0258, B:164:0x025b, B:162:0x023e, B:165:0x025c), top: B:171:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0230 A[Catch: all -> 0x0264, TryCatch #1 {, blocks: (B:95:0x000f, B:97:0x0037, B:99:0x007f, B:100:0x0083, B:102:0x0089, B:145:0x01e2, B:155:0x0224, B:156:0x0227, B:147:0x01ec, B:154:0x021c, B:160:0x0230, B:163:0x0258, B:164:0x025b, B:162:0x023e, B:165:0x025c), top: B:171:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x023e A[Catch: all -> 0x0264, TryCatch #1 {, blocks: (B:95:0x000f, B:97:0x0037, B:99:0x007f, B:100:0x0083, B:102:0x0089, B:145:0x01e2, B:155:0x0224, B:156:0x0227, B:147:0x01ec, B:154:0x021c, B:160:0x0230, B:163:0x0258, B:164:0x025b, B:162:0x023e, B:165:0x025c), top: B:171:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void aa(zn3.h r16, java.lang.String r17, int r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zn3.h.aa(zn3.h, java.lang.String, int, int, int):void");
    }

    public final String Ba() {
        return Ca() + "ready";
    }

    public final String Ca() {
        requireAccountInitialized();
        return vj0.b.h() + "scan_res/";
    }

    public final String Fa() {
        requireAccountInitialized();
        return Ia() + "/csc_config.json";
    }

    public final String Ia() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Ca() + "temp");
        sb6.append("/cscmodel");
        return sb6.toString();
    }

    public final boolean Ka(String str, String str2) {
        String str3 = Ia() + '/' + str;
        String str4 = sa() + '/' + str;
        m2.j("MicroMsg.ScanProductModelResLogic", "moveFileToPendingFilePath file tmp:" + str3 + "  pending:" + str4, null);
        if (!w6.k(str3)) {
            m2.e("MicroMsg.ScanProductModelResLogic", "moveFileToPendingFilePath file is not exist. tmpFilePath:" + str3, null);
            return false;
        }
        w6.x(str3, str4);
        boolean zB = o.b(yj.k.b(str4), str2);
        m2.j("MicroMsg.ScanProductModelResLogic", "moveFileToPendingFilePath move, result:" + zB + "  file: " + str4, null);
        return zB;
    }

    public final void Ma(String text) {
        o.g(text, "text");
    }

    public final boolean da() throws JSONException {
        String str;
        l lVar = this.f446382d;
        ConcurrentHashMap concurrentHashMap = this.f446383e;
        try {
            requireAccountInitialized();
            if (this.f446385g != -1) {
                requireAccountInitialized();
                return this.f446385g == 1;
            }
            String str2 = Ba() + "/csc_config.json";
            if (!w6.k(str2)) {
                this.f446385g = 0;
                requireAccountInitialized();
                concurrentHashMap.clear();
                this.f446384f = 0;
                lVar.a(3);
                return false;
            }
            JSONObject jSONObject = new JSONObject(w6.N(str2));
            this.f446384f = jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("file");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                this.f446385g = 0;
                requireAccountInitialized();
                concurrentHashMap.clear();
                this.f446384f = 0;
                lVar.a(3);
                StringBuilder sb6 = new StringBuilder("checkIfDownloadModelResReady fileJsonArray is empty. version:");
                requireAccountInitialized();
                sb6.append(this.f446384f);
                m2.e("MicroMsg.ScanProductModelResLogic", sb6.toString(), null);
                return false;
            }
            int i16 = 0;
            while (true) {
                if (!(i16 < jSONArrayOptJSONArray.length())) {
                    this.f446385g = 1;
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("checkIfDownloadModelResReady true. version:");
                    requireAccountInitialized();
                    sb7.append(this.f446384f);
                    m2.j("MicroMsg.ScanProductModelResLogic", sb7.toString(), null);
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append("\u4e0b\u53d1\u6a21\u578b\u5df2ready\uff1a");
                    requireAccountInitialized();
                    sb8.append(this.f446384f);
                    Ma(sb8.toString());
                    lVar.a(2);
                    return true;
                }
                Object obj = jSONArrayOptJSONArray.get(i16);
                i16++;
                o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject2 = (JSONObject) obj;
                String strOptString = jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                String strOptString2 = jSONObject2.optString("param");
                str = Ba() + '/' + strOptString;
                if ((strOptString2 == null || n0.K(strOptString2)) || !w6.k(str)) {
                    break;
                }
                requireAccountInitialized();
                o.d(strOptString2);
                concurrentHashMap.put(strOptString2, str);
            }
            StringBuilder sb9 = new StringBuilder();
            sb9.append("checkIfDownloadModelResReady file not exist. version:");
            requireAccountInitialized();
            sb9.append(this.f446384f);
            sb9.append(", filePath:");
            sb9.append(str);
            m2.e("MicroMsg.ScanProductModelResLogic", sb9.toString(), null);
            requireAccountInitialized();
            concurrentHashMap.clear();
            this.f446384f = 0;
            this.f446385g = 0;
            lVar.a(3);
            return false;
        } catch (Exception e16) {
            this.f446385g = 0;
            requireAccountInitialized();
            concurrentHashMap.clear();
            this.f446384f = 0;
            lVar.a(3);
            m2.n("MicroMsg.ScanProductModelResLogic", e16, "checkIfDownloadModelResReady.", new Object[0]);
            return false;
        }
    }

    public final boolean fa() {
        try {
            int iGa = ga(ma());
            int iGa2 = ga(Ba() + "/csc_config.json");
            if (iGa <= iGa2) {
                m2.s("MicroMsg.ScanProductModelResLogic", "copyPendingDirToReadyDirIfNeed not copy, pendingVersion:" + iGa + ", readyVersion:" + iGa2, null);
                Ma("\u4e0b\u53d1\u6a21\u578b\u5df2ready\uff0c\u65e0\u9700\u62f7\u8d1d\uff1a" + iGa2 + ", " + iGa);
                return true;
            }
            String strBa = Ba();
            String strSa = sa();
            w6.f(strBa);
            w6.v(strBa);
            boolean zB = w6.b(strSa, strBa);
            l lVar = this.f446382d;
            if (zB) {
                lVar.a(9);
            } else {
                lVar.a(10);
            }
            m2.j("MicroMsg.ScanProductModelResLogic", "copyPendingDirToReadyDirIfNeed copy, pendingVersion:" + iGa + ", readyVersion:" + iGa2 + ", result:" + zB, null);
            Ma("\u62f7\u8d1d\u6a21\u578b\u5230ready\u76ee\u5f55\uff1a" + iGa2 + ", " + iGa + ", " + zB);
            return zB;
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanProductModelResLogic", e16, "copyPendingDirToReadyDirIfNeed", new Object[0]);
            return false;
        }
    }

    public final int ga(String str) {
        try {
            if (!w6.k(str)) {
                m2.s("MicroMsg.ScanProductModelResLogic", "getConfigJsonVersion file is not exist. filePath:" + str, null);
                return 0;
            }
            int iOptInt = new JSONObject(w6.N(str)).optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
            m2.j("MicroMsg.ScanProductModelResLogic", "getConfigJsonVersion version:" + iOptInt + " , filePath:" + str, null);
            return iOptInt;
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanProductModelResLogic", e16, "getConfigJsonVersion", new Object[0]);
            return 0;
        }
    }

    public final String ma() {
        return sa() + "/csc_config.json";
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws Throwable {
        boolean z16;
        String str;
        o.g(context, "context");
        m2.j("MicroMsg.ScanProductModelResLogic", "onAccountInitialized", null);
        try {
            this.f446384f = 0;
            this.f446385g = -1;
            requireAccountInitialized();
            this.f446383e.clear();
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanProductModelResLogic", e16, "resetData", new Object[0]);
        }
        String strMa = ma();
        m2.j("MicroMsg.ScanProductModelResLogic", "checkFile pendingConfigFilePath : " + strMa, null);
        if (w6.k(strMa)) {
            try {
                String strN = w6.N(strMa);
                JSONObject jSONObject = new JSONObject(strN);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("file");
                int iOptInt = jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
                StringBuilder sb6 = new StringBuilder("unzipRes  jsonFile:");
                sb6.append(jSONArrayOptJSONArray != null ? Integer.valueOf(jSONArrayOptJSONArray.length()) : null);
                sb6.append("  version:");
                sb6.append(iOptInt);
                sb6.append("  meta json: ");
                sb6.append(strN);
                m2.j("MicroMsg.ScanProductModelResLogic", sb6.toString(), null);
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    m2.e("MicroMsg.ScanProductModelResLogic", "checkFile jsonFile is empty", null);
                } else {
                    int i16 = 0;
                    do {
                        if (!(i16 < jSONArrayOptJSONArray.length())) {
                            fa();
                            m2.j("MicroMsg.ScanProductModelResLogic", "checkFile true", null);
                            z16 = true;
                            break;
                        }
                        Object obj = jSONArrayOptJSONArray.get(i16);
                        i16++;
                        o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        str = sa() + '/' + ((JSONObject) obj).optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    } while (w6.k(str));
                    m2.e("MicroMsg.ScanProductModelResLogic", "checkFile file not exist. filePath:" + str, null);
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.ScanProductModelResLogic", e17, "checkFile", new Object[0]);
            }
        } else {
            m2.s("MicroMsg.ScanProductModelResLogic", "checkFile config not exist.", null);
        }
        z16 = false;
        l lVar = this.f446382d;
        if (z16) {
            lVar.a(0);
            return;
        }
        String strFa = ((qw.a) ((r) bv4.n0.c(r.class))).fa(97, 1);
        if (w6.k(strFa)) {
            m2.j("MicroMsg.ScanProductModelResLogic", "cache file exist " + strFa, null);
            j1.e().j(new f(this, strFa));
        }
        lVar.a(1);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        o.g(context, "context");
        m2.e("MicroMsg.ScanProductModelResLogic", "onAccountReleased", null);
        try {
            this.f446384f = 0;
            this.f446385g = -1;
            requireAccountInitialized();
            this.f446383e.clear();
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanProductModelResLogic", e16, "resetData", new Object[0]);
        }
    }

    public final String sa() {
        return Ca() + "pending";
    }

    public final String ya() throws Throwable {
        try {
            if (!da()) {
                m2.e("MicroMsg.ScanProductModelResLogic", "getReadyModelConfigString res is not ready", null);
                return "";
            }
            requireAccountInitialized();
            String str = (String) this.f446383e.get("csc_model_config");
            if (str == null || n0.K(str)) {
                m2.e("MicroMsg.ScanProductModelResLogic", "getReadyModelConfigString fileName is empty", null);
                return "";
            }
            if (!w6.k(str)) {
                m2.e("MicroMsg.ScanProductModelResLogic", "getReadyModelConfigString file is not exist. filePath:" + str, null);
                return "";
            }
            String strN = w6.N(str);
            m2.j("MicroMsg.ScanProductModelResLogic", "getReadyModelConfigString  config:" + strN, null);
            o.d(strN);
            return strN;
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanProductModelResLogic", e16, "getReadyModelConfigString", new Object[0]);
            return "";
        }
    }
}
