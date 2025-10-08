package zk2;

import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lzk2/i2;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes2.dex */
public final class i2 implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public final String f445556d = "FinderLiveShoppingAutoScrollCommentView";

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        IPCString data = (IPCString) obj;
        kotlin.jvm.internal.o.g(data, "data");
        JSONObject jSONObject = new JSONObject(data.f64406d);
        long jOptLong = jSONObject.optLong("productId", 0L);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("json");
        com.tencent.mm.sdk.platformtools.m2.j(this.f445556d, "report appbrand process " + jSONObjectOptJSONObject, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Zb((yc2.p0) mVarC, yc2.u3.Q, null, ah0.v.t(jOptLong), null, null, null, 0, 0L, jSONObjectOptJSONObject, null, null, null, false, null, 16120, null);
    }
}
