package yt4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f439670a = new HashMap();

    static {
        j1 j1Var = j1.f439646a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        JSONObject jSONObject = new JSONObject(j1Var.a(context, "methodToPermissionMap.json"));
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONArray jSONArray = jSONObject.getJSONArray(next);
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                String string = jSONArray.get(i16).toString();
                kotlin.jvm.internal.o.d(next);
                f439670a.put(string, next);
            }
        }
    }
}
