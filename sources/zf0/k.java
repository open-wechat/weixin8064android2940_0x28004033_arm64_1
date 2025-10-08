package zf0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class k implements tr.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tr.e f444521a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f444522b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Float f444523c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f444524d;

    public k(tr.e eVar, boolean z16, Float f16, l lVar) {
        this.f444521a = eVar;
        this.f444522b = z16;
        this.f444523c = f16;
        this.f444524d = lVar;
    }

    @Override // tr.e
    public void a(String reddotId, int i16, float f16) {
        o.g(reddotId, "reddotId");
        boolean z16 = this.f444522b;
        l lVar = this.f444524d;
        tr.e eVar = this.f444521a;
        if (!z16) {
            eVar.a(reddotId, 2, f16);
            m2.j(lVar.f444525d, "cell START_DOWNGRADE_PRELOAD", null);
            return;
        }
        Float f17 = this.f444523c;
        float fFloatValue = f17 != null ? f17.floatValue() : 0.0f;
        if (fFloatValue < 0.001d) {
            eVar.a(reddotId, i16, f16);
            m2.j(lVar.f444525d, "cell threshold invalid " + fFloatValue, null);
            return;
        }
        eVar.a(reddotId, f16 > fFloatValue ? 1 : 0, f16);
        m2.j(lVar.f444525d, "cell threshold:" + fFloatValue + " score:" + f16, null);
    }

    @Override // tr.e
    public void start(String reddotId) {
        o.g(reddotId, "reddotId");
        this.f444521a.start(reddotId);
    }
}
