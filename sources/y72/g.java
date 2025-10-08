package y72;

import android.view.View;
import android.view.ViewGroup;
import wq4.rz3;
import xh0.g0;

/* loaded from: classes9.dex */
public final class g extends n {

    /* renamed from: j, reason: collision with root package name */
    public final View f432726j;

    /* renamed from: k, reason: collision with root package name */
    public final String f432727k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f432728l;

    /* renamed from: m, reason: collision with root package name */
    public final rz3 f432729m;

    /* renamed from: n, reason: collision with root package name */
    public final g0 f432730n;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(up2.a fluentScene, long j16, long j17, ViewGroup parentView, View imageView, String liveUrl, boolean z16, rz3 rz3Var, g0 g0Var) {
        kotlin.jvm.internal.o.g(fluentScene, "fluentScene");
        kotlin.jvm.internal.o.g(parentView, "parentView");
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(liveUrl, "liveUrl");
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        float width2 = imageView.getWidth();
        Float fValueOf = Float.valueOf(imageView.getHeight());
        fValueOf = (fValueOf.floatValue() > 0.0f ? 1 : (fValueOf.floatValue() == 0.0f ? 0 : -1)) > 0 ? fValueOf : null;
        super(fluentScene, j16, j17, parentView, width, height, width2 / (fValueOf != null ? fValueOf.floatValue() : 1.0f), null);
        this.f432726j = imageView;
        this.f432727k = liveUrl;
        this.f432728l = z16;
        this.f432729m = rz3Var;
        this.f432730n = g0Var;
    }
}
