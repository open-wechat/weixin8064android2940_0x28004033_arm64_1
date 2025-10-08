package z23;

import com.tencent.mm.plugin.magicbrush.jsapi.downloadtask.MBJsEventDownloadProgressUpdate;
import com.tencent.mm.plugin.magicbrush.jsapi.downloadtask.MBJsEventDownloadStateChange;
import hx.n1;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.c0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j implements n1 {

    /* renamed from: a */
    public final /* synthetic */ k f441261a;

    public j(k kVar) {
        this.f441261a = kVar;
    }

    @Override // hx.n1
    public void a(float f16, long j16, long j17) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("progress", Float.valueOf(f16));
        jSONObject.put("totalBytesWritten", j16);
        jSONObject.put("totalBytesExpectedToWrite", j17);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        MBJsEventDownloadProgressUpdate mBJsEventDownloadProgressUpdate = new MBJsEventDownloadProgressUpdate();
        mBJsEventDownloadProgressUpdate.f139166e = string;
        this.f441261a.b(mBJsEventDownloadProgressUpdate);
    }

    @Override // hx.n1
    public void b(JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString("state", "") : null;
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        MBJsEventDownloadStateChange mBJsEventDownloadStateChange = new MBJsEventDownloadStateChange();
        mBJsEventDownloadStateChange.f139166e = String.valueOf(jSONObject);
        this.f441261a.b(mBJsEventDownloadStateChange);
    }

    @Override // hx.n1
    public void c(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys;
        a0 a0Var = new a0();
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                a0Var.put(next, jSONObject.get(next));
            }
        }
        k kVar = this.f441261a;
        kVar.getClass();
        c0 c0Var = kVar.f139311g;
        if (c0Var == null) {
            o.o("mFakeJsApi");
            throw null;
        }
        c0Var.m(a0Var);
        kVar.a(a0Var);
    }

    @Override // hx.o1
    public void d(int i16, String str) {
        k kVar = this.f441261a;
        kVar.f441262h = i16;
        if (str == null) {
            str = "";
        }
        kVar.getClass();
        kVar.f441263i = str;
        kVar.a(kVar.d(kVar.f441262h, kVar.f441263i));
    }
}
