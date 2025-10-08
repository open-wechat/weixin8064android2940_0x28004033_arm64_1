package yg;

/* loaded from: classes11.dex */
public abstract class o2 {

    /* renamed from: a */
    public final d3 f436474a;

    /* renamed from: b */
    public final d3 f436475b;

    /* renamed from: c */
    public final d3 f436476c;

    /* renamed from: d */
    public final long f436477d;

    public o2(d3 d3Var, d3 d3Var2) {
        this.f436474a = d3Var;
        this.f436475b = d3Var2;
        this.f436477d = d3Var2.f436353a - d3Var.f436353a;
        d3 d3VarA = a();
        this.f436476c = d3VarA;
        d3VarA.f436354b = true;
    }

    public abstract d3 a();

    public boolean b() {
        return this.f436474a.f436355c && this.f436475b.f436355c;
    }

    public o2(d3 d3Var, d3 d3Var2, d3 d3Var3) {
        this.f436474a = d3Var;
        this.f436475b = d3Var2;
        this.f436477d = d3Var2.f436353a - d3Var.f436353a;
        this.f436476c = d3Var3;
        d3Var3.f436354b = true;
    }
}
