package y62;

import android.graphics.Bitmap;
import wq4.hp1;

/* loaded from: classes.dex */
public final class y0 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us4.n f432204a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f432205b;

    public y0(us4.n nVar, String str) {
        this.f432204a = nVar;
        this.f432205b = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        hp1 hp1Var = new hp1();
        hp1Var.set(0, this.f432205b);
        hp1Var.set(2, 0);
        hp1Var.set(3, Float.valueOf(bitmap.getWidth()));
        hp1Var.set(4, Float.valueOf(bitmap.getHeight()));
        hp1Var.set(5, 2);
        this.f432204a.a(hp1Var);
    }
}
