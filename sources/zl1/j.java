package zl1;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import wq4.pe5;
import wq4.qe5;

/* loaded from: classes2.dex */
public final class j extends c {

    /* renamed from: c, reason: collision with root package name */
    public final String f446036c;

    /* renamed from: d, reason: collision with root package name */
    public final String f446037d;

    /* renamed from: e, reason: collision with root package name */
    public final String f446038e;

    /* renamed from: f, reason: collision with root package name */
    public final int f446039f;

    public j(String plateNo, String wxaAppID, boolean z16) {
        o.g(plateNo, "plateNo");
        o.g(wxaAppID, "wxaAppID");
        pe5 pe5Var = new pe5();
        pe5Var.f407313d = plateNo;
        pe5Var.f407314e = wxaAppID;
        pe5Var.f407315f = z16;
        super(pe5Var, new qe5());
        this.f446036c = plateNo;
        this.f446037d = "MicroMsg.CgiReportPlateNoChosen";
        this.f446038e = "/cgi-bin/mmbiz-bin/wxabusiness/reportuserplateinfo";
        this.f446039f = 6606;
    }

    @Override // zl1.c
    public int a() {
        return this.f446039f;
    }

    @Override // zl1.c
    public String b() {
        return this.f446037d;
    }

    @Override // zl1.c
    public String c() {
        return this.f446038e;
    }

    @Override // zl1.c
    public Object e(Continuation continuation) {
        d("send chosen " + this.f446036c);
        return super.e(continuation);
    }
}
