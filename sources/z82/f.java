package z82;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import ld2.k1;
import ld2.l1;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f442804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar) {
        super(1);
        this.f442804d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map reportMap = (Map) obj;
        kotlin.jvm.internal.o.g(reportMap, "reportMap");
        m2.j(this.f442804d.f442810a, "reportScore: " + reportMap, null);
        l1.f297701a.a(k1.f297691e, reportMap);
        return f0.f319900a;
    }
}
