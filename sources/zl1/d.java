package zl1;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import wq4.u60;
import wq4.v60;

/* loaded from: classes2.dex */
public final class d extends c {

    /* renamed from: c, reason: collision with root package name */
    public final String f446012c;

    /* renamed from: d, reason: collision with root package name */
    public final String f446013d;

    /* renamed from: e, reason: collision with root package name */
    public final String f446014e;

    /* renamed from: f, reason: collision with root package name */
    public final int f446015f;

    public d(String plateNo) {
        o.g(plateNo, "plateNo");
        u60 u60Var = new u60();
        u60Var.f411366d = plateNo;
        super(u60Var, new v60());
        this.f446012c = plateNo;
        this.f446013d = "MicroMsg.CgiCreatePlateNo";
        this.f446014e = "/cgi-bin/mmbiz-bin/wxabusiness/createuserplateinfo";
        this.f446015f = 5876;
    }

    @Override // zl1.c
    public int a() {
        return this.f446015f;
    }

    @Override // zl1.c
    public String b() {
        return this.f446013d;
    }

    @Override // zl1.c
    public String c() {
        return this.f446014e;
    }

    @Override // zl1.c
    public Object e(Continuation continuation) {
        d("send create " + this.f446012c);
        return super.e(continuation);
    }
}
