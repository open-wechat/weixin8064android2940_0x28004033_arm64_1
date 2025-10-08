package ys4;

import di5.l;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ JSONArray f439220d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(JSONArray jSONArray) {
        super(1);
        this.f439220d = jSONArray;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean z16 = obj instanceof JSONObject;
        JSONArray jSONArray = this.f439220d;
        if (z16) {
            JSONObject jSONObject = (JSONObject) obj;
            o.g(jSONObject, "<this>");
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                boolean z17 = objOpt instanceof JSONObject;
                c cVar = c.f439223a;
                if (z17) {
                    objOpt = cVar.c((JSONObject) objOpt);
                } else if (objOpt instanceof JSONArray) {
                    objOpt = cVar.b((JSONArray) objOpt);
                }
                jSONObject2.put(next, objOpt);
            }
            jSONArray.put(jSONObject2);
        } else if (obj instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) obj;
            o.g(jSONArray2, "<this>");
            JSONArray jSONArray3 = new JSONArray();
            c.d(jSONArray2, new a(jSONArray3));
            jSONArray.put(jSONArray3);
        } else {
            jSONArray.put(obj);
        }
        return f0.f319900a;
    }
}
