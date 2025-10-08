package y83;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class m extends w83.a {

    /* renamed from: a, reason: collision with root package name */
    public s83.c f432908a;

    /* renamed from: b, reason: collision with root package name */
    public b93.e f432909b;

    /* renamed from: c, reason: collision with root package name */
    public w83.d f432910c;

    /* renamed from: d, reason: collision with root package name */
    public w83.e f432911d;

    /* renamed from: e, reason: collision with root package name */
    public c93.d f432912e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f432913f;

    /* renamed from: g, reason: collision with root package name */
    public long f432914g = -1;

    /* renamed from: h, reason: collision with root package name */
    public boolean f432915h = true;

    @Override // w83.a
    public void a(int i16) {
        b(i16, true);
    }

    public final void b(int i16, boolean z16) {
        if (c().c()) {
            if (((s83.i) c()) instanceof fa1.e) {
                c().f(null);
            }
            x3.h(new g(this, i16, z16));
        } else {
            c93.d dVar = this.f432912e;
            if (dVar == null || dVar == null) {
                return;
            }
            dVar.f(i16);
        }
    }

    public final s83.c c() {
        s83.c cVar = this.f432908a;
        if (cVar != null) {
            return cVar;
        }
        o.o("pageAdapter");
        throw null;
    }

    public void d(s83.c pageAdapter, b93.e multiTaskHelper, c93.d dVar) throws Resources.NotFoundException {
        Resources resources;
        DisplayMetrics displayMetrics;
        o.g(pageAdapter, "pageAdapter");
        o.g(multiTaskHelper, "multiTaskHelper");
        this.f432908a = pageAdapter;
        this.f432909b = multiTaskHelper;
        this.f432912e = dVar;
        c().h(new l(this, multiTaskHelper));
        Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(c().getActivity(), R.anim.f34669cg);
        ViewGroup viewGroupA = c().a();
        if (viewGroupA != null) {
            f fVar = new f(this);
            o.d(interpolatorLoadInterpolator);
            Context context = viewGroupA.getContext();
            o.f(context, "getContext(...)");
            this.f432910c = new w83.d(context, viewGroupA, fVar, interpolatorLoadInterpolator, null);
        }
        w83.d dVar2 = this.f432910c;
        if (dVar2 != null) {
            dVar2.f389829p = 1;
        }
        Activity activity = c().getActivity();
        float fG = (activity == null || (resources = activity.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? is4.a.g(c().getActivity()) : displayMetrics.density;
        float f16 = 100 * fG;
        float f17 = 300 * fG;
        w83.d dVar3 = this.f432910c;
        if (dVar3 != null) {
            dVar3.f389827n = f16;
        }
        if (dVar3 == null) {
            return;
        }
        dVar3.f389826m = f17;
    }

    public final void e() {
        w83.e eVar = this.f432911d;
        if (eVar != null) {
            eVar.setTranslationX(0.0f);
        }
        w83.e eVar2 = this.f432911d;
        if (eVar2 != null) {
            eVar2.setTranslationY(0.0f);
        }
        w83.e eVar3 = this.f432911d;
        if (eVar3 != null) {
            eVar3.setScaleX(1.0f);
        }
        w83.e eVar4 = this.f432911d;
        if (eVar4 == null) {
            return;
        }
        eVar4.setScaleY(1.0f);
    }
}
