package z23;

import com.tencent.mm.plugin.magicbrush.jsapi.downloadtask.MBJsEventDownloadProgressUpdate;
import com.tencent.mm.plugin.magicbrush.jsapi.downloadtask.MBJsEventDownloadStateChange;
import hx.n1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l implements n1 {

    /* renamed from: a */
    public final /* synthetic */ m f441264a;

    /* renamed from: b */
    public final /* synthetic */ f0 f441265b;

    /* renamed from: c */
    public final /* synthetic */ h0 f441266c;

    public l(m mVar, f0 f0Var, h0 h0Var) {
        this.f441264a = mVar;
        this.f441265b = f0Var;
        this.f441266c = h0Var;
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
        this.f441264a.b(mBJsEventDownloadProgressUpdate);
    }

    @Override // hx.n1
    public void b(JSONObject jSONObject) {
        MBJsEventDownloadStateChange mBJsEventDownloadStateChange = new MBJsEventDownloadStateChange();
        mBJsEventDownloadStateChange.f139166e = String.valueOf(jSONObject);
        this.f441264a.b(mBJsEventDownloadStateChange);
    }

    @Override // hx.n1
    public void c(JSONObject jSONObject) {
    }

    @Override // hx.o1
    public void d(int i16, String str) {
        m mVar = this.f441264a;
        if (i16 == 0) {
            mVar.a(mVar.e());
            return;
        }
        this.f441265b.f292775d = i16;
        if (str == null) {
            str = "";
        }
        this.f441266c.f292782d = str;
        mVar.a(mVar.d(i16, str));
    }
}
