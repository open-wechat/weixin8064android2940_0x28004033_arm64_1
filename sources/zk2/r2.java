package zk2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.xw1;
import wq4.zw1;

/* loaded from: classes12.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f445756a;

    /* renamed from: b, reason: collision with root package name */
    public final int f445757b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f445758c;

    /* renamed from: d, reason: collision with root package name */
    public View f445759d;

    /* renamed from: e, reason: collision with root package name */
    public ScrollView f445760e;

    /* renamed from: f, reason: collision with root package name */
    public int f445761f;

    /* renamed from: g, reason: collision with root package name */
    public kotlinx.coroutines.q2 f445762g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f445763h;

    /* renamed from: i, reason: collision with root package name */
    public ViewGroup f445764i;

    /* renamed from: j, reason: collision with root package name */
    public zw1 f445765j;

    /* renamed from: k, reason: collision with root package name */
    public xw1 f445766k;

    public r2(Context context, long j16, int i16, di5.l fetchData) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fetchData, "fetchData");
        this.f445756a = context;
        this.f445757b = i16;
        this.f445758c = fetchData;
        this.f445763h = kotlinx.coroutines.y0.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(zk2.r2 r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.r2.a(zk2.r2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(zk2.r2 r17, wq4.xw1 r18, android.view.View r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.r2.b(zk2.r2, wq4.xw1, android.view.View, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final com.tencent.mm.pluginsdk.ui.span.d0 e(String str, String str2, String str3, String str4) {
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(str + str3 + str4);
        if (!(str3 == null || str3.length() == 0)) {
            int I = wk5.n0.I(d0Var, str3, 0, false, 6, null);
            d0Var.b(new ForegroundColorSpan(Color.parseColor(str2)), I, str3.length() + I, 33);
        }
        return d0Var;
    }

    public final Object c(TextView textView, float f16, float f17, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
        valueAnimatorOfFloat.addUpdateListener(new k2(textView));
        valueAnimatorOfFloat.setDuration(125L);
        valueAnimatorOfFloat.start();
        valueAnimatorOfFloat.addListener(new l2(nVar));
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }

    public final View d() {
        View view = this.f445759d;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(this.f445756a).inflate(R.layout.dsw, (ViewGroup) null, false);
        this.f445759d = viewInflate;
        ScrollView scrollView = (ScrollView) viewInflate.findViewById(R.id.r_1);
        scrollView.setOnTouchListener(n2.f445684d);
        this.f445760e = scrollView;
        this.f445764i = (ViewGroup) viewInflate.findViewById(R.id.s3v);
        viewInflate.addOnAttachStateChangeListener(new o2(this));
        return viewInflate;
    }

    public final void f(zw1 zw1Var) {
        LinkedList list;
        this.f445765j = zw1Var;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this);
        sb6.append(" set data of size ");
        sb6.append((zw1Var == null || (list = zw1Var.getList(1)) == null) ? null : Integer.valueOf(list.size()));
        sb6.append(", pageType = ");
        sb6.append(this.f445757b);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShoppingAutoScrollCommentView", sb6.toString(), null);
        if (zw1Var != null) {
            g();
        }
    }

    public final void g() {
        h();
        View view = this.f445759d;
        boolean z16 = false;
        if (view != null && view.isAttachedToWindow()) {
            z16 = true;
        }
        int i16 = this.f445757b;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveShoppingAutoScrollCommentView", this + " try start scroll when not attached, pageType = " + i16, null);
            return;
        }
        this.f445761f = -1;
        zw1 zw1Var = this.f445765j;
        LinkedList list = zw1Var != null ? zw1Var.getList(1) : null;
        if (list == null) {
            return;
        }
        this.f445762g = kotlinx.coroutines.l.d(this.f445763h, null, null, new m2(this, list, null), 3, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShoppingAutoScrollCommentView", this + " start job " + this.f445762g + ", pageType = " + i16, null);
    }

    public final void h() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShoppingAutoScrollCommentView", this + " cancel job " + this.f445762g + ", source = " + this.f445757b, null);
        kotlinx.coroutines.q2 q2Var = this.f445762g;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
