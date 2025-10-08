package zj3;

import ah0.v;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderAutoSeekTPProxy;
import com.tencent.mm.plugin.finder.video.FinderFluentVideoView;
import com.tencent.mm.plugin.vlog.model.i0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import pp2.k4;
import pp2.q6;

/* loaded from: classes9.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f445310a;

    /* renamed from: b, reason: collision with root package name */
    public final String f445311b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f445312c;

    /* renamed from: d, reason: collision with root package name */
    public q2 f445313d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f445314e;

    public m(i0 scene) {
        o.g(scene, "scene");
        this.f445310a = scene;
        this.f445311b = "MusicPickerFinderFeedPlayManager";
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.f445312c = y0.a(((b3) objA).plus(b0.f293133a));
        this.f445314e = oh5.h.a(new h(this));
    }

    public final void a(View view) {
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/manager/MusicPickerFinderFeedPlayManager", "dismissLoading", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/manager/MusicPickerFinderFeedPlayManager", "dismissLoading", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void b(s0 s0Var, boolean z16) {
        ImageView imageView = s0Var != null ? (ImageView) s0Var.n(R.id.thx) : null;
        FrameLayout frameLayout = s0Var != null ? (FrameLayout) s0Var.n(R.id.f42409ti5) : null;
        if (z16) {
            if (frameLayout != null) {
                frameLayout.setAlpha(1.0f);
            }
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            return;
        }
        if (frameLayout != null) {
            frameLayout.setAlpha(0.0f);
        }
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [pp2.k4] */
    public final void c(s0 s0Var) {
        String str = this.f445311b;
        m2.j(str, "[stopPlay]", null);
        b(s0Var, false);
        FrameLayout frameLayout = s0Var != null ? (FrameLayout) s0Var.n(R.id.f42409ti5) : null;
        KeyEvent.Callback callbackFindViewWithTag = frameLayout != null ? frameLayout.findViewWithTag("music_picker_video_view_tag") : null;
        Object obj = callbackFindViewWithTag instanceof k4 ? (k4) callbackFindViewWithTag : 0;
        boolean z16 = obj instanceof q6;
        Object obj2 = z16 ? (q6) obj : null;
        if (obj2 != null) {
            ((FinderAutoSeekTPProxy) obj2).j0("errorToStop");
        }
        View view = obj instanceof View ? obj : null;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (frameLayout != null) {
                frameLayout.removeView(view);
            }
            if (o.b(parent, frameLayout) || parent == null) {
                v.N(str, new g(obj));
            }
        }
        q6 q6Var = z16 ? (q6) obj : null;
        if (q6Var != null) {
            ((FinderFluentVideoView) q6Var).k0();
        }
        a(s0Var != null ? s0Var.n(R.id.rp8) : null);
    }
}
