package zb2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f443354a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final c f443355b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f443356c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f443357d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f443358e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final b f443359f = new b();

    /* renamed from: g, reason: collision with root package name */
    public static final Runnable f443360g = d.f443350d;

    /* renamed from: h, reason: collision with root package name */
    public static WeakReference f443361h;

    public final void a(long j16) {
        m2.j("Finder.LinkMicTimeoutTimer", "startRandomMatchTimer delay:" + j16, null);
        x3.i(f443360g, j16);
    }

    public final void b(String str) {
        m2.j("Finder.LinkMicTimeoutTimer", "stopAcceptMicNewAnchorPkTimer userName:" + str, null);
        if (str != null) {
            x3.l((Runnable) f443357d.get(str));
        }
    }

    public final void c(String str) {
        m2.j("Finder.LinkMicTimeoutTimer", "stopAcceptMicTimer micId:" + str, null);
        if (str != null) {
            x3.l((Runnable) f443358e.get(str));
        }
    }

    public final void d(String str) {
        m2.j("Finder.LinkMicTimeoutTimer", "stopApplyMicNewAnchorPkTimer userName:" + str, null);
        if (str != null) {
            HashMap map = f443356c;
            x3.l((Runnable) map.get(str));
        }
    }

    public final void e() {
        m2.j("Finder.LinkMicTimeoutTimer", "stopApplyMicTimer", null);
        x3.l(f443355b);
    }

    public final void f() {
        m2.j("Finder.LinkMicTimeoutTimer", "stopRandomMatchTimer", null);
        x3.l(f443360g);
    }
}
