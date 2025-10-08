package y65;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f432565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f432566e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(ArrayList arrayList, di5.l lVar) {
        super(1);
        this.f432565d = arrayList;
        this.f432566e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1.u0 LazyColumn = (a1.u0) obj;
        kotlin.jvm.internal.o.g(LazyColumn, "$this$LazyColumn");
        ArrayList arrayList = this.f432565d;
        a1.r0.b(LazyColumn, arrayList.size(), null, null, q1.i.c(1666582332, true, new f1(arrayList, this.f432566e)), 6, null);
        return oh5.f0.f319900a;
    }
}
