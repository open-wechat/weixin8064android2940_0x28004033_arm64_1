package y65;

import j1.d5;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f432546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z65.n0 f432547e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f432548f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f432549g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f432550h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d5 f432551i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f432552m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f432553n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f432554o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ di5.l f432555p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(kotlin.jvm.internal.h0 h0Var, z65.n0 n0Var, d5 d5Var, di5.l lVar, int i16, d5 d5Var2, String str, kotlin.jvm.internal.e0 e0Var, kotlin.jvm.internal.e0 e0Var2, di5.l lVar2) {
        super(1);
        this.f432546d = h0Var;
        this.f432547e = n0Var;
        this.f432548f = d5Var;
        this.f432549g = lVar;
        this.f432550h = i16;
        this.f432551i = d5Var2;
        this.f432552m = str;
        this.f432553n = e0Var;
        this.f432554o = e0Var2;
        this.f432555p = lVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z65.p0 p0Var;
        z65.p0 p0Var2;
        a1.u0 LazyColumn = (a1.u0) obj;
        kotlin.jvm.internal.o.g(LazyColumn, "$this$LazyColumn");
        ArrayList<yo.d> arrayList = (ArrayList) this.f432546d.f292782d;
        if (arrayList != null) {
            for (yo.d dVar : arrayList) {
                boolean zB = kotlin.jvm.internal.o.b(dVar.f437952a, "TOP");
                String strName = null;
                z65.n0 n0Var = this.f432547e;
                if (zB) {
                    if (n0Var != null) {
                        d5 d5Var = this.f432548f;
                        if (kotlin.jvm.internal.o.b((d5Var == null || (p0Var2 = (z65.p0) d5Var.getValue()) == null) ? null : p0Var2.name(), "PERSON") && n0Var.B) {
                            a1.r0.a(LazyColumn, null, null, q1.i.c(-1515207373, true, new y(n0Var, this.f432549g)), 3, null);
                        } else {
                            if (d5Var != null && (p0Var = (z65.p0) d5Var.getValue()) != null) {
                                strName = p0Var.name();
                            }
                            if (kotlin.jvm.internal.o.b(strName, "NORMAL")) {
                                a1.r0.a(LazyColumn, null, null, q1.i.c(-2055083620, true, new z(n0Var)), 3, null);
                            }
                        }
                    } else {
                        a1.r0.a(LazyColumn, null, null, q1.i.c(-37512479, true, new a0(this.f432550h)), 3, null);
                    }
                } else if (kotlin.jvm.internal.o.b(dVar.f437952a, "BOTTOM")) {
                    a1.r0.a(LazyColumn, null, null, q1.i.c(1522667302, true, new b0(this.f432551i, n0Var, this.f432552m)), 3, null);
                } else {
                    q1.a aVarC = q1.i.c(-1942636727, true, new c0(dVar));
                    a1.y0 y0Var = (a1.y0) LazyColumn;
                    List arrayList2 = y0Var.f339c;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        y0Var.f339c = arrayList2;
                    }
                    arrayList2.add(Integer.valueOf(y0Var.f337a.f6070c));
                    y0Var.a(null, null, aVarC);
                    a1.r0.a(LazyColumn, null, null, q1.i.c(-416341306, true, new e0(dVar, this.f432553n, this.f432554o, this.f432555p)), 3, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
