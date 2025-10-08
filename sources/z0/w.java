package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2.m1[] f440885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f440886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2.w0 f440887f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f440888g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f440889h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v1.d f440890i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(o2.m1[] m1VarArr, List list, o2.w0 w0Var, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, v1.d dVar) {
        super(1);
        this.f440885d = m1VarArr;
        this.f440886e = list;
        this.f440887f = w0Var;
        this.f440888g = f0Var;
        this.f440889h = f0Var2;
        this.f440890i = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        v1.d dVar = this.f440890i;
        o2.m1[] m1VarArr = this.f440885d;
        int length = m1VarArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i17 < length) {
            o2.m1 m1Var = m1VarArr[i17];
            int i18 = i16 + 1;
            if (m1Var == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            }
            y.b(layout, m1Var, (o2.q0) this.f440886e.get(i16), this.f440887f.getLayoutDirection(), this.f440888g.f292775d, this.f440889h.f292775d, dVar);
            i17++;
            i16 = i18;
        }
        return oh5.f0.f319900a;
    }
}
