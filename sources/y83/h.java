package y83;

import android.graphics.Rect;

/* loaded from: classes9.dex */
public final class h implements gw4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f432887a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f432888b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f432889c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rect f432890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f432891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f432892f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f432893g;

    public h(int i16, int i17, float f16, Rect rect, m mVar, int i18, int i19) {
        this.f432887a = i16;
        this.f432888b = i17;
        this.f432889c = f16;
        this.f432890d = rect;
        this.f432891e = mVar;
        this.f432892f = i18;
        this.f432893g = i19;
    }

    @Override // gw4.a
    public final void a(float f16) {
        float f17 = this.f432887a;
        int i16 = this.f432888b;
        float f18 = this.f432889c;
        float fHeight = (((i16 * f18) - this.f432890d.height()) / 2) * f16 * (1 / f18);
        float f19 = i16 - fHeight;
        m mVar = this.f432891e;
        w83.e eVar = mVar.f432911d;
        if (eVar != null) {
            eVar.setMaskAlpha((int) (255 * f16));
        }
        w83.e eVar2 = mVar.f432911d;
        if (eVar2 != null) {
            eVar2.a(0.0f, fHeight, f17, f19);
        }
        int i17 = w83.e.f389837u;
        float f26 = (w83.e.f389837u * f16) / f18;
        w83.e eVar3 = mVar.f432911d;
        if (eVar3 != null) {
            eVar3.b(f26, f26, f26, f26, f26, f26, f26, f26);
        }
        w83.e eVar4 = mVar.f432911d;
        if (eVar4 != null) {
            eVar4.setPivotX(this.f432892f);
        }
        w83.e eVar5 = mVar.f432911d;
        if (eVar5 != null) {
            eVar5.setPivotY(this.f432893g);
        }
        w83.e eVar6 = mVar.f432911d;
        if (eVar6 != null) {
            eVar6.postInvalidate();
        }
    }
}
