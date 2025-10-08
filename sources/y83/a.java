package y83;

import android.graphics.Rect;

/* loaded from: classes9.dex */
public final class a implements gw4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f432865a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f432866b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f432867c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f432868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f432869e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w83.e f432870f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f432871g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f432872h;

    public a(float f16, int i16, int i17, float f17, Rect rect, w83.e eVar, int i18, int i19) {
        this.f432865a = f16;
        this.f432866b = i16;
        this.f432867c = i17;
        this.f432868d = f17;
        this.f432869e = rect;
        this.f432870f = eVar;
        this.f432871g = i18;
        this.f432872h = i19;
    }

    @Override // gw4.a
    public final void a(float f16) {
        float f17 = 1;
        float f18 = this.f432865a;
        float f19 = f18 + ((f17 - f18) * f16);
        float f26 = this.f432866b;
        int i16 = this.f432867c;
        float f27 = this.f432868d;
        float fHeight = (((i16 * f27) - this.f432869e.height()) / 2) * f19 * (f17 / f27);
        float f28 = i16 - fHeight;
        float f29 = this.f432871g;
        w83.e eVar = this.f432870f;
        eVar.setPivotX(f29);
        eVar.setPivotY(this.f432872h);
        eVar.setMaskAlpha((int) (255 * f19));
        eVar.a(0.0f, fHeight, f26, f28);
        int i17 = w83.e.f389837u;
        float f36 = (w83.e.f389837u * f19) / f27;
        this.f432870f.b(f36, f36, f36, f36, f36, f36, f36, f36);
        eVar.postInvalidate();
    }
}
