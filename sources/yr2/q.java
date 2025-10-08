package yr2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import c75.s0;

/* loaded from: classes7.dex */
public final class q extends r {

    /* renamed from: m, reason: collision with root package name */
    public final di5.l f438989m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String id6, String title, String msg, long j16, di5.l lVar) {
        super(id6, title, msg, j16);
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f438989m = lVar;
    }

    @Override // yr2.c
    public Drawable b() {
        return null;
    }

    @Override // yr2.c
    public boolean e() {
        return true;
    }

    @Override // yr2.c
    public boolean f() {
        return false;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // yr2.c
    public void k(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // yr2.c
    public void n(s0 holder, View view, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        di5.l lVar = this.f438989m;
        if (lVar != null) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            lVar.invoke(context);
        }
    }
}
