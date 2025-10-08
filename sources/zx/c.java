package zx;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ox.y1;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f447809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f447810e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String[] strArr, y1 y1Var) {
        super(1);
        this.f447809d = strArr;
        this.f447810e = y1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String[] strings = (String[]) obj;
        kotlin.jvm.internal.o.g(strings, "strings");
        int length = strings.length;
        int length2 = this.f447809d.length;
        y1 y1Var = this.f447810e;
        if (length != length2) {
            y1Var.a();
        } else {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (String str : strings) {
                jSONArray.put(str);
            }
            jSONObject.put("resultStrings", jSONArray);
            y1Var.c(jSONObject);
        }
        return oh5.f0.f319900a;
    }
}
