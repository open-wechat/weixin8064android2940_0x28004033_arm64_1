package zc;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class k0 implements ad.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f443410a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f443411b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0 f443412c;

    public k0(l0 l0Var, String str, JSONObject jSONObject) {
        this.f443412c = l0Var;
        this.f443410a = str;
        this.f443411b = jSONObject;
    }

    @Override // ad.e
    public void a(ad.d dVar) {
        if (dVar == ad.d.PASS) {
            vc.l lVarD = this.f443412c.d();
            lVarD.getClass();
            lVarD.f380920c.a(new vc.d(this.f443410a, this.f443411b));
        }
    }
}
