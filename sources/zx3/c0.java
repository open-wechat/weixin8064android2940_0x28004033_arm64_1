package zx3;

import com.tencent.mm.plugin.sns.storage.c1;
import com.tencent.mm.plugin.sns.storage.n0;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.storage.p0;
import com.tencent.mm.plugin.sns.storage.t0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public abstract class c0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f447928f = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(c0.class, "pagThumbUrl", "getPagThumbUrl()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(c0.class, "pagUrl", "getPagUrl()Ljava/lang/String;", 0))};

    /* renamed from: a, reason: collision with root package name */
    public final c1 f447929a;

    /* renamed from: b, reason: collision with root package name */
    public final c1 f447930b;

    /* renamed from: c, reason: collision with root package name */
    public String f447931c;

    /* renamed from: d, reason: collision with root package name */
    public int f447932d;

    /* renamed from: e, reason: collision with root package name */
    public int f447933e;

    public c0() {
        int i16 = t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f447929a = new n0();
        o1[] o1VarArr2 = o1.f156350d;
        this.f447930b = new p0();
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        String str = this.f447931c;
        SnsMethodCalculate.markEndTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getPagThumbUrl", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        String str = (String) ((n0) this.f447929a).a(this, f447928f[0]);
        SnsMethodCalculate.markEndTimeMs("getPagThumbUrl", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        return str;
    }

    public final String c() {
        SnsMethodCalculate.markStartTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        String str = (String) ((p0) this.f447930b).a(this, f447928f[1]);
        SnsMethodCalculate.markEndTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        return str;
    }

    public final boolean d() {
        SnsMethodCalculate.markStartTimeMs("isPAGInfoValid", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        boolean z16 = !x8.N0(b(), c(), this.f447931c) && this.f447932d > 0 && this.f447933e > 0;
        SnsMethodCalculate.markEndTimeMs("isPAGInfoValid", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        return z16;
    }

    public final void e(int i16) {
        SnsMethodCalculate.markStartTimeMs("setHeight", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        this.f447933e = i16;
        SnsMethodCalculate.markEndTimeMs("setHeight", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
    }

    public final void f(String str) {
        SnsMethodCalculate.markStartTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        this.f447931c = str;
        SnsMethodCalculate.markEndTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
    }

    public final void g(String str) {
        SnsMethodCalculate.markStartTimeMs("setPagThumbUrl", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        ((n0) this.f447929a).b(this, f447928f[0], str);
        SnsMethodCalculate.markEndTimeMs("setPagThumbUrl", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
    }

    public final void h(String str) {
        SnsMethodCalculate.markStartTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        ((p0) this.f447930b).b(this, f447928f[1], str);
        SnsMethodCalculate.markEndTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
    }

    public final void i(int i16) {
        SnsMethodCalculate.markStartTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
        this.f447932d = i16;
        SnsMethodCalculate.markEndTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.PagInfo");
    }
}
