package zo;

import wq4.qy0;
import wq4.sy0;
import wq4.ty0;

/* loaded from: classes7.dex */
public final class r extends d {

    /* renamed from: o, reason: collision with root package name */
    public final di5.a f446444o;

    public r(String str, int i16, int i17, di5.a aVar) {
        super(null, 1, 0 == true ? 1 : 0);
        this.f446444o = aVar;
        sy0 sy0Var = new sy0();
        qy0 qy0Var = new qy0();
        qy0Var.set(0, str);
        qy0Var.set(2, Integer.valueOf(i16));
        sy0Var.set(0, qy0Var);
        sy0Var.set(1, Integer.valueOf(i17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 21095;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergamebindop";
        lVar.f66574a = sy0Var;
        lVar.f66575b = new ty0();
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    public void e() {
        super.e();
        di5.a aVar = this.f446444o;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
