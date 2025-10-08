package y65;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f432537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f432538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f432539f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(di5.l lVar, ArrayList arrayList, int i16) {
        super(0);
        this.f432537d = lVar;
        this.f432538e = arrayList;
        this.f432539f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f432538e.get(this.f432539f);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        this.f432537d.invoke(obj);
        return oh5.f0.f319900a;
    }
}
