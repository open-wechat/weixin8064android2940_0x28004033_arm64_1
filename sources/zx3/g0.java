package zx3;

import com.tencent.mm.plugin.sns.storage.c1;
import com.tencent.mm.plugin.sns.storage.n0;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.storage.t0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public i0 f447955a;

    /* renamed from: b, reason: collision with root package name */
    public String f447956b;

    /* renamed from: c, reason: collision with root package name */
    public final c1 f447957c;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f447954e = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(g0.class, "topLikeBackgroundImage", "getTopLikeBackgroundImage()Ljava/lang/String;", 0))};

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f447953d = new f0(null);

    public g0() {
        int i16 = t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f447957c = new n0();
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getTopLikeBackgroundImage", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
        String str = (String) ((n0) this.f447957c).a(this, f447954e[0]);
        SnsMethodCalculate.markEndTimeMs("getTopLikeBackgroundImage", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
        return str;
    }
}
