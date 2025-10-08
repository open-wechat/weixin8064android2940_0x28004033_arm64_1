package yq;

import android.content.Context;
import android.util.SparseIntArray;

/* loaded from: classes9.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f438417a = 0;

    static {
        new SparseIntArray();
    }

    public static int a(Context context, int i16) {
        if (context != null || (context = gc.c.f237189b) != null) {
            return Math.round(context.getResources().getDisplayMetrics().density * i16);
        }
        kotlin.jvm.internal.o.o("appContext");
        throw null;
    }
}
