package zk2;

import android.view.View;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f445812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vk2.r f445813e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(a4 a4Var, vk2.r rVar) {
        super(3);
        this.f445812d = a4Var;
        this.f445813e = rVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z16;
        ((Number) obj2).intValue();
        sf2.j5 shopItem = (sf2.j5) obj3;
        kotlin.jvm.internal.o.g((View) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(shopItem, "shopItem");
        Iterator it = this.f445813e.f383880i.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (((vk2.e) it.next()).f383745b) {
                z16 = true;
                break;
            }
        }
        a4 a4Var = this.f445812d;
        a4Var.a(z16);
        a4Var.b();
        return oh5.f0.f319900a;
    }
}
