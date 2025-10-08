package yf3;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import co.a;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class pd implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435832d;

    public pd(ud udVar) {
        this.f435832d = udVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        ud udVar = this.f435832d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            udVar.getClass();
            Intent intent = new Intent();
            intent.putExtra("max_select_count", 1);
            intent.putExtra("show_header_view", false);
            intent.putExtra("query_source_type", 19);
            intent.putExtra("send_btn_string", udVar.getString(R.string.f46412v5));
            intent.addFlags(67108864);
            oq4.l.n(udVar.getActivity(), "gallery", ".ui.GalleryEntryUI", intent, 102);
            return;
        }
        udVar.getClass();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity activity = udVar.getActivity();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(activity, "android.permission.CAMERA", 16, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), udVar.getContext());
        if (zA) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            AppCompatActivity activity2 = udVar.getActivity();
            String strL = vj0.b.L();
            String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
            ((i70.e) oVar).getClass();
            if (com.tencent.mm.pluginsdk.ui.tools.g7.k(activity2, strL, str, 101)) {
                return;
            }
            a.makeText(udVar.getActivity(), udVar.getString(R.string.igw), 1).show();
        }
    }
}
