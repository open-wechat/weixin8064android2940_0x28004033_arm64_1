package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f440790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2.m1[] f440791e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.s f440792f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f440793g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o2.w0 f440794h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int[] f440795i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t1 f440796m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k2[] f440797n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p0 f440798o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f440799p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f440800q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(List list, o2.m1[] m1VarArr, di5.s sVar, int i16, o2.w0 w0Var, int[] iArr, t1 t1Var, k2[] k2VarArr, p0 p0Var, int i17, kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f440790d = list;
        this.f440791e = m1VarArr;
        this.f440792f = sVar;
        this.f440793g = i16;
        this.f440794h = w0Var;
        this.f440795i = iArr;
        this.f440796m = t1Var;
        this.f440797n = k2VarArr;
        this.f440798o = p0Var;
        this.f440799p = i17;
        this.f440800q = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t1 t1Var;
        t1 t1Var2;
        o2.m1[] m1VarArr;
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        int size = this.f440790d.size();
        int[] iArr = new int[size];
        int i16 = 0;
        int i17 = 0;
        while (true) {
            t1Var = t1.Horizontal;
            t1Var2 = this.f440796m;
            m1VarArr = this.f440791e;
            if (i17 >= size) {
                break;
            }
            o2.m1 m1Var = m1VarArr[i17];
            kotlin.jvm.internal.o.d(m1Var);
            iArr[i17] = t1Var2 == t1Var ? m1Var.f316012d : m1Var.f316013e;
            i17++;
        }
        di5.s sVar = this.f440792f;
        Integer numValueOf = Integer.valueOf(this.f440793g);
        o2.w0 w0Var = this.f440794h;
        sVar.v(numValueOf, iArr, w0Var.getLayoutDirection(), this.f440794h, this.f440795i);
        int length = m1VarArr.length;
        int i18 = 0;
        while (i16 < length) {
            o2.m1 m1Var2 = m1VarArr[i16];
            int i19 = i18 + 1;
            kotlin.jvm.internal.o.d(m1Var2);
            k2 k2Var = this.f440797n[i18];
            p0 p0Var = k2Var != null ? k2Var.f440821c : null;
            if (p0Var == null) {
                p0Var = this.f440798o;
            }
            int iA = p0Var.a(this.f440799p - (t1Var2 == t1Var ? m1Var2.f316013e : m1Var2.f316012d), t1Var2 == t1Var ? i3.s.Ltr : w0Var.getLayoutDirection(), m1Var2, this.f440800q.f292775d);
            int[] iArr2 = this.f440795i;
            if (t1Var2 == t1Var) {
                o2.l1.b(layout, m1Var2, iArr2[i18], iA, 0.0f, 4, null);
            } else {
                o2.l1.b(layout, m1Var2, iA, iArr2[i18], 0.0f, 4, null);
            }
            i16++;
            i18 = i19;
        }
        return oh5.f0.f319900a;
    }
}
