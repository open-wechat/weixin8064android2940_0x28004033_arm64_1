package zx3;

import com.tencent.mm.plugin.sns.storage.c1;
import com.tencent.mm.plugin.sns.storage.n0;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.storage.t0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final c1 f448021a;

    /* renamed from: b, reason: collision with root package name */
    public final c1 f448022b;

    /* renamed from: c, reason: collision with root package name */
    public String f448023c;

    /* renamed from: d, reason: collision with root package name */
    public String f448024d;

    /* renamed from: e, reason: collision with root package name */
    public String f448025e;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f448020g = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(y.class, "icon", "getIcon()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(y.class, "iconDark", "getIconDark()Ljava/lang/String;", 0))};

    /* renamed from: f, reason: collision with root package name */
    public static final x f448019f = new x(null);

    public y() {
        int i16 = t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f448021a = new n0();
        this.f448022b = new n0();
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getIcon", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
        String str = (String) ((n0) this.f448021a).a(this, f448020g[0]);
        SnsMethodCalculate.markEndTimeMs("getIcon", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
        return str;
    }
}
