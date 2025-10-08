package yc2;

import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageInStruct;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f434699a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderBroadcastPageInStruct f434700b;

    /* renamed from: c, reason: collision with root package name */
    public long f434701c;

    /* renamed from: d, reason: collision with root package name */
    public JSONObject f434702d;

    public y0(String hashCode, String pagId, String commentScene, String contextId, JSONObject jSONObject) {
        String string;
        kotlin.jvm.internal.o.g(hashCode, "hashCode");
        kotlin.jvm.internal.o.g(pagId, "pagId");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        this.f434699a = hashCode;
        FinderBroadcastPageInStruct finderBroadcastPageInStruct = new FinderBroadcastPageInStruct();
        finderBroadcastPageInStruct.r(pagId);
        finderBroadcastPageInStruct.p(commentScene);
        finderBroadcastPageInStruct.q(contextId);
        finderBroadcastPageInStruct.s((jSONObject == null || (string = jSONObject.toString()) == null) ? "" : wk5.i0.r(string, ",", ";", false));
        this.f434700b = finderBroadcastPageInStruct;
    }

    public String toString() {
        return "hashCode:" + this.f434699a + ", exposeTime:" + this.f434701c + ", pageInStruct:" + this.f434700b.n();
    }

    public y0(String hashCode, FinderBroadcastPageInStruct struct) {
        kotlin.jvm.internal.o.g(hashCode, "hashCode");
        kotlin.jvm.internal.o.g(struct, "struct");
        this.f434699a = hashCode;
        this.f434700b = struct;
    }
}
