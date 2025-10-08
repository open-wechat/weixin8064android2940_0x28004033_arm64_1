package ze;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface f {
    JSONObject a();

    default String b(f51.d dVar, Map map) {
        return f(dVar.f225938b, map);
    }

    void c(e eVar);

    void d();

    String e(String str);

    String f(String str, Map map);

    boolean g();

    String getAppId();

    Context getContext();

    default String h(f51.d dVar) {
        return e(dVar.f225938b);
    }

    boolean i();

    String j();

    default String k(String str, f51.d dVar) {
        return e(str);
    }

    l l();

    void m(e eVar);
}
