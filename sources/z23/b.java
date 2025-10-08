package z23;

import com.tencent.mm.plugin.magicbrush.jsapi.downloadtask.MBJsEventDownloadProgressUpdate;
import com.tencent.mm.plugin.magicbrush.jsapi.downloadtask.MBJsEventDownloadStateChange;
import hx.n1;
import java.util.HashMap;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import l23.c0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b implements n1 {

    /* renamed from: a */
    public final /* synthetic */ HashMap f441250a;

    /* renamed from: b */
    public final /* synthetic */ c f441251b;

    /* renamed from: c */
    public final /* synthetic */ f0 f441252c;

    /* renamed from: d */
    public final /* synthetic */ h0 f441253d;

    public b(HashMap map, c cVar, f0 f0Var, h0 h0Var) {
        this.f441250a = map;
        this.f441251b = cVar;
        this.f441252c = f0Var;
        this.f441253d = h0Var;
    }

    @Override // hx.n1
    public void a(float f16, long j16, long j17) {
        lf0.g gVar = new lf0.g();
        gVar.h("progress", Float.valueOf(f16));
        gVar.p("totalBytesWritten", j16);
        gVar.p("totalBytesExpectedToWrite", j17);
        String string = gVar.toString();
        o.f(string, "toString(...)");
        MBJsEventDownloadProgressUpdate mBJsEventDownloadProgressUpdate = new MBJsEventDownloadProgressUpdate();
        mBJsEventDownloadProgressUpdate.f139166e = string;
        this.f441251b.b(mBJsEventDownloadProgressUpdate);
    }

    @Override // hx.n1
    public void b(JSONObject jSONObject) {
        MBJsEventDownloadStateChange mBJsEventDownloadStateChange = new MBJsEventDownloadStateChange();
        mBJsEventDownloadStateChange.f139166e = String.valueOf(jSONObject);
        this.f441251b.b(mBJsEventDownloadStateChange);
    }

    @Override // hx.n1
    public void c(JSONObject jSONObject) {
    }

    @Override // hx.o1
    public void d(int i16, String str) {
        c cVar = this.f441251b;
        if (i16 != 0) {
            this.f441252c.f292775d = i16;
            if (str == null) {
                str = "";
            }
            this.f441253d.f292782d = str;
            cVar.a(cVar.d(i16, str));
            return;
        }
        Long lValueOf = str != null ? Long.valueOf(Long.parseLong(str)) : null;
        HashMap map = this.f441250a;
        map.put("downloadId", lValueOf);
        cVar.getClass();
        o.g(map, "map");
        c0 c0Var = cVar.f139311g;
        if (c0Var != null) {
            cVar.a(c0Var.l(map));
        } else {
            o.o("mFakeJsApi");
            throw null;
        }
    }
}
