package zx;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCSingleUserInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import org.json.JSONException;
import org.json.JSONObject;
import ox.y1;

/* loaded from: classes.dex */
public final class l0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f447839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f447840e;

    public l0(Context context, y1 y1Var) {
        this.f447839d = context;
        this.f447840e = y1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        SelectContactEcsActionHandler$IPCSingleUserInfo selectContactEcsActionHandler$IPCSingleUserInfo = (SelectContactEcsActionHandler$IPCSingleUserInfo) obj;
        boolean zK0 = x8.K0(selectContactEcsActionHandler$IPCSingleUserInfo.f62196f);
        y1 y1Var = this.f447840e;
        if (!zK0) {
            r1 r1Var = new r1(a3.f181960a);
            r1Var.g(selectContactEcsActionHandler$IPCSingleUserInfo.f62196f);
            r1Var.n(this.f447839d.getResources().getString(R.string.f48130fz1));
            r1Var.l(k0.f447837a);
            r1Var.o();
            y1Var.onCancel();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String str = selectContactEcsActionHandler$IPCSingleUserInfo.f62194d;
        if (str == null) {
            str = "";
        }
        jSONObject.put("displayName", str);
        String str2 = selectContactEcsActionHandler$IPCSingleUserInfo.f62195e;
        jSONObject.put("headImgUrl", str2 != null ? str2 : "");
        int i16 = uy.e.f376846a;
        jSONObject.put("selectType", 2);
        y1Var.c(jSONObject);
    }
}
