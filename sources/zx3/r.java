package zx3;

import com.tencent.mm.plugin.sns.storage.c1;
import com.tencent.mm.plugin.sns.storage.n0;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.storage.p0;
import com.tencent.mm.plugin.sns.storage.t0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final c1 f448002a;

    /* renamed from: b, reason: collision with root package name */
    public String f448003b;

    /* renamed from: c, reason: collision with root package name */
    public final c1 f448004c;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f448001e = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(r.class, "pagUrl", "getPagUrl()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(r.class, "pagThumbUrl", "getPagThumbUrl()Ljava/lang/String;", 0))};

    /* renamed from: d, reason: collision with root package name */
    public static final q f448000d = new q(null);

    public r() {
        int i16 = t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f448002a = new p0();
        o1[] o1VarArr2 = o1.f156350d;
        this.f448004c = new n0();
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getPagThumbUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
        String str = (String) ((n0) this.f448004c).a(this, f448001e[1]);
        SnsMethodCalculate.markEndTimeMs("getPagThumbUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
        return str;
    }
}
