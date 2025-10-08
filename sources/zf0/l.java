package zf0;

import android.database.Cursor;
import android.text.TextUtils;
import bv4.w;
import com.tencent.mm.kara.feature.feature.business.LiveHomeReddotClickFeatureGroup;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import gl.h7;
import gl.o6;
import java.util.Arrays;
import kotlin.jvm.internal.o;

@cv4.b
/* loaded from: classes9.dex */
public final class l extends w implements tr.f {

    /* renamed from: d, reason: collision with root package name */
    public final String f444525d = "MicroMsg.KaraLiveHomeRedDotApiImpl";

    public final void aa(String str, boolean z16) throws Throwable {
        h7 h7Var;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = this.f444525d;
        if (zIsEmpty) {
            m2.e(str2, "trainDataReport reddotId null", null);
            return;
        }
        dg0.c cVar = cg0.b.f23557c;
        if (cVar == null) {
            m2.e(str2, "trainDataReport db null?", null);
            return;
        }
        Cursor cursorJ = cVar.f211080d.j("SELECT * FROM (select * from LiveHomeRedDotEvent where reddotId = '" + str + "' and action = 1)", new String[0]);
        try {
            if (cursorJ.moveToFirst()) {
                h7Var = new h7();
                h7Var.convertFrom(cursorJ);
            } else {
                h7Var = null;
            }
            cursorJ.close();
            if (h7Var == null) {
                m2.e(str2, str + " bean null", null);
                return;
            }
            LiveHomeReddotClickFeatureGroup liveHomeReddotClickFeatureGroup = new LiveHomeReddotClickFeatureGroup(h7Var.field_reddotId, h7Var.field_reddotScore, h7Var.field_isReddotScoreValid > 0, h7Var.field_title, h7Var.field_anchorId);
            o6 o6VarX0 = wf0.c.a().x0("LiveHomeRedDot", str);
            if (o6VarX0 == null) {
                o6VarX0 = new o6();
                o6VarX0.field_type = "LiveHomeRedDot";
                o6VarX0.field_id = str;
                o6VarX0.field_version = Integer.parseInt(z.f182622g.replace("0x", ""), 16);
            }
            qf0.e eVar = new qf0.e(o6VarX0.field_type, o6VarX0.field_id);
            eVar.f336424g = o6VarX0.field_extract_time;
            eVar.f336421d = o6VarX0.field_happen_time;
            eVar.f336422e = o6VarX0.field_predict_time;
            eVar.f336425h = o6VarX0.field_recall_time;
            eVar.f336423f = o6VarX0.field_prepare_time;
            eVar.f336437t = o6VarX0.field_desc;
            eVar.f336431n = o6VarX0.field_error_on_extract_all_feature;
            eVar.f336436s = o6VarX0.field_error_on_predict;
            eVar.f336432o = o6VarX0.field_all_heaviest_features;
            eVar.f336434q = o6VarX0.field_model_heaviest_features;
            eVar.f336440w = o6VarX0.field_predict_type;
            eVar.f336438u = o6VarX0.field_is_train_data_upload_finished;
            eVar.f336433p = o6VarX0.field_all_null_features;
            eVar.f336435r = o6VarX0.field_model_null_features;
            eVar.f336427j = o6VarX0.field_positive;
            eVar.f336426i = o6VarX0.field_prediction;
            eVar.f336430m = o6VarX0.field_time_on_extract_all_feature;
            eVar.f336429l = o6VarX0.field_time_on_extract;
            eVar.f336439v = o6VarX0.field_is_full_links_data_collector_finished;
            eVar.f336428k = o6VarX0.field_time_on_predict;
            long jCurrentTimeMillis = System.currentTimeMillis();
            liveHomeReddotClickFeatureGroup.build();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            m2.j(str2, "build time:" + jCurrentTimeMillis2, null);
            eVar.f336430m = jCurrentTimeMillis2;
            double d16 = (double) 1000.0f;
            String str3 = String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(eVar.f336421d / d16)}, 1));
            o.f(str3, "format(...)");
            String str4 = String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(eVar.f336425h / d16)}, 1));
            o.f(str4, "format(...)");
            pg0.f.a(liveHomeReddotClickFeatureGroup, "LiveHomeRedDot", z16 ? 1 : 0, str3, str4);
            eVar.f336438u = true;
            eVar.a();
            m2.j(str2, "report " + str + ' ' + z16, null);
            if (wf0.c.f391536b == null) {
                wf0.c.b();
            }
            wf0.c.f391536b.G0("LiveHomeRedDot", str, liveHomeReddotClickFeatureGroup.h(), z16 ? 1 : 0);
            r4.G().putString("kara_live_home_last_reddot", str);
        } catch (Throwable th6) {
            if (cursorJ != null) {
                cursorJ.close();
            }
            throw th6;
        }
    }
}
