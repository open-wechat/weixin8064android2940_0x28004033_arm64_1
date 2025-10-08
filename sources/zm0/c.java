package zm0;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class c implements com.tencent.mm.hardcoder.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f446269a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f446270b;

    public c(g gVar, di5.a aVar) {
        this.f446269a = gVar;
        this.f446270b = aVar;
    }

    @Override // com.tencent.mm.hardcoder.a
    public final void onGetParameters(int i16, JSONObject jSONObject) {
        if (i16 == 2) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("CameraRequestTags");
            g gVar = this.f446269a;
            gVar.f446279d = jSONArrayOptJSONArray;
            gVar.f446280e = jSONObject.optJSONArray("CameraResultTags");
            gVar.f446281f = jSONObject.optJSONArray("CaptureSessionType");
            this.f446270b.invoke();
        }
    }
}
