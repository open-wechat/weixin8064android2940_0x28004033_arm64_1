package y65;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f432617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f432618e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ArrayList arrayList, di5.l lVar) {
        super(1);
        this.f432617d = arrayList;
        this.f432618e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1.u0 LazyRow = (a1.u0) obj;
        kotlin.jvm.internal.o.g(LazyRow, "$this$LazyRow");
        ArrayList arrayList = this.f432617d;
        a1.r0.b(LazyRow, arrayList.size(), null, null, q1.i.c(-1528827042, true, new n(arrayList, this.f432618e)), 6, null);
        return oh5.f0.f319900a;
    }
}
