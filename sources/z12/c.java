package z12;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import kotlin.jvm.internal.o;
import lq1.v;
import tw4.r4;

/* loaded from: classes2.dex */
public final class c implements r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f441031a;

    public c(g gVar) {
        this.f441031a = gVar;
    }

    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        g gVar = this.f441031a;
        AppCompatActivity context = gVar.f441035d;
        o.d(view);
        o.d(menuItem);
        gVar.getClass();
        o.g(context, "context");
        ((kq1.a) ((v) n0.c(v.class))).Wc(view);
        int itemId = menuItem.getItemId();
        if (itemId == 20002) {
            gVar.i(context, view, i16, menuItem);
            return;
        }
        if (itemId == 20003) {
            gVar.k(context, view, i16, menuItem);
        } else if (itemId == 20005) {
            gVar.h(context, view, i16, menuItem);
        } else {
            if (itemId != 20010) {
                return;
            }
            gVar.j(context, view, i16, menuItem);
        }
    }
}
