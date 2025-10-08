package zj2;

import android.os.Looper;
import android.os.Vibrator;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class f implements View.OnTouchListener {

    /* renamed from: d */
    public final WeakReference f445228d;

    /* renamed from: e */
    public final q3 f445229e;

    /* renamed from: f */
    public final Vibrator f445230f;

    /* renamed from: g */
    public final Runnable f445231g;

    /* renamed from: h */
    public float f445232h;

    /* renamed from: i */
    public float f445233i;

    public f(WeakReference controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f445228d = controller;
        this.f445229e = new q3(Looper.getMainLooper());
        Object systemService = a3.f181960a.getSystemService("vibrator");
        this.f445230f = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        this.f445231g = new e(this);
    }

    public final boolean a() {
        h hVar = (h) this.f445228d.get();
        return hVar != null && hVar.f445242s;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0081  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zj2.f.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
