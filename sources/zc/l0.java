package zc;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class l0 implements d {

    /* renamed from: d */
    public final ConcurrentHashMap f443414d = new ConcurrentHashMap();

    /* renamed from: e */
    public ad.c f443415e;

    public void a() {
    }

    public void b(String str, JSONObject jSONObject) {
        k0 k0Var = new k0(this, str, jSONObject);
        ad.c cVar = this.f443415e;
        if (cVar == null) {
            cVar = ad.c.f2452a;
        }
        cVar.a(str, k0Var);
    }

    public void c(e eVar) {
        j0 j0Var = new j0(this, eVar);
        ad.c cVar = this.f443415e;
        if (cVar == null) {
            cVar = ad.c.f2452a;
        }
        cVar.a(eVar.b(), j0Var);
    }

    public abstract vc.l d();

    public abstract String e();

    public void f(Class cls, d dVar) {
        try {
            c cVar = (c) cls.newInstance();
            if (dVar == null) {
                dVar = this;
            }
            try {
                cVar.f443393d = dVar;
                this.f443414d.put(cVar.b(), cls);
                d().f380922e.put(cVar.b(), new h0(this, cVar));
            } catch (Exception e16) {
                m2.e("Luggage.LuggageRuntime", "registerJsApi: " + e16, null);
            }
        } catch (Exception e17) {
            m2.e("Luggage.LuggageRuntime", "JsApi Initialize failed, %s, %s", cls.getName(), e17);
        }
    }

    public void g(List list, d dVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f((Class) it.next(), dVar);
        }
    }
}
