package yh4;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class h extends b {

    /* renamed from: c, reason: collision with root package name */
    public final o f436971c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f436972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(JSONObject data) {
        super(data);
        kotlin.jvm.internal.o.g(data, "data");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("box");
        jSONObjectOptJSONObject = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        this.f436971c = new o((float) jSONObjectOptJSONObject.optDouble("x1", 0.0d), (float) jSONObjectOptJSONObject.optDouble("y1", 0.0d), (float) jSONObjectOptJSONObject.optDouble("x2", 0.0d), (float) jSONObjectOptJSONObject.optDouble("y2", 0.0d));
        this.f436972d = data.optBoolean("changeHeight", false);
    }
}
