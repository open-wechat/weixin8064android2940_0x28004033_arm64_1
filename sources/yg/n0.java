package yg;

/* loaded from: classes11.dex */
public class n0 implements dh.t0 {

    /* renamed from: a */
    public final /* synthetic */ dh.n1 f436453a;

    /* renamed from: b */
    public final /* synthetic */ double f436454b;

    /* renamed from: c */
    public final /* synthetic */ double f436455c;

    /* renamed from: d */
    public final /* synthetic */ double f436456d;

    /* renamed from: e */
    public final /* synthetic */ double f436457e;

    /* renamed from: f */
    public final /* synthetic */ o0 f436458f;

    public n0(o0 o0Var, dh.n1 n1Var, double d16, double d17, double d18, double d19) {
        this.f436458f = o0Var;
        this.f436453a = n1Var;
        this.f436454b = d16;
        this.f436455c = d17;
        this.f436456d = d18;
        this.f436457e = d19;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        o2 o2Var = (o2) obj;
        o0 o0Var = this.f436458f;
        c1 c1Var = o0Var.f436472d;
        if (c1Var.f436319k == null || c1Var.f436324p == null) {
            return;
        }
        n3 n3Var = (n3) o2Var.f436476c;
        double dLongValue = ((Long) n3Var.f436464h.f436542a).longValue();
        double d16 = this.f436454b;
        double dLongValue2 = ((Long) n3Var.f436465i.f436542a).longValue();
        double d17 = this.f436455c;
        dh.n1 n1Var = this.f436453a;
        double dE = ((n1Var.e("modem.controller.rx") / 3600000.0d) * ((long) ((dLongValue / (d16 / 8.0d)) * 1000.0d))) + 0.0d + ((n1Var.e("modem.controller.tx") / 3600000.0d) * ((long) ((dLongValue2 / (d17 / 8.0d)) * 1000.0d))) + ((n1Var.e("modem.controller.idle") / 3600000.0d) * (r12 + r4));
        bh.g gVar = o0Var.f436471c;
        gVar.f15822f.put("power-mobile-statByte", Double.valueOf(dE));
        n3 n3Var2 = (n3) o2Var.f436476c;
        double dE2 = n1Var.e("radio.active");
        if (dE2 <= 0.0d) {
            double dA = n1Var.a("modem.controller.rx") + 0.0d;
            int iH = n1Var.h("modem.controller.tx");
            for (int i16 = 0; i16 < iH; i16++) {
                dA += n1Var.b("modem.controller.tx", i16);
            }
            dE2 = dA / (iH + 1);
        }
        gVar.f15822f.put("power-mobile-statPacket", Double.valueOf(((((dE2 / 3600.0d) / (((d16 + d17) / 8.0d) / 2048.0d)) / 3600.0d) * (((Long) n3Var2.f436466j.f436542a).longValue() + ((Long) n3Var2.f436467k.f436542a).longValue())) + 0.0d));
        double dLongValue3 = ((Long) n3Var2.f436460d.f436542a).longValue();
        double d18 = this.f436456d;
        double dLongValue4 = ((Long) n3Var2.f436461e.f436542a).longValue();
        double d19 = this.f436457e;
        gVar.f15822f.put("power-wifi-statByte", Double.valueOf(((n1Var.e("wifi.controller.rx") / 3600000.0d) * ((long) ((dLongValue3 / (d18 / 8.0d)) * 1000.0d))) + 0.0d + ((n1Var.e("wifi.controller.tx") / 3600000.0d) * ((long) ((dLongValue4 / (d19 / 8.0d)) * 1000.0d))) + ((n1Var.e("wifi.controller.idle") / 3600000.0d) * (r10 + r4))));
        gVar.f15822f.put("power-wifi-statPacket", Double.valueOf((((n1Var.e("wifi.active") / 3600.0d) / (((d18 + d19) / 8.0d) / 2048.0d)) * (((Long) n3Var2.f436462f.f436542a).longValue() + ((Long) n3Var2.f436463g.f436542a).longValue())) + 0.0d));
    }
}
