package yp4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes7.dex */
public abstract class b implements a {

    /* renamed from: f, reason: collision with root package name */
    public View f438411f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f438412g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearLayout f438413h;

    /* renamed from: d, reason: collision with root package name */
    public boolean f438409d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f438410e = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f438414i = false;

    public b(Context context) {
        this.f438412g = null;
        this.f438412g = new WeakReference(context);
        this.f438413h = new LinearLayout(context);
    }

    public abstract void a();

    public abstract int c();

    public int d() {
        return 0;
    }

    public void e() {
        l(8);
    }

    public View f(Context context, int i16, ViewGroup viewGroup) {
        if (i16 <= 0) {
            return null;
        }
        return View.inflate(context, i16, viewGroup);
    }

    public final void g() {
        LinearLayout linearLayout;
        if (this.f438414i) {
            return;
        }
        if (this.f438411f == null && (linearLayout = this.f438413h) != null) {
            ViewGroup viewGroup = (ViewGroup) f(linearLayout.getContext(), c(), linearLayout);
            this.f438411f = viewGroup != null ? viewGroup.getChildAt(0) : null;
        }
        i(this.f438411f);
        this.f438414i = true;
    }

    public final boolean h() {
        View childAt;
        View view = this.f438411f;
        return (view == null || (childAt = ((ViewGroup) view).getChildAt(0)) == null || childAt.getVisibility() != 0) ? false : true;
    }

    public abstract void i(View view);

    public boolean j() {
        View view = this.f438411f;
        return view != null && view.getVisibility() == 0;
    }

    public void k() {
    }

    public void l(int i16) {
        View view = this.f438411f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/banner/BaseBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/banner/BaseBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LinearLayout linearLayout = this.f438413h;
        if (linearLayout != null) {
            linearLayout.setVisibility(i16);
        }
    }
}
