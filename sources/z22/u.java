package z22;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes3.dex */
public final class u extends bv4.w implements a32.e {

    /* renamed from: d, reason: collision with root package name */
    public static final u f441242d = new u();

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f441243e = new ConcurrentHashMap();

    static {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Application");
        ((Application) context).registerActivityLifecycleCallbacks(new a(b.f441167d));
    }

    public static /* synthetic */ di5.p ya(u uVar, RecyclerView recyclerView, long j16, List list, di5.l lVar, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            lVar = n.f441214d;
        }
        return uVar.sa(recyclerView, j16, list, lVar);
    }

    public final Rect Ba(Intent intent) {
        Rect rect = (Rect) intent.getParcelableExtra("key_intent_source_rect");
        return rect == null ? new Rect() : rect;
    }

    public final float Ca(Rect rect, Rect rect2, boolean z16) {
        float fWidth = (rect2.width() * 1.0f) / rect.width();
        float fHeight = (rect2.height() * 1.0f) / rect.height();
        if (z16) {
            if (fWidth >= fHeight) {
                return fWidth;
            }
        } else if (fWidth <= fHeight) {
            return fWidth;
        }
        return fHeight;
    }

    public final View Fa(Intent intent) {
        WeakReference weakReference;
        p0 p0Var = (p0) f441243e.get(intent.getStringExtra("key_anim_intent_id"));
        if (p0Var == null || (weakReference = p0Var.f441229b) == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    public final float[] Ia(Rect rect, Rect rect2) {
        return new float[]{rect2.exactCenterX() - rect.exactCenterX(), rect2.exactCenterY() - rect.exactCenterY()};
    }

    public final n0 Ka(Context context, Intent intent, ViewGroup viewGroup) {
        View childAt = viewGroup.getChildAt(0);
        kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (ViewGroup) childAt;
        view.setTag(Integer.valueOf(R.id.rl8));
        n0 n0Var = new n0(context);
        viewGroup.removeView(view);
        n0Var.setContentView(view);
        n0Var.setSourceView(Fa(intent));
        n0Var.addView(view);
        viewGroup.addView(n0Var, new FrameLayout.LayoutParams(-1, -1));
        return n0Var;
    }

    public void Ma(Intent intent, View view, long j16) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(view, "view");
        x.e(intent, view, j16, false, false, null, 28, null);
        intent.putExtra("key_intent_enable_enter_anim", false);
        intent.removeExtra("key_intent_animating_flag");
    }

    public void Na(Intent intent, View view, long j16) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(view, "view");
        x.e(intent, view, j16, false, false, null, 28, null);
    }

    public final View aa(Context context, Intent intent) {
        Drawable colorDrawable;
        ImageView imageView = new ImageView(context);
        imageView.setTag("key_anim_source_tag");
        Serializable serializableExtra = intent.getSerializableExtra("key_intent_source_scale_type");
        kotlin.jvm.internal.o.e(serializableExtra, "null cannot be cast to non-null type android.widget.ImageView.ScaleType");
        imageView.setScaleType((ImageView.ScaleType) serializableExtra);
        u uVar = f441242d;
        uVar.getClass();
        p0 p0Var = (p0) f441243e.get(intent.getStringExtra("key_anim_intent_id"));
        if (p0Var == null || (colorDrawable = p0Var.f441228a) == null) {
            colorDrawable = new ColorDrawable(-1);
        }
        imageView.setImageDrawable(colorDrawable);
        Rect rectBa = uVar.Ba(intent);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rectBa.width(), rectBa.height());
        layoutParams.topMargin = rectBa.top;
        layoutParams.leftMargin = rectBa.left;
        imageView.setLayoutParams(layoutParams);
        imageView.setAlpha(0.0f);
        return imageView;
    }

    public final AppBarLayout da(ViewGroup vg6) {
        kotlin.jvm.internal.o.g(vg6, "vg");
        int childCount = vg6.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = vg6.getChildAt(i16);
            kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
            if ((childAt instanceof ViewGroup) && !(childAt instanceof AppBarLayout)) {
                AppBarLayout appBarLayoutDa = f441242d.da((ViewGroup) childAt);
                if (appBarLayoutDa != null) {
                    return appBarLayoutDa;
                }
            } else if (childAt instanceof AppBarLayout) {
                return (AppBarLayout) childAt;
            }
        }
        return null;
    }

    public final long fa(ViewGroup viewGroup) {
        c2 adapter;
        RecyclerView recyclerViewGa = ga(viewGroup);
        RecyclerView.LayoutManager layoutManager = recyclerViewGa != null ? recyclerViewGa.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iW = linearLayoutManager != null ? linearLayoutManager.w() : -1;
        if (iW < 0 || recyclerViewGa == null || (adapter = recyclerViewGa.getAdapter()) == null) {
            return -1L;
        }
        return adapter.getItemId(iW);
    }

    public final RecyclerView ga(ViewGroup vg6) {
        kotlin.jvm.internal.o.g(vg6, "vg");
        int childCount = vg6.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = vg6.getChildAt(i16);
            kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
            if ((childAt instanceof ViewGroup) && !(childAt instanceof RecyclerView)) {
                RecyclerView recyclerViewGa = f441242d.ga((ViewGroup) childAt);
                if (recyclerViewGa != null) {
                    return recyclerViewGa;
                }
            } else if (childAt instanceof RecyclerView) {
                return (RecyclerView) childAt;
            }
        }
        return null;
    }

    public final void ma(View view, Intent intent) {
        int intExtra = intent.getIntExtra("key_intent_content_view_height", 0);
        if (intExtra > 0) {
            int height = intExtra - view.getHeight();
            Rect rect = (Rect) intent.getParcelableExtra("key_intent_source_rect");
            if (rect == null) {
                rect = new Rect();
            }
            rect.offset(0, -height);
            m2.j("ActivityToggleAnimator", "[fixAnimSourceRectRect] offset=" + height + " sourceHeight=" + intExtra + " currentHeight=" + view.getHeight() + " rect=" + rect, null);
            intent.putExtra("key_intent_source_rect", rect);
        }
    }

    public final di5.p sa(RecyclerView recyclerView, long j16, List dataList, di5.l callback) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(callback, "callback");
        return new t(callback, dataList, recyclerView, j16);
    }
}
