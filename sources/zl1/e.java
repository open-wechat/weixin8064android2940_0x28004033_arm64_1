package zl1;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import wq4.aa0;
import wq4.z90;

/* loaded from: classes2.dex */
public final class e extends c {

    /* renamed from: c, reason: collision with root package name */
    public final String f446016c;

    /* renamed from: d, reason: collision with root package name */
    public final String f446017d;

    /* renamed from: e, reason: collision with root package name */
    public final String f446018e;

    /* renamed from: f, reason: collision with root package name */
    public final int f446019f;

    public e(String plateNo) {
        o.g(plateNo, "plateNo");
        z90 z90Var = new z90();
        z90Var.f415849d = plateNo;
        super(z90Var, new aa0());
        this.f446016c = plateNo;
        this.f446017d = "MicroMsg.CgiDeletePlateNo";
        this.f446018e = "/cgi-bin/mmbiz-bin/wxabusiness/deleteuserplateinfo";
        this.f446019f = 5988;
    }

    @Override // zl1.c
    public int a() {
        return this.f446019f;
    }

    @Override // zl1.c
    public String b() {
        return this.f446017d;
    }

    @Override // zl1.c
    public String c() {
        return this.f446018e;
    }

    @Override // zl1.c
    public Object e(Continuation continuation) {
        d("send delete plateNo:" + this.f446016c);
        return super.e(continuation);
    }
}
