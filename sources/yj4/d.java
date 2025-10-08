package yj4;

import android.graphics.PointF;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: j */
    public static final int f437397j;

    /* renamed from: a */
    public b f437398a;

    /* renamed from: b */
    public final c f437399b;

    /* renamed from: c */
    public boolean f437400c;

    /* renamed from: d */
    public final PointF f437401d = new PointF();

    /* renamed from: e */
    public boolean f437402e;

    /* renamed from: f */
    public boolean f437403f;

    /* renamed from: g */
    public int f437404g;

    /* renamed from: h */
    public int f437405h;

    /* renamed from: i */
    public boolean f437406i;

    static {
        int i16 = e.f437412f;
        f437397j = i16 * i16;
    }

    public d(c cVar) {
        this.f437399b = cVar;
        WindowManager windowManager = (WindowManager) a3.f181960a.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (eo.h.c(26)) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.gravity = 85;
        int i16 = e.f437413g;
        layoutParams.width = i16;
        layoutParams.height = i16;
        layoutParams.x = 0;
        layoutParams.y = 0;
        b bVar = new b(a3.f181960a);
        this.f437398a = bVar;
        try {
            bVar.setVisibility(8);
            windowManager.addView(this.f437398a, layoutParams);
        } catch (Exception e16) {
            m2.e("MicroMsg.BagCancelController", "showCanceller add failed %s", e16);
        }
    }
}
