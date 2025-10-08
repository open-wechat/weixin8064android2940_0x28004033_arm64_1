package zc;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public d f443391a;

    /* renamed from: b, reason: collision with root package name */
    public vc.g f443392b;

    public b(c cVar) {
    }

    public void a() {
        c("", null);
    }

    public void b(String str, Map map) {
        vc.g gVar = this.f443392b;
        gVar.getClass();
        if (str == null) {
            str = "";
        }
        gVar.f380912g = str;
        JSONObject jSONObject = map != null ? new JSONObject(map) : null;
        gVar.f380913h = jSONObject;
        int i16 = gVar.f380910e;
        if (i16 == 0 && gVar.f380911f == 0) {
            return;
        }
        gVar.f380906a.a(new vc.c(gVar.f380911f, i16, gVar.f380912g, jSONObject, false));
    }

    public void c(String str, JSONObject jSONObject) {
        this.f443392b.a(str, jSONObject);
    }

    public void d(Map map) {
        b("", map);
    }

    public void e(JSONObject jSONObject) {
        c("", jSONObject);
    }
}
