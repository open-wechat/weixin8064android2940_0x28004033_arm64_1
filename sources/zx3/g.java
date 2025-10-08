package zx3;

import com.tencent.mm.plugin.sns.storage.c1;
import com.tencent.mm.plugin.sns.storage.m0;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.storage.t0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final c1 f447952a;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f447951c = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(g.class, "bannerImageList", "getBannerImageList()Ljava/util/List;", 0))};

    /* renamed from: b, reason: collision with root package name */
    public static final f f447950b = new f(null);

    public g() {
        int i16 = t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        SnsMethodCalculate.markStartTimeMs("withList", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion");
        m0 m0Var = new m0();
        SnsMethodCalculate.markEndTimeMs("withList", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion");
        this.f447952a = m0Var;
    }

    public final List a() {
        SnsMethodCalculate.markStartTimeMs("getBannerImageList", "com.tencent.mm.plugin.sns.storage.adsocial.BannerInfo");
        c1 c1Var = this.f447952a;
        ki5.v property = f447951c[0];
        m0 m0Var = (m0) c1Var;
        m0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion$withList$1");
        SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion$withList$1");
        kotlin.jvm.internal.o.g(property, "property");
        List list = m0Var.f156320a;
        SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion$withList$1");
        SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion$withList$1");
        SnsMethodCalculate.markEndTimeMs("getBannerImageList", "com.tencent.mm.plugin.sns.storage.adsocial.BannerInfo");
        return list;
    }
}
