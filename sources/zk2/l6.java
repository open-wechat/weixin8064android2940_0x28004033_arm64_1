package zk2;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lzk2/l6;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
public final class l6 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        IPCString iPCString = (IPCString) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        if (iPCString == null || x8.K0(iPCString.f64406d)) {
            callback.a(null);
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("FinderProductAutoScrollWidget", "fetch data with params:" + iPCString.f64406d, null);
            JSONObject jSONObject = new JSONObject(iPCString.f64406d);
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new k6(jSONObject.optLong("productId"), jSONObject.optLong("liveId"), jSONObject.optLong("objectId"), jSONObject.optString("anchorUsername"), jSONObject.optInt("reqScene"), jSONObject.optBoolean("isFirstReq"), callback, null), 3, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderProductAutoScrollWidget", th6, "FetchDataTask parse data failed", new Object[0]);
            callback.a(null);
        }
    }
}
