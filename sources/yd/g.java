package yd;

import android.util.ArrayMap;
import oh5.f0;

/* loaded from: classes8.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n f434801d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n nVar) {
        super(1);
        this.f434801d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        je.k lifecycle = (je.k) obj;
        kotlin.jvm.internal.o.g(lifecycle, "$this$lifecycle");
        n nVar = this.f434801d;
        lifecycle.b(new c(nVar));
        d dVar = new d(nVar);
        r11.b bVar = r11.b.SUSPEND;
        ArrayMap arrayMap = lifecycle.f279559e;
        arrayMap.put(bVar, dVar);
        arrayMap.put(r11.b.FOREGROUND, new e(nVar));
        lifecycle.c(new f(nVar));
        return f0.f319900a;
    }
}
