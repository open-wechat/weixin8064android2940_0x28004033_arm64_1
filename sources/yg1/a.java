package yg1;

import java.util.List;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f436584d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(r rVar) {
        super(1);
        this.f436584d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        r rVar = this.f436584d;
        rVar.f436623e = it;
        rVar.f436622d.countDown();
        return f0.f319900a;
    }
}
