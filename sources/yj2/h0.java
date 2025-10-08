package yj2;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import qb2.fd;
import zd2.s1;

/* loaded from: classes3.dex */
public final class h0 extends e {

    /* renamed from: i */
    public final View f437316i;

    /* renamed from: j */
    public final e0 f437317j;

    /* renamed from: k */
    public final String f437318k;

    /* renamed from: l */
    public final oh5.g f437319l;

    /* renamed from: m */
    public final oh5.g f437320m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(View bulletView, tb2.e buContext, e0 danmakuConfig) {
        super(bulletView, buContext, danmakuConfig);
        kotlin.jvm.internal.o.g(bulletView, "bulletView");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(danmakuConfig, "danmakuConfig");
        this.f437316i = bulletView;
        this.f437317j = danmakuConfig;
        this.f437318k = "LiveDanmakuManager";
        this.f437319l = oh5.h.a(f0.f437310d);
        this.f437320m = oh5.h.a(g0.f437312d);
    }

    @Override // yj2.o
    public void c(List list, String source) {
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(source, "source");
        synchronized (list) {
            ((LinkedList) ((oh5.n) this.f437319l).getValue()).clear();
            ((LinkedList) ((oh5.n) this.f437320m).getValue()).clear();
            for (Object obj : list) {
                if (obj instanceof s1) {
                    ((LinkedList) ((oh5.n) this.f437320m).getValue()).add(obj);
                } else {
                    ((LinkedList) ((oh5.n) this.f437319l).getValue()).add(obj);
                }
            }
            if (!((LinkedList) ((oh5.n) this.f437319l).getValue()).isEmpty()) {
                LinkedList linkedList = (LinkedList) ((oh5.n) this.f437319l).getValue();
                ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
                for (Object obj2 : linkedList) {
                    uo.a aVarC = i().c(0, obj2);
                    fd fdVar = obj2 instanceof fd ? (fd) obj2 : null;
                    aVarC.f374541s = fdVar != null && fdVar.o() == 4;
                    vo.a aVar = this.f437317j.f437308c;
                    aVarC.f374538p = aVar != null ? aVar.f385207g : 3000;
                    aVarC.f374528f = SystemClock.uptimeMillis();
                    arrayList.add(aVarC);
                }
                to.p pVarI = i();
                vo.a aVar2 = this.f437317j.f437308c;
                pVarI.a(arrayList, aVar2 != null ? aVar2.f385216p : false);
            }
            if (!((LinkedList) ((oh5.n) this.f437320m).getValue()).isEmpty()) {
                LinkedList<s1> linkedList2 = (LinkedList) ((oh5.n) this.f437320m).getValue();
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList2, 10));
                for (s1 s1Var : linkedList2) {
                    uo.a aVarC2 = i().c(0, s1Var.f444066a);
                    aVarC2.f374541s = s1Var.f444067b;
                    vo.a aVar3 = this.f437317j.f437308c;
                    aVarC2.f374538p = aVar3 != null ? aVar3.f385207g : 3000;
                    aVarC2.f374528f = SystemClock.uptimeMillis();
                    arrayList2.add(aVarC2);
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    i().b((uo.a) it.next(), false);
                }
            }
        }
    }

    @Override // yj2.e, yj2.o
    public void d(List list) {
        super.d(list);
        i().j(0L);
    }

    @Override // yj2.e
    public long h() {
        return SystemClock.uptimeMillis();
    }

    @Override // yj2.e
    public String j() {
        return this.f437318k;
    }

    @Override // yj2.e
    public void m(long j16) {
    }

    @Override // yj2.e, yj2.o
    public void onDetach() {
        super.onDetach();
    }
}
