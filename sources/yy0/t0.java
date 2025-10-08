package yy0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m6;

/* loaded from: classes10.dex */
public class t0 implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f440487d = null;

    /* renamed from: e, reason: collision with root package name */
    public final o0 f440488e;

    public t0(o0 o0Var) {
        if (!w0.b(o0Var)) {
            throw new IllegalArgumentException("from sdcard, picture strategy here must be validity");
        }
        this.f440488e = o0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        o0 o0Var = this.f440488e;
        Bitmap bitmapB = v0.b(o0Var.l());
        this.f440487d = bitmapB;
        if (bitmapB != null) {
            this.f440487d = v0.INSTANCE.g(o0Var, bitmapB);
        }
        o0Var.h();
        o0Var.l();
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        Bitmap bitmap = this.f440487d;
        o0 o0Var = this.f440488e;
        if (bitmap != null) {
            v0.a(v0.INSTANCE, o0Var.h(), o0Var.d(), this.f440487d);
            this.f440487d = null;
            return false;
        }
        o0Var.h();
        v0 v0Var = v0.INSTANCE;
        m6 m6Var = v0Var.f440503f;
        if (m6Var == null || m6Var.b()) {
            v0Var.f440503f = new m6(1, "readerapp-pic-logic-download", 3);
        }
        v0Var.f440503f.a(new s0(o0Var));
        return false;
    }
}
