package z01;

import android.content.Context;
import android.os.SystemClock;
import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.mmdata.rpt.CalendarStatisticsStruct;
import com.tencent.mm.pointers.PFloat;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import dl.f20;
import dz0.w6;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import rg0.j1;
import x01.b0;
import x01.i;
import x01.m;

@cv4.b
/* loaded from: classes9.dex */
public class a extends w implements w01.e {
    public a() {
        new HashMap();
    }

    public String aa() throws JSONException {
        String string;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        x01.b bVarA = x01.b.a();
        bVarA.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        JSONObject jSONObject = new JSONObject();
        try {
            ((w6) ((f5) n0.c(f5.class))).getClass();
            long j16 = 0;
            jSONObject.put("8", j1.u().d().t(y2.USERINFO_FINDER_ENTER_FINDER_TL_LONG_SYNC, 0L));
            ((w6) ((f5) n0.c(f5.class))).getClass();
            jSONObject.put("9", j1.u().d().t(y2.USERINFO_FINDER_EXIT_FINDER_TL_LONG_SYNC, 0L));
            int i16 = 1;
            jSONObject.put(PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, bVarA.c() ? 1 : 0);
            ((w6) ((f5) n0.c(f5.class))).getClass();
            jSONObject.put("20", j1.u().d().t(y2.USERINFO_FINDER_ENTER_FINDER_LIVE_SQUARE_LONG_SYNC, 0L));
            ((w6) ((f5) n0.c(f5.class))).getClass();
            jSONObject.put("21", j1.u().d().t(y2.USERINFO_FINDER_EXIT_FINDER_LIVE_SQUARE_LONG_SYNC, 0L));
            jSONObject.put("22", bVarA.d() ? 1 : 0);
            int[] iArrAa = x01.f.fa().aa();
            StringBuilder sb6 = new StringBuilder();
            int i17 = 0;
            while (true) {
                sb6.append(iArrAa[i17]);
                if (i17 == 13) {
                    break;
                }
                sb6.append("#");
                i17++;
            }
            jSONObject.put("27", sb6.toString());
            jSONObject.put("28", w4.f(a3.f181960a));
            jSONObject.put("29", m.aa().f419139e ? 1 : 0);
            a11.b bVarAa = a11.b.aa();
            bVarAa.requireAccountInitialized();
            CalendarStatisticsStruct calendarStatisticsStructB = bVarAa.f426d.b("calendar_statistics_discover");
            jSONObject.put("37", calendarStatisticsStructB.f52779e);
            jSONObject.put("38", calendarStatisticsStructB.f52781g);
            if (x01.a.c() < 3) {
                i16 = 0;
            }
            jSONObject.put("58", i16);
            PFloat pFloat = new PFloat();
            x01.a.a(pFloat);
            jSONObject.put("59", (int) (pFloat.value * 100.0f));
            b0 b0Var = ((i) n0.c(i.class)).f419132e;
            jSONObject.put("62", b0Var != null ? x8.O(b0Var.f419116a, -1) : -1);
            a11.b bVarAa2 = a11.b.aa();
            bVarAa2.requireAccountInitialized();
            r4 r4VarA = bVarAa2.f426d.a();
            jSONObject.put("65", r4VarA == null ? 0L : r4VarA.getLong("calendar_first_enter_app_time", 0L));
            a11.b bVarAa3 = a11.b.aa();
            bVarAa3.requireAccountInitialized();
            r4 r4VarA2 = bVarAa3.f426d.a();
            jSONObject.put("70", r4VarA2 == null ? 0L : r4VarA2.getLong("last_enter_finder_time", 0L));
            a11.b bVarAa4 = a11.b.aa();
            bVarAa4.requireAccountInitialized();
            r4 r4VarA3 = bVarAa4.f426d.a();
            if (r4VarA3 != null) {
                j16 = r4VarA3.getLong("last_exit_finder_time", 0L);
            }
            jSONObject.put("71", j16);
            jSONObject.put("9999", SystemClock.elapsedRealtime() - jElapsedRealtime2);
            string = jSONObject.toString();
        } catch (Exception unused) {
            string = "";
        }
        m2.j("MicroMsg.AiService", "checkToReturnAiFinderInfo cost[%d] json[%d]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(string.length()));
        return string;
    }

    public boolean da() {
        f20 f20Var = (f20) x01.f.fa().f419126f.get(2);
        return f20Var == null || f20Var.f212779b || f20Var.f212780c > 0;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        m2.j("MicroMsg.AiService", "AiService onAccountInitialized [%d]", Integer.valueOf(hashCode()));
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.AiService", "AiService onAccountRelease [%d]", Integer.valueOf(hashCode()));
    }
}
