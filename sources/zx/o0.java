package zx;

import org.json.JSONException;
import org.json.JSONObject;
import ox.y1;

/* loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f447845d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(y1 y1Var) {
        super(1);
        this.f447845d = y1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", zBooleanValue);
        this.f447845d.c(jSONObject);
        return oh5.f0.f319900a;
    }
}
