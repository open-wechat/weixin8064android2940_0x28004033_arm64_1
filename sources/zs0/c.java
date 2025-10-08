package zs0;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.autogen.mmdata.rpt.MaasTemplateResReportStruct;
import com.tencent.mm.mj_template.template_res.MaasTemplateResMgr$resEventListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import dl.s2;
import gl.n9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.g0;
import ph5.n0;
import rd5.t0;
import rw.r;
import wk5.i0;
import zs0.c;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: g, reason: collision with root package name */
    public static final c f447277g = new c(106, q7.b("MaasWarmUpRes") + "/album");

    /* renamed from: h, reason: collision with root package name */
    public static final c f447278h = new c(107, q7.b("MaasWarmUpRes") + "/camera");

    /* renamed from: a, reason: collision with root package name */
    public final int f447279a;

    /* renamed from: b, reason: collision with root package name */
    public final String f447280b;

    /* renamed from: c, reason: collision with root package name */
    public final String f447281c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f447282d;

    /* renamed from: e, reason: collision with root package name */
    public final d f447283e;

    /* renamed from: f, reason: collision with root package name */
    public final MaasTemplateResMgr$resEventListener$1 f447284f;

    /* JADX WARN: Type inference failed for: r3v5, types: [com.tencent.mm.mj_template.template_res.MaasTemplateResMgr$resEventListener$1] */
    public c(int i16, String resRootDir) {
        o.g(resRootDir, "resRootDir");
        this.f447279a = i16;
        this.f447280b = resRootDir;
        this.f447281c = "MicroMsg.MaasTemplateResMgr_" + i16;
        this.f447282d = new Object();
        this.f447283e = new d(i16);
        final b0 b0Var = b0.f50648d;
        this.f447284f = new IListener<CheckResUpdateCacheFileEvent>(b0Var) { // from class: com.tencent.mm.mj_template.template_res.MaasTemplateResMgr$resEventListener$1
            {
                this.__eventId = 905296653;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
                o.g(event, "event");
                s2 s2Var = event.f51400g;
                int i17 = s2Var.f214046a;
                c cVar = this.f66248d;
                if (i17 != cVar.f447279a) {
                    return false;
                }
                int i18 = s2Var.f214047b;
                String str = s2Var.f214048c;
                boolean z16 = s2Var.f214050e;
                String str2 = cVar.f447281c;
                m2.j(str2, "get res " + i18 + ", " + str + ", " + z16, null);
                if (str == null) {
                    m2.s(str2, "get res path is null", null);
                    return false;
                }
                if (!z16 || !cVar.g(i18, str)) {
                    return false;
                }
                cVar.a();
                return false;
            }
        };
    }

    public final void a() {
        synchronized (this.f447282d) {
            d dVar = this.f447283e;
            dVar.getClass();
            r4 r4VarH = r4.H("maas_template_res");
            o.f(r4VarH, "getMMKV(...)");
            long j16 = r4VarH.getLong(dVar.f447285a, 0L);
            r4 r4VarH2 = r4.H("maas_template_res");
            o.f(r4VarH2, "getMMKV(...)");
            boolean z16 = r4VarH2.getLong(dVar.f447286b, 0L) < j16;
            Iterable iterableT = w6.t(d(), false);
            boolean z17 = (iterableT != null ? n0.N(iterableT) : 0) <= 0;
            m2.j(this.f447281c, "checkMergeRes: update:" + z16 + ", empty:" + z17, null);
            if (z16 || z17) {
                ArrayList arrayList = new ArrayList();
                Iterable iterableT2 = w6.t(c(), false);
                if (iterableT2 != null) {
                    Iterator it = iterableT2.iterator();
                    while (it.hasNext()) {
                        int iO = x8.O(((x1) it.next()).f199918b, -1);
                        if (iO >= 0) {
                            arrayList.add(Integer.valueOf(iO));
                        }
                    }
                }
                g0.s(arrayList);
                m2.j(this.f447281c, "checkMergeRes: merge res " + arrayList, null);
                if (!arrayList.isEmpty()) {
                    f(arrayList);
                }
            }
        }
    }

    public final boolean b() {
        MaasTemplateResReportStruct maasTemplateResReportStruct = new MaasTemplateResReportStruct();
        int i16 = this.f447279a;
        maasTemplateResReportStruct.f56148d = i16;
        LinkedList linkedList = new LinkedList();
        List<n9> listDa = ((qw.a) ((r) bv4.n0.c(r.class))).da(i16);
        if (listDa != null) {
            for (n9 n9Var : listDa) {
                a aVar = new a();
                aVar.f447274a = n9Var.field_subType;
                aVar.f447275b = x8.O(n9Var.field_fileVersion, 0);
                linkedList.add(aVar);
            }
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            jSONArray.put(((a) it.next()).b());
        }
        jSONObject.put("list", jSONArray);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        maasTemplateResReportStruct.f56149e = maasTemplateResReportStruct.b("SubTypeList", i0.s(string, ',', ';', false, 4, null), true);
        maasTemplateResReportStruct.k();
        m2.j(this.f447281c, "checkRes: " + maasTemplateResReportStruct.n(), null);
        Iterable iterableT = w6.t(d(), false);
        return !((iterableT != null ? n0.N(iterableT) : 0) <= 0);
    }

    public final String c() {
        String str = this.f447280b + "/list";
        w6.v(str);
        return str;
    }

    public final String d() {
        String str = this.f447280b + "/result";
        w6.v(str);
        return str;
    }

    public final void e() {
        m2.j(this.f447281c, "init: ", null);
        List listDa = ((qw.a) ((r) bv4.n0.c(r.class))).da(this.f447279a);
        if (listDa != null) {
            Iterator it = listDa.iterator();
            while (it.hasNext()) {
                int i16 = ((n9) it.next()).field_subType;
                if (!w6.k(c() + '/' + i16)) {
                    String strFa = ((qw.a) ((r) bv4.n0.c(r.class))).fa(this.f447279a, i16);
                    m2.j(this.f447281c, "init: get cached file " + i16 + ", " + strFa, null);
                    if (strFa != null) {
                        g(i16, strFa);
                    }
                }
                ((qw.a) ((r) bv4.n0.c(r.class))).sa(this.f447279a, i16, -1);
            }
        }
        alive();
        ((t0) t0.f344539d).j(new b(this), 5000L);
        a();
    }

    public final void f(List list) {
        d dVar = this.f447283e;
        dVar.getClass();
        r4 r4VarH = r4.H("maas_template_res");
        o.f(r4VarH, "getMMKV(...)");
        r4VarH.putLong(dVar.f447286b, System.currentTimeMillis());
        String strD = d();
        w6.f(strD);
        w6.v(strD);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            m2.j(this.f447281c, "mergeRes: copy " + iIntValue, null);
            w6.b(c() + '/' + iIntValue, strD);
        }
    }

    public final boolean g(int i16, String str) {
        synchronized (this.f447282d) {
            if (str == null) {
                return false;
            }
            String str2 = this.f447280b + "/temp";
            w6.v(str2);
            String str3 = c() + '/' + i16;
            w6.f(str2);
            w6.v(str2);
            int iR = w6.R(str, str2);
            if (iR != 0) {
                m2.s(this.f447281c, "unzipRes: unzip fail " + iR, null);
                return false;
            }
            w6.f(str3);
            w6.w(str2, str3);
            d dVar = this.f447283e;
            dVar.getClass();
            r4 r4VarH = r4.H("maas_template_res");
            o.f(r4VarH, "getMMKV(...)");
            r4VarH.putLong(dVar.f447285a, System.currentTimeMillis());
            return true;
        }
    }
}
