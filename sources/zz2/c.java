package zz2;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.m;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c extends kh4.f {

    /* renamed from: g, reason: collision with root package name */
    public final long f448454g;

    /* renamed from: h, reason: collision with root package name */
    public final WeakReference f448455h;

    public c(d dVar, m mVar, d dVar2) {
        super(mVar);
        this.f448454g = 0L;
        this.f448454g = dVar2.f448457b;
        this.f448455h = new WeakReference(dVar2);
    }

    @Override // kh4.f, com.tencent.mm.plugin.webview.stub.z0
    public void b(Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtra("result_data", bundle);
        LiteAppCenter.closeWindow(this.f448454g, intent);
    }

    @Override // kh4.f, com.tencent.mm.plugin.webview.stub.z0
    public boolean callback(int i16, Bundle bundle) throws JSONException {
        if (i16 != 121003) {
            return true;
        }
        WeakReference weakReference = this.f448455h;
        long j16 = ((d) weakReference.get()).f448457b;
        long j17 = ((d) weakReference.get()).f448458c;
        int i17 = bundle != null ? bundle.getInt("key_image_pos", -1) : -1;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(oa.b.INDEX, i17);
        } catch (JSONException e16) {
            m2.s("LiteAppJsApiBridgeWebViewHandler", "json exception: " + e16, null);
        }
        LiteAppCenter.publishGlobalEvent(j16, j17, "onImagePreviewChanged", jSONObject);
        return true;
    }

    @Override // kh4.f, com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        return "liteapp://";
    }
}
