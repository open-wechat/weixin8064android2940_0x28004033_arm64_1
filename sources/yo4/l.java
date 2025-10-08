package yo4;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.location.LocationView;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import pp4.u;
import rg0.j1;

/* loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocationView f438233d;

    public l(LocationView locationView) {
        this.f438233d = locationView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/location/LocationView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zF = cv0.c.f((String) j1.u().d().l(274436, null));
        LocationView locationView = this.f438233d;
        if (!zF) {
            boolean zA = u.a((Activity) locationView.getContext(), "android.permission.ACCESS_FINE_LOCATION", 64, "", "");
            m2.j("MicroMsg.LocationView", "summerper checkPermission checkLocation[%b]", Boolean.valueOf(zA));
            if (!zA) {
                ie0.a.h(this, "com/tencent/mm/pluginsdk/location/LocationView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        } else if (!u.d(locationView.getContext(), "android.permission.ACCESS_FINE_LOCATION", true)) {
            if (((Boolean) j1.u().d().m(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                u.i((Activity) locationView.getContext(), "android.permission.ACCESS_FINE_LOCATION", 64);
            } else {
                int i16 = LocationView.f178540y;
                locationView.getClass();
                Intent intent = new Intent();
                intent.putExtra("rawUrl", locationView.getResources().getString(R.string.f48233gh2));
                intent.putExtra("showShare", false);
                intent.putExtra("show_bottom", false);
                intent.putExtra("needRedirect", false);
                intent.putExtra("neverGetA8Key", false);
                intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                oq4.l.j(locationView.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            }
            ie0.a.h(this, "com/tencent/mm/pluginsdk/location/LocationView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        g gVar = locationView.f178556v;
        if (gVar != null) {
            gVar.a();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/location/LocationView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
