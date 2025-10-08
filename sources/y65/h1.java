package y65;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f432577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f432578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f432579f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(ArrayList arrayList, di5.l lVar, int i16) {
        super(2);
        this.f432577d = arrayList;
        this.f432578e = lVar;
        this.f432579f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f432579f | 1;
        i1.e(this.f432577d, this.f432578e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
