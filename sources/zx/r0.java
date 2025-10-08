package zx;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import gf5.m4;
import gf5.n40;
import gf5.u5;
import gf5.x5;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONObject;
import ox.y1;
import wq4.xd0;

/* loaded from: classes7.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f447848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n40 f447849e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f447850f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f447851g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f447852h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y1 f447853i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ JSONObject f447854m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(r3 r3Var, n40 n40Var, t0 t0Var, JSONObject jSONObject, Context context, y1 y1Var, JSONObject jSONObject2, Continuation continuation) {
        super(2, continuation);
        this.f447848d = r3Var;
        this.f447849e = n40Var;
        this.f447850f = t0Var;
        this.f447851g = jSONObject;
        this.f447852h = context;
        this.f447853i = y1Var;
        this.f447854m = jSONObject2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f447848d, this.f447849e, this.f447850f, this.f447851g, this.f447852h, this.f447853i, this.f447854m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r0 r0Var = (r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strEncodeToString;
        m4 m4VarB;
        x5 x5VarB;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f447848d.dismiss();
        n40 n40Var = this.f447849e;
        byte[] bArrInitialProtobufBytes = (n40Var == null || (m4VarB = n40Var.b()) == null || (x5VarB = m4VarB.b()) == null) ? null : x5VarB.initialProtobufBytes();
        JSONObject jSONObject = this.f447851g;
        if (bArrInitialProtobufBytes != null) {
            strEncodeToString = Base64.encodeToString(bArrInitialProtobufBytes, 2);
        } else {
            this.f447850f.getClass();
            x5 x5Var = new x5();
            u5 u5Var = new u5();
            u5Var.f244891d = jSONObject.optString("jumpAppId");
            boolean[] zArr = u5Var.f244904t;
            zArr[1] = true;
            u5Var.f244893f = jSONObject.optString("jumpPath");
            zArr[3] = true;
            u5Var.e(1358);
            u5Var.f244897m = false;
            zArr[7] = true;
            x5Var.f246009e = u5Var;
            x5Var.f246018q[2] = true;
            x5Var.f246012h.add("wxa");
            strEncodeToString = Base64.encodeToString(x5Var.toByteArray(), 2);
            kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        }
        String strOptString = jSONObject.optString("entranceGMsgID");
        int iOptInt = jSONObject.optInt("type", 1);
        m2.j("MicroMsg.ShareTimelineEcsActionHandler", "EcsActionHandler_shareTimeline from env shareType:" + iOptInt + " entranceGMsgID:" + strOptString, null);
        xd0 xd0Var = new xd0();
        xd0Var.f414219e = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        xd0Var.f414220f = jSONObject.optString("productId");
        xd0Var.f414218d = jSONObject.optInt("type", -1);
        xd0Var.f414222h = strOptString;
        xd0Var.f414221g = strEncodeToString;
        xd0Var.f414223i = jSONObject.optString("reportData");
        Intent intent = new Intent();
        JSONObject jSONObject2 = this.f447854m;
        if (iOptInt == 2) {
            String strOptString2 = jSONObject2 != null ? jSONObject2.optString("videoLocalPath") : null;
            String strOptString3 = jSONObject2 != null ? jSONObject2.optString("videoThumbLocalPath") : null;
            intent.putExtra("Ksnsupload_type", 14);
            intent.putExtra("KSightPath", strOptString2);
            intent.putExtra("KSightThumbPath", strOptString3);
            intent.putExtra("KBlockAdd", true);
        } else {
            JSONArray jSONArrayOptJSONArray = jSONObject2 != null ? jSONObject2.optJSONArray("imgLocalPathList") : null;
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                intent.putExtra("sns_kemdia_path", jSONObject2 != null ? jSONObject2.optString("imgLocalPath") : null);
            } else {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i16));
                }
                intent.putExtra("sns_kemdia_path_list", arrayList);
            }
        }
        intent.putExtra("need_result", true);
        intent.putExtra("sns_ecs_share_info", xd0Var.toByteArray());
        intent.putExtra("sns_upload_is_show_dialog", true);
        y1 callback = this.f447853i;
        kotlin.jvm.internal.o.g(callback, "callback");
        Context context = this.f447852h;
        if (context instanceof Activity) {
            ue.h.a(context).f(new bz.l(8229, callback));
            oq4.l.v(context, ".plugin.sns.ui.SnsUploadUI", intent, 8229);
        } else {
            oq4.l.u(context, ".plugin.sns.ui.SnsUploadUI", intent, null);
            callback.c(null);
        }
        return oh5.f0.f319900a;
    }
}
