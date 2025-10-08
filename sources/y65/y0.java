package y65;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.w1;

/* loaded from: classes7.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z65.n0 f432680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f432681e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z65.n0 n0Var, di5.l lVar) {
        super(1);
        this.f432680d = n0Var;
        this.f432681e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (((w1) ((com.tencent.mm.pluginsdk.ui.span.p) bv4.n0.c(com.tencent.mm.pluginsdk.ui.span.p.class))).fa(it) || ((w1) ((com.tencent.mm.pluginsdk.ui.span.p) bv4.n0.c(com.tencent.mm.pluginsdk.ui.span.p.class))).da(it)) {
            m2.j("MicroMsg.ImageQuerySearchBar", "input is emoji, return", null);
        } else if (!TextUtils.equals(it, " ")) {
            this.f432680d.Q3(it);
            this.f432681e.invoke(it);
        }
        return oh5.f0.f319900a;
    }
}
