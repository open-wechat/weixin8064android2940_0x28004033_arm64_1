package yt4;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes14.dex */
public final class h1 extends bv4.w implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final long f439634d = 86400000;

    public final void aa(h0 h0Var, g0 g0Var, JSONArray jSONArray, n0 n0Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", h0Var.f439633e);
        jSONObject.put("biz", g0Var.f439617e);
        if (((e1) n0Var).sa(h0Var, g0Var)) {
            jSONObject.put("status", 1);
        } else {
            jSONObject.put("status", 2);
        }
        h0Var.toString();
        g0Var.toString();
        jSONObject.toString();
        jSONArray.put(jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    @Override // bv4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAccountInitialized(android.content.Context r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yt4.h1.onAccountInitialized(android.content.Context):void");
    }
}
