package y65;

import f1.h2;
import j1.d5;

/* loaded from: classes12.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1.k f432675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f432676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f432677f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y1.k kVar, di5.l lVar, d5 d5Var) {
        super(1);
        this.f432675d = kVar;
        this.f432676e = lVar;
        this.f432677f = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h2 $receiver = (h2) obj;
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        y1.j.a(this.f432675d, false, 1, null);
        Object value = this.f432677f.getValue();
        kotlin.jvm.internal.o.f(value, "<get-value>(...)");
        this.f432676e.invoke(value);
        return oh5.f0.f319900a;
    }
}
