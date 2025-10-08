package yg1;

import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f436586d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ih1.d f436587e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(di5.l lVar, ih1.d dVar) {
        super(1);
        this.f436586d = lVar;
        this.f436587e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        ih1.d dVar = this.f436587e;
        di5.l lVar = this.f436586d;
        if (jSONObject == null) {
            m2.e("AutoBindHelper", "bind result is null, maybe timeout.", null);
            lVar.invoke(Boolean.FALSE);
        } else {
            try {
                String strOptString = jSONObject.optString("bindId", "");
                boolean zA = d.f436588a.a(jSONObject, "bindResult", false);
                kotlin.jvm.internal.o.d(strOptString);
                if ((strOptString.length() == 0) || !zA) {
                    m2.e("AutoBindHelper", "Fail to bind. bindId is " + strOptString + ", isSuccess=" + zA, null);
                    lVar.invoke(Boolean.FALSE);
                } else {
                    zv1.f fVar = new zv1.f();
                    fVar.field_deviceId = jSONObject.getString("deviceId");
                    fVar.field_nickName = jSONObject.getString("deviceName");
                    fVar.field_productType = jSONObject.getInt("deviceType");
                    l3.Fa().replace(fVar);
                    String field_deviceId = fVar.field_deviceId;
                    kotlin.jvm.internal.o.f(field_deviceId, "field_deviceId");
                    dVar.getClass();
                    dVar.f270021a = field_deviceId;
                    String str = fVar.field_nickName;
                    if (str != null) {
                        dVar.f270023c = str;
                    }
                    if (str != null) {
                        dVar.f270024d = str;
                    }
                    dVar.f270022b = ih1.g.f270032d.a(fVar.field_productType);
                    hh1.q.f261632a.a(dVar.f270021a);
                    lVar.invoke(Boolean.TRUE);
                }
            } catch (lf0.f e16) {
                m2.n("AutoBindHelper", e16, "Fail to parse value from json. jsonObj=" + jSONObject, new Object[0]);
                lVar.invoke(Boolean.FALSE);
            }
        }
        return f0.f319900a;
    }
}
