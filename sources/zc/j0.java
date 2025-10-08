package zc;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class j0 implements ad.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f443404a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f443405b;

    public j0(l0 l0Var, e eVar) {
        this.f443405b = l0Var;
        this.f443404a = eVar;
    }

    @Override // ad.e
    public void a(ad.d dVar) {
        e eVar = this.f443404a;
        if (eVar == null) {
            m2.e("Luggage.LuggageRuntime", "Null Event, Ignore", null);
            return;
        }
        if (dVar == ad.d.PASS) {
            vc.l lVarD = this.f443405b.d();
            String strB = eVar.b();
            JSONObject jSONObjectA = eVar.a();
            lVarD.getClass();
            lVarD.f380920c.a(new vc.d(strB, jSONObjectA));
        }
    }
}
