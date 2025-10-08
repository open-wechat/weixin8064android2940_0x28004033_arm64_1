package z12;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class a implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f441029d;

    public a(g gVar) {
        this.f441029d = gVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        boolean z16;
        if (g4Var.z()) {
            g gVar = this.f441029d;
            if (gVar.a()) {
                String string = gVar.f441035d.getString(R.string.f46531yh);
                o.f(string, "getString(...)");
                String string2 = gVar.f441035d.getString(R.string.f47933f54);
                o.f(string2, "getString(...)");
                String string3 = gVar.f441035d.getString(R.string.c__);
                o.f(string3, "getString(...)");
                if (gVar.m()) {
                    string = a3.f181960a.getString(R.string.f3u);
                    o.f(string, "getString(...)");
                    string2 = a3.f181960a.getString(R.string.f3v);
                    o.f(string2, "getString(...)");
                    string3 = a3.f181960a.getString(R.string.f47922ns4);
                    o.f(string3, "getString(...)");
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z17 = z16;
                String str = string3;
                g4Var.j(20002, string, R.raw.finder_icons_filled_share, gVar.f441035d.getResources().getColor(R.color.f35342m), z17);
                g4Var.j(20003, string2, R.raw.bottomsheet_icon_moment, 0, z17);
                if (gVar.v()) {
                    g4Var.j(20010, str, R.raw.bottomsheet_icon_fav, 0, z17);
                }
            }
        }
    }
}
