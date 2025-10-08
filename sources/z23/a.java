package z23;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.x20;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.c0;
import l23.e;
import l23.t;
import l23.z;
import org.json.JSONArray;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lz23/a;", "Ll23/e;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/d;", "<init>", "()V", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
@w23.a(name = "batchUpdateWepkg")
/* loaded from: classes.dex */
public final class a<T extends l23.e> extends com.tencent.mm.plugin.magicbrush.jsapi.base.d {

    /* renamed from: h, reason: collision with root package name */
    public final String f441249h = "MBJsApiBatchUpdateWepkg";

    @Override // com.tencent.mm.plugin.magicbrush.jsapi.base.d
    public void c(a0 data) {
        o.g(data, "data");
        String str = this.f441249h;
        m2.j(str, "invokeInMM", null);
        String strOptString = data.optString("pkgIdList");
        if (!x8.K0(strOptString)) {
            try {
                JSONArray jSONArray = new JSONArray(strOptString);
                if (jSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        String strOptString2 = jSONArray.optString(i16);
                        o.d(strOptString2);
                        arrayList.add(strOptString2);
                    }
                    if (!x8.L0(arrayList)) {
                        WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
                        x20 x20Var = wepkgNotifyEvent.f52338g;
                        x20Var.f214538a = 8;
                        x20Var.f214544g = 0;
                        x20Var.f214545h = arrayList;
                        wepkgNotifyEvent.e();
                        a(e());
                        return;
                    }
                }
            } catch (JSONException unused) {
                m2.e(str, "data is not json", null);
                z zVar = t.f295353a;
                c0 c0Var = this.f139311g;
                if (c0Var != null) {
                    a(c0Var.i(zVar));
                    return;
                } else {
                    o.o("mFakeJsApi");
                    throw null;
                }
            }
        }
        a(d(6, "pkgIds is null"));
    }
}
