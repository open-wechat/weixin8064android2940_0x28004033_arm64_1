package y65;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f432605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f432606e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f432607f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(di5.l lVar, ArrayList arrayList, int i16) {
        super(0);
        this.f432605d = lVar;
        this.f432606e = arrayList;
        this.f432607f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f432606e.get(this.f432607f);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        this.f432605d.invoke(obj);
        return oh5.f0.f319900a;
    }
}
