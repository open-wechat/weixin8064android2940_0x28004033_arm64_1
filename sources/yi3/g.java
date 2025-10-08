package yi3;

import android.util.Pair;
import com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditInfoStruct;
import com.tencent.mm.plugin.recordvideo.jumper.MediaEditReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.d0;
import ph5.n0;
import wk5.i0;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public MultiMediaEditInfoStruct f437075a = new MultiMediaEditInfoStruct();

    public g() {
        a();
    }

    public final void a() {
        MultiMediaEditInfoStruct multiMediaEditInfoStruct = new MultiMediaEditInfoStruct();
        this.f437075a = multiMediaEditInfoStruct;
        multiMediaEditInfoStruct.f56399j = multiMediaEditInfoStruct.b("isSlowMotion", "", true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct2 = this.f437075a;
        multiMediaEditInfoStruct2.f56395f = multiMediaEditInfoStruct2.b("ExtraInfo", "", true);
    }

    public final void b(List editList, boolean z16) {
        o.g(editList, "editList");
        ArrayList arrayList = new ArrayList(d0.q(editList, 10));
        Iterator it = editList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it.next()).isBeauty ? 1 : 0));
        }
        String strE0 = n0.e0(arrayList, "#", null, null, 0, null, null, 62, null);
        ArrayList arrayList2 = new ArrayList(d0.q(editList, 10));
        Iterator it5 = editList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(Integer.valueOf(z16 ? 0 : x8.W1(((MediaEditReportInfo.EditItem) it5.next()).targetDuration)));
        }
        String strE02 = n0.e0(arrayList2, "#", null, null, 0, null, null, 62, null);
        ArrayList arrayList3 = new ArrayList(d0.q(editList, 10));
        Iterator it6 = editList.iterator();
        while (it6.hasNext()) {
            arrayList3.add(Integer.valueOf(z16 ? 0 : x8.W1(((MediaEditReportInfo.EditItem) it6.next()).originDuration)));
        }
        String strE03 = n0.e0(arrayList3, "#", null, null, 0, null, null, 62, null);
        ArrayList arrayList4 = new ArrayList(d0.q(editList, 10));
        Iterator it7 = editList.iterator();
        while (it7.hasNext()) {
            arrayList4.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it7.next()).dragCount));
        }
        String strE04 = n0.e0(arrayList4, "#", null, null, 0, null, null, 62, null);
        ArrayList arrayList5 = new ArrayList(d0.q(editList, 10));
        Iterator it8 = editList.iterator();
        while (it8.hasNext()) {
            arrayList5.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it8.next()).scaleCount));
        }
        String strE05 = n0.e0(arrayList5, "#", null, null, 0, null, null, 62, null);
        ArrayList arrayList6 = new ArrayList(d0.q(editList, 10));
        Iterator it9 = editList.iterator();
        while (it9.hasNext()) {
            arrayList6.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it9.next()).clickEditCount));
        }
        String strE06 = n0.e0(arrayList6, "#", null, null, 0, null, null, 62, null);
        ArrayList arrayList7 = new ArrayList(d0.q(editList, 10));
        Iterator it10 = editList.iterator();
        while (it10.hasNext()) {
            arrayList7.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it10.next()).durationCutCount));
        }
        String strE07 = n0.e0(arrayList7, "#", null, null, 0, null, null, 62, null);
        ArrayList arrayList8 = new ArrayList(d0.q(editList, 10));
        Iterator it11 = editList.iterator();
        while (it11.hasNext()) {
            arrayList8.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it11.next()).durationScrollCount));
        }
        String strE08 = n0.e0(arrayList8, "#", null, null, 0, null, null, 62, null);
        ArrayList arrayList9 = new ArrayList(d0.q(editList, 10));
        Iterator it12 = editList.iterator();
        while (true) {
            int i16 = 1;
            if (!it12.hasNext()) {
                break;
            }
            MediaEditReportInfo.EditItem editItem = (MediaEditReportInfo.EditItem) it12.next();
            String str = strE0;
            ArrayList arrayList10 = arrayList9;
            if (editItem.targetDuration >= editItem.originDuration) {
                i16 = 0;
            }
            arrayList10.add(Integer.valueOf(i16));
            arrayList9 = arrayList10;
            strE0 = str;
        }
        String str2 = strE0;
        String strE09 = n0.e0(arrayList9, "#", null, null, 0, null, null, 62, null);
        ArrayList arrayList11 = new ArrayList(d0.q(editList, 10));
        Iterator it13 = editList.iterator();
        while (it13.hasNext()) {
            arrayList11.add(Integer.valueOf(((MediaEditReportInfo.EditItem) it13.next()).type));
        }
        String strE010 = n0.e0(arrayList11, "#", null, null, 0, null, null, 62, null);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct = this.f437075a;
        multiMediaEditInfoStruct.f56396g = multiMediaEditInfoStruct.b("isBeauty", str2, true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct2 = this.f437075a;
        multiMediaEditInfoStruct2.f56397h = multiMediaEditInfoStruct2.b("targetDuration", strE02, true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct3 = this.f437075a;
        multiMediaEditInfoStruct3.f56398i = multiMediaEditInfoStruct3.b("originDuration", strE03, true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct4 = this.f437075a;
        multiMediaEditInfoStruct4.f56400k = multiMediaEditInfoStruct4.b("dragCount", strE04, true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct5 = this.f437075a;
        multiMediaEditInfoStruct5.f56401l = multiMediaEditInfoStruct5.b("scaleCount", strE05, true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct6 = this.f437075a;
        multiMediaEditInfoStruct6.f56402m = multiMediaEditInfoStruct6.b("clickEditCount", strE06, true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct7 = this.f437075a;
        multiMediaEditInfoStruct7.f56403n = multiMediaEditInfoStruct7.b("durationCutCount", strE07, true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct8 = this.f437075a;
        multiMediaEditInfoStruct8.f56404o = multiMediaEditInfoStruct8.b("durationScrollCount", strE08, true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct9 = this.f437075a;
        multiMediaEditInfoStruct9.f56405p = multiMediaEditInfoStruct9.b("isDurationCut", strE09, true);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct10 = this.f437075a;
        multiMediaEditInfoStruct10.f56410u = multiMediaEditInfoStruct10.b("VideoType", strE010, true);
        this.f437075a.D = 101L;
    }

    public final void c(boolean z16, HashMap labelMap) throws JSONException {
        o.g(labelMap, "labelMap");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", labelMap.size());
        StringBuffer stringBuffer = new StringBuffer();
        Collection<Pair> collectionValues = labelMap.values();
        o.f(collectionValues, "<get-values>(...)");
        for (Pair pair : collectionValues) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(pair.first);
            sb6.append('#');
            stringBuffer.append(sb6.toString());
        }
        jSONObject.put("labelList", stringBuffer);
        jSONObject.put("enable", z16 ? 1 : 0);
        MultiMediaEditInfoStruct multiMediaEditInfoStruct = this.f437075a;
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        multiMediaEditInfoStruct.A = multiMediaEditInfoStruct.b("FilterInfo", i0.r(string, ",", ";", false), true);
        m2.j("MicroMsg.MultiMediaEditReport", "filterInfo:" + this.f437075a.A, null);
    }
}
