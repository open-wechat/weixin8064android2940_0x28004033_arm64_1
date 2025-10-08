package zl1;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import wq4.xf6;
import wq4.yf6;

/* loaded from: classes2.dex */
public final class k extends c {

    /* renamed from: c, reason: collision with root package name */
    public final String f446040c;

    /* renamed from: d, reason: collision with root package name */
    public final String f446041d;

    /* renamed from: e, reason: collision with root package name */
    public final String f446042e;

    /* renamed from: f, reason: collision with root package name */
    public final String f446043f;

    /* renamed from: g, reason: collision with root package name */
    public final int f446044g;

    public k(String oldPlateNo, String newPlateNo) {
        o.g(oldPlateNo, "oldPlateNo");
        o.g(newPlateNo, "newPlateNo");
        xf6 xf6Var = new xf6();
        xf6Var.f414283d = oldPlateNo;
        xf6Var.f414284e = newPlateNo;
        super(xf6Var, new yf6());
        this.f446040c = oldPlateNo;
        this.f446041d = newPlateNo;
        this.f446042e = "MicroMsg.CgiUpdatePlateNo";
        this.f446043f = "/cgi-bin/mmbiz-bin/wxabusiness/updateuserplateinfo";
        this.f446044g = 4063;
    }

    @Override // zl1.c
    public int a() {
        return this.f446044g;
    }

    @Override // zl1.c
    public String b() {
        return this.f446042e;
    }

    @Override // zl1.c
    public String c() {
        return this.f446043f;
    }

    @Override // zl1.c
    public Object e(Continuation continuation) {
        d("send update plateNo " + this.f446040c + "=>" + this.f446041d);
        return super.e(continuation);
    }
}
