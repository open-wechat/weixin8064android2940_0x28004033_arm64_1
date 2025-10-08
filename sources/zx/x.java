package zx;

import android.content.Context;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ox.a2;
import ox.y1;

/* loaded from: classes.dex */
public final class x implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447824l;
    }

    @Override // zx.n
    public boolean b() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [wy.n] */
    /* JADX WARN: Type inference failed for: r5v2, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        LinkedList linkedList;
        LinkedList<JSONObject> linkedList2;
        LinkedList linkedList3;
        String str;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        v vVar = new v();
        vVar.f447867b = callback;
        vVar.f447868c = jSONObject;
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            m2.s("OpenShareDialogEcsActionHandler", "params not set", null);
            callback.a();
            return;
        }
        vVar.f447866a = jSONObjectOptJSONObject.optString("relayParams");
        ?? r46 = wy.o.f418105d;
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("menuList1");
        if (jSONArrayOptJSONArray != null) {
            s sVar = s.f447855d;
            linkedList = new LinkedList();
            je.e.b(jSONArrayOptJSONArray, new je.d(sVar, linkedList));
        } else {
            linkedList = null;
        }
        ?? r56 = ph5.p0.f327427d;
        if (linkedList == null) {
            linkedList = r56;
        }
        List listA = r46.a(linkedList);
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("menuList2Custom");
        if (jSONArrayOptJSONArray2 != null) {
            t tVar = t.f447863d;
            linkedList2 = new LinkedList();
            je.e.b(jSONArrayOptJSONArray2, new je.d(tVar, linkedList2));
        } else {
            linkedList2 = null;
        }
        if (linkedList2 == null) {
            linkedList2 = r56;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("menuList2");
        if (jSONArrayOptJSONArray3 != null) {
            u uVar = u.f447864d;
            linkedList3 = new LinkedList();
            je.e.b(jSONArrayOptJSONArray3, new je.d(uVar, linkedList3));
        } else {
            linkedList3 = null;
        }
        if (linkedList3 != null) {
            r56 = linkedList3;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList2, 10));
        for (JSONObject jSONObject2 : linkedList2) {
            arrayList2.add(new wy.o(wy.b.f418079e, jSONObject2, jSONObject2.optInt("disable") > 0));
        }
        arrayList.addAll(arrayList2);
        arrayList.addAll(r46.a(r56));
        ArrayList arrayList3 = (ArrayList) listA;
        if (arrayList3.isEmpty() && arrayList.isEmpty()) {
            m2.s("OpenShareDialogEcsActionHandler", "menuList is empty", null);
            callback.a();
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sourceReportData");
        if (context == null) {
            callback.a();
            return;
        }
        if (arrayList3.isEmpty() && arrayList.isEmpty()) {
            str = "menuList is Empty";
        } else {
            Iterator it = arrayList3.iterator();
            while (true) {
                if (it.hasNext()) {
                    wy.b bVar = ((wy.o) it.next()).f418106a;
                    if (bVar != wy.b.f418080f && bVar != wy.b.f418081g && bVar != wy.b.f418084m) {
                        str = "menuList1 parameter is invalid";
                        break;
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            str = null;
                            break;
                        }
                        wy.o oVar = (wy.o) it5.next();
                        wy.b bVar2 = oVar.f418106a;
                        if (bVar2 == wy.b.f418079e) {
                            JSONObject jSONObject3 = oVar.f418107b;
                            if (jSONObject3 == null || jSONObject3.optInt(d4.COL_ID) == 0) {
                                break;
                            }
                            String strOptString = jSONObject3.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                            if (strOptString == null || strOptString.length() == 0) {
                                break;
                            }
                            String strOptString2 = jSONObject3.optString("icon");
                            if (strOptString2 == null || strOptString2.length() == 0) {
                                break;
                            }
                            String strOptString3 = jSONObject3.optString("darkIcon");
                            if (strOptString3 == null || strOptString3.length() == 0) {
                                break;
                            }
                        } else {
                            if (bVar2 != wy.b.f418082h && bVar2 != wy.b.f418083i) {
                                str = "menuList2 parameter is invalid";
                                break;
                            }
                        }
                    }
                    str = "menuList2Custom parameter is invalid";
                }
            }
        }
        if (str == null) {
            ((rd5.t0) rd5.t0.f344539d).B(new wy.m(context, listA, arrayList, vVar, jSONObjectOptJSONObject2));
            return;
        }
        m2.s("OpenShareDialogEcsActionHandler", "didCancel: ".concat(str), null);
        y1 y1Var = vVar.f447867b;
        if (y1Var != null) {
            y1Var.a();
        }
    }

    @Override // zx.n
    public JSONObject d(int i16, Context context, JSONObject data, a2 envHandler) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(envHandler, "envHandler");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("menuList2Custom") : null;
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        w wVar = w.f447869d;
        LinkedList<JSONObject> linkedList = new LinkedList();
        je.e.b(jSONArrayOptJSONArray, new je.d(wVar, linkedList));
        for (JSONObject jSONObject2 : linkedList) {
            String strOptString = jSONObject2.optString("icon");
            kotlin.jvm.internal.o.d(strOptString);
            com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.l) envHandler;
            String strA = lVar.a(strOptString);
            boolean z16 = true;
            if (!(strOptString.length() == 0)) {
                if (!(strA == null || strA.length() == 0)) {
                    jSONObject.put(strOptString, strA);
                    String strOptString2 = jSONObject2.optString("darkIcon");
                    kotlin.jvm.internal.o.d(strOptString2);
                    String strA2 = lVar.a(strOptString2);
                    if (!(strOptString2.length() == 0)) {
                        if (strA2 != null && strA2.length() != 0) {
                            z16 = false;
                        }
                        if (!z16) {
                            jSONObject.put(strOptString2, strA2);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }
}
