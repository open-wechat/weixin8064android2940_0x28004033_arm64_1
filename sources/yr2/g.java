package yr2;

import android.graphics.Bitmap;
import android.view.View;
import c75.s0;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class g extends c {

    /* renamed from: h, reason: collision with root package name */
    public final String f438952h;

    /* renamed from: i, reason: collision with root package name */
    public final String f438953i;

    /* renamed from: m, reason: collision with root package name */
    public final Bitmap f438954m;

    /* renamed from: n, reason: collision with root package name */
    public final int f438955n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String id6, String title, String desc, Bitmap bitmap, int i16, long j16) {
        super(id6, j16);
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f438952h = title;
        this.f438953i = desc;
        this.f438954m = bitmap;
        this.f438955n = i16;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 2;
    }

    @Override // yr2.c
    public void k(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    public abstract void r(s0 s0Var, int i16, int i17, boolean z16, List list);
}
