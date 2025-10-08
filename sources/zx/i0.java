package zx;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCUserInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import org.json.JSONException;
import org.json.JSONObject;
import ox.y1;

/* loaded from: classes.dex */
public final class i0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f447831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f447832e;

    public i0(Context context, y1 y1Var) {
        this.f447831d = context;
        this.f447832e = y1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        SelectContactEcsActionHandler$IPCUserInfo selectContactEcsActionHandler$IPCUserInfo = (SelectContactEcsActionHandler$IPCUserInfo) obj;
        boolean zK0 = x8.K0(selectContactEcsActionHandler$IPCUserInfo.f62201h);
        y1 y1Var = this.f447832e;
        if (!zK0) {
            r1 r1Var = new r1(a3.f181960a);
            r1Var.g(selectContactEcsActionHandler$IPCUserInfo.f62201h);
            r1Var.n(this.f447831d.getResources().getString(R.string.f48130fz1));
            r1Var.l(h0.f447830a);
            r1Var.o();
            y1Var.onCancel();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String str = selectContactEcsActionHandler$IPCUserInfo.f62197d;
        if (str == null) {
            str = "";
        }
        jSONObject.put("displayName", str);
        String str2 = selectContactEcsActionHandler$IPCUserInfo.f62198e;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("headImgUrl", str2);
        Object obj2 = selectContactEcsActionHandler$IPCUserInfo.f62199f;
        if (obj2 == null) {
            obj2 = "";
        }
        jSONObject.put("recipientType", obj2);
        Integer num = selectContactEcsActionHandler$IPCUserInfo.f62200g;
        jSONObject.put("chatRoomMemberNum", num != null ? num : "");
        y1Var.c(jSONObject);
    }
}
