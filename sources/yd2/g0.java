package yd2;

import com.tencent.mm.feature.finder.live.v4;
import java.util.concurrent.ConcurrentHashMap;
import s00.x0;
import wq4.kg1;
import wq4.yl;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yl f434901d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(yl ylVar) {
        super(1);
        this.f434901d = ylVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        ConcurrentHashMap safeSetValue = (ConcurrentHashMap) obj;
        kotlin.jvm.internal.o.g(safeSetValue, "$this$safeSetValue");
        yl ylVar = this.f434901d;
        kg1 kg1Var = ylVar.f415304d;
        if (kg1Var == null || (string = kg1Var.getString(1)) == null) {
            string = "";
        }
        if (string.length() > 0) {
            ((v4) ((x0) bv4.n0.c(x0.class))).getClass();
            ld2.t tVar = ld2.t.f297797a;
            if (!(tVar.h(string) || tVar.i(string))) {
                safeSetValue.put(string, p.a(h0.f434904i, ylVar, null, 1, null));
            }
        }
        return oh5.f0.f319900a;
    }
}
