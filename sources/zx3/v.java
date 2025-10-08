package zx3;

import com.tencent.mm.plugin.sns.storage.c1;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.storage.p0;
import com.tencent.mm.plugin.sns.storage.t0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final c1 f448016a;

    /* renamed from: b, reason: collision with root package name */
    public String f448017b;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f448015d = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(v.class, "pagUrl", "getPagUrl()Ljava/lang/String;", 0))};

    /* renamed from: c, reason: collision with root package name */
    public static final u f448014c = new u(null);

    public v() {
        int i16 = t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f448016a = new p0();
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
        String str = (String) ((p0) this.f448016a).a(this, f448015d[0]);
        SnsMethodCalculate.markEndTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
        return str;
    }
}
