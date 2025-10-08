package yp;

import android.graphics.Bitmap;
import oh5.f0;

/* loaded from: classes10.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f438247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f438248e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f438249f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z16, Bitmap bitmap, g gVar) {
        super(0);
        this.f438247d = z16;
        this.f438248e = bitmap;
        this.f438249f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap;
        boolean z16 = this.f438247d;
        g gVar = this.f438249f;
        if (!z16 || (bitmap = this.f438248e) == null) {
            q qVar = gVar.f438250c;
            if (qVar != null) {
                qVar.a(-1, gVar.f438266a, null);
            }
        } else {
            q qVar2 = gVar.f438250c;
            if (qVar2 != null) {
                qVar2.a(1, gVar.f438266a, bitmap);
            }
        }
        return f0.f319900a;
    }
}
