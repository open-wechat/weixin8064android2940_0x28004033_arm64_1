package ys4;

import android.net.Uri;
import android.os.Bundle;
import di5.l;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;
import ph5.u0;
import wk5.g0;
import wk5.h0;
import wk5.w;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f439223a = new c();

    public static final JSONObject a(JSONObject jSONObject) {
        o.g(jSONObject, "<this>");
        String[] strArr = new String[jSONObject.length()];
        Iterator<String> itKeys = jSONObject.keys();
        o.f(itKeys, "keys(...)");
        int i16 = 0;
        while (itKeys.hasNext()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            u0 u0Var = new u0(i16, itKeys.next());
            strArr[u0Var.f327446a] = (String) u0Var.f327447b;
            i16 = i17;
        }
        return new JSONObject(jSONObject, strArr);
    }

    public static final void d(JSONArray jSONArray, l block) {
        o.g(jSONArray, "<this>");
        o.g(block, "block");
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            block.invoke(jSONArray.get(i16));
        }
    }

    public static final String e(JSONObject jsonObject, String key) {
        o.g(jsonObject, "jsonObject");
        o.g(key, "key");
        Object objOpt = jsonObject.opt(key);
        return (objOpt == null || o.b(JSONObject.NULL, objOpt)) ? "" : objOpt.toString();
    }

    public final JSONArray b(JSONArray jSONArray) {
        o.g(jSONArray, "<this>");
        JSONArray jSONArray2 = new JSONArray();
        d(jSONArray, new a(jSONArray2));
        return jSONArray2;
    }

    public final JSONObject c(JSONObject jSONObject) {
        o.g(jSONObject, "<this>");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            boolean z16 = objOpt instanceof JSONObject;
            c cVar = f439223a;
            if (z16) {
                objOpt = cVar.c((JSONObject) objOpt);
            } else if (objOpt instanceof JSONArray) {
                objOpt = cVar.b((JSONArray) objOpt);
            }
            jSONObject2.put(next, objOpt);
        }
        return jSONObject2;
    }

    public final void f(JSONObject jSONObject, Uri uri) throws JSONException {
        Set<String> queryParameterNames;
        String queryParameter;
        o.g(jSONObject, "<this>");
        if (uri == null || (queryParameterNames = uri.getQueryParameterNames()) == null || queryParameterNames.isEmpty()) {
            return;
        }
        for (String str : queryParameterNames) {
            if (str != null && (queryParameter = uri.getQueryParameter(str)) != null) {
                try {
                    Integer numG = h0.g(queryParameter);
                    if (numG == null || jSONObject.putOpt(str, Integer.valueOf(numG.intValue())) == null) {
                        Long lH = h0.h(queryParameter);
                        if ((lH != null ? jSONObject.putOpt(str, Long.valueOf(lH.longValue())) : null) == null) {
                            Float fE = g0.e(queryParameter);
                            if ((fE != null ? jSONObject.putOpt(str, Float.valueOf(fE.floatValue())) : null) == null) {
                                Double dValueOf = w.f393314a.d(queryParameter) ? Double.valueOf(Double.parseDouble(queryParameter)) : null;
                                if ((dValueOf != null ? jSONObject.putOpt(str, Double.valueOf(dValueOf.doubleValue())) : null) == null) {
                                    Boolean bool = o.b(queryParameter, "true") ? Boolean.TRUE : o.b(queryParameter, "false") ? Boolean.FALSE : null;
                                    if ((bool != null ? jSONObject.putOpt(str, Boolean.valueOf(bool.booleanValue())) : null) == null) {
                                        BigDecimal bigDecimal = w.f393314a.d(queryParameter) ? new BigDecimal(queryParameter) : null;
                                        if ((bigDecimal != null ? jSONObject.putOpt(str, bigDecimal) : null) == null) {
                                            jSONObject.putOpt(str, queryParameter);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final Bundle g(JSONObject jSONObject) {
        o.g(jSONObject, "<this>");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            o.f(next, "next(...)");
            String str = next;
            Object objOpt = jSONObject.opt(str);
            if (objOpt != null) {
                if (objOpt instanceof Integer) {
                    bundle.putInt(str, ((Number) objOpt).intValue());
                } else if (objOpt instanceof Long) {
                    bundle.putLong(str, ((Number) objOpt).longValue());
                } else if (objOpt instanceof Float) {
                    bundle.putFloat(str, ((Number) objOpt).floatValue());
                } else if (objOpt instanceof Double) {
                    bundle.putDouble(str, ((Number) objOpt).doubleValue());
                } else if (objOpt instanceof Boolean) {
                    bundle.putBoolean(str, ((Boolean) objOpt).booleanValue());
                } else if (objOpt instanceof String) {
                    bundle.putString(str, (String) objOpt);
                }
            }
        }
        return bundle;
    }
}
