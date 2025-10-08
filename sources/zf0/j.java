package zf0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class j implements tr.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tr.e f444516a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f444517b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Float f444518c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f444519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yf0.e f444520e;

    public j(tr.e eVar, boolean z16, Float f16, l lVar, yf0.e eVar2) {
        this.f444516a = eVar;
        this.f444517b = z16;
        this.f444518c = f16;
        this.f444519d = lVar;
        this.f444520e = eVar2;
    }

    @Override // tr.e
    public void a(String reddotId, int i16, float f16) {
        o.g(reddotId, "reddotId");
        boolean z16 = this.f444517b;
        l lVar = this.f444519d;
        tr.e eVar = this.f444516a;
        if (!z16) {
            eVar.a(reddotId, 2, f16);
            m2.j(lVar.f444525d, "START_DOWNGRADE_PRELOAD", null);
            return;
        }
        Float f17 = this.f444518c;
        float fFloatValue = f17 != null ? f17.floatValue() : 0.0f;
        if (fFloatValue < 0.001d) {
            eVar.a(reddotId, i16, f16);
            m2.j(lVar.f444525d, "threshold invalid " + fFloatValue, null);
            return;
        }
        String strC = this.f444520e.c();
        o.f(strC, "getUid(...)");
        eVar.a(strC, f16 > fFloatValue ? 1 : 0, f16);
        m2.j(lVar.f444525d, "threshold:" + fFloatValue + " score:" + f16, null);
    }

    @Override // tr.e
    public void start(String reddotId) {
        o.g(reddotId, "reddotId");
        this.f444516a.start(reddotId);
    }
}
