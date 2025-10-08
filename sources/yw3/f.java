package yw3;

import android.util.SparseArray;
import com.tencent.mm.memory.r;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.model.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.net.URL;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import pw3.x0;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class f extends x2 {

    /* renamed from: k, reason: collision with root package name */
    public static final HashSet f440127k = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public final e f440128c;

    /* renamed from: f, reason: collision with root package name */
    public final a f440131f;

    /* renamed from: g, reason: collision with root package name */
    public final q84 f440132g;

    /* renamed from: d, reason: collision with root package name */
    public r f440129d = null;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f440130e = new SparseArray();

    /* renamed from: h, reason: collision with root package name */
    public int f440133h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f440134i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f440135j = "";

    public f(e eVar, a aVar) {
        this.f440131f = null;
        this.f440132g = null;
        this.f440128c = eVar;
        this.f440131f = aVar;
        if (aVar == null) {
            return;
        }
        this.f440132g = aVar.f440084a;
        f440127k.add(aVar.f());
        aVar.i();
    }

    public static /* synthetic */ HashSet g() {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        HashSet hashSet = f440127k;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        return hashSet;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public /* bridge */ /* synthetic */ Object a(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        Integer numK = k((String[]) objArr);
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        return numK;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        ExecutorService executorServicePa = l4.Pa();
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        return executorServicePa;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public /* bridge */ /* synthetic */ void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        p((Integer) obj);
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
    }

    public abstract String h(String str);

    public String i(String str, q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        SnsMethodCalculate.markEndTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        return str;
    }

    public void j() {
        SnsMethodCalculate.markStartTimeMs("checkCdnPath", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        a aVar = this.f440131f;
        if (aVar != null) {
            m2.j("MicroMsg.SnsCdnDownloadBase", "checkCdnPath: %s", Boolean.valueOf(w6.v(aVar.d())));
        }
        SnsMethodCalculate.markEndTimeMs("checkCdnPath", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x04ef A[Catch: MalformedURLException -> 0x05b8, TryCatch #0 {MalformedURLException -> 0x05b8, blocks: (B:124:0x04a4, B:126:0x04ef, B:164:0x0595, B:134:0x0509, B:149:0x052b, B:151:0x0538, B:153:0x0542, B:155:0x054c, B:157:0x055f, B:158:0x0566, B:160:0x056b, B:162:0x0575, B:163:0x058a, B:120:0x0495, B:121:0x049c), top: B:230:0x0495 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0183  */
    /* JADX WARN: Type inference failed for: r18v2, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Integer k(java.lang.String... r38) {
        /*
            Method dump skipped, instructions count: 1890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yw3.f.k(java.lang.String[]):java.lang.Integer");
    }

    public abstract int l();

    public final String[] m(List list) {
        SnsMethodCalculate.markStartTimeMs("getStringArray", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        if (list == null) {
            String[] strArr = new String[0];
            SnsMethodCalculate.markEndTimeMs("getStringArray", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
            return strArr;
        }
        int size = list.size();
        String[] strArr2 = new String[size];
        for (int i16 = 0; i16 < size; i16++) {
            strArr2[i16] = (String) list.get(i16);
        }
        SnsMethodCalculate.markEndTimeMs("getStringArray", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        return strArr2;
    }

    public boolean n(com.tencent.mm.storage.w6 w6Var, String str, long j16, String str2) {
        SnsMethodCalculate.markStartTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
            return false;
        }
        try {
            URL url = new URL(str);
            if (w6Var == null) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
                return false;
            }
            if (str2 == null) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
                return false;
            }
            if (str2.indexOf(url.getHost()) == -1) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
                return false;
            }
            int i16 = w6Var.f183871b;
            if (i16 == 0) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
                return false;
            }
            if (x8.H1(i16) > j16) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
                return true;
            }
            SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
            return false;
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsCdnDownloadBase", "error for check dcip %s", e16.getMessage());
            SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
            return false;
        }
    }

    public boolean o() {
        SnsMethodCalculate.markStartTimeMs("isDelFileBeforeDownload", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        SnsMethodCalculate.markEndTimeMs("isDelFileBeforeDownload", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        return true;
    }

    public void p(Integer num) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
    }

    public abstract boolean q();

    public boolean r(int i16) {
        SnsMethodCalculate.markStartTimeMs("processGroupDownloadSuccessData", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        SnsMethodCalculate.markEndTimeMs("processGroupDownloadSuccessData", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        return false;
    }

    public void s() {
        String strY;
        SnsMethodCalculate.markStartTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
        if (l4.Fd()) {
            SnsMethodCalculate.markEndTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
            return;
        }
        System.currentTimeMillis();
        a aVar = this.f440131f;
        int iA = aVar.f440091h.a();
        int i16 = 9;
        String str = aVar.f440085b;
        q84 q84Var = this.f440132g;
        if (iA == 4) {
            m2.j("MicroMsg.SnsCdnDownloadBase", "decodeType blur thumb", null);
            String strW = x0.W(q84Var);
            String strO = x0.O(q84Var);
            this.f440129d = uw3.a.b(aVar.d() + strW, aVar.d() + strO);
            l4.Na().K(str, this.f440129d, aVar.f440091h.a());
        } else if (aVar.f440091h.a() == 5) {
            m2.j("MicroMsg.SnsCdnDownloadBase", "decodeType blur grid", null);
            String strW2 = x0.W(q84Var);
            String strN = x0.N(q84Var);
            this.f440129d = uw3.a.b(aVar.d() + strW2, aVar.d() + strN);
            l4.Na().K(str, this.f440129d, aVar.f440091h.a());
        } else if (aVar.f440091h.b().size() <= 1) {
            l4.Na().K(str, this.f440129d, aVar.f440091h.a());
        } else {
            m2.j("MicroMsg.SnsCdnDownloadBase", "merge decodeInfo size %d", Integer.valueOf(aVar.f440091h.b().size()));
            int i17 = 0;
            l4.Na().K(str, this.f440129d, 0);
            LinkedList linkedList = new LinkedList();
            int i18 = 0;
            while (i18 < aVar.f440091h.b().size() && i18 < i16) {
                q84 q84Var2 = (q84) aVar.f440091h.b().get(i18);
                r rVarJ = l4.Na().j(i17, q84Var2.f408099d);
                if (!x0.g(rVarJ)) {
                    SnsMethodCalculate.markEndTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
                    return;
                }
                linkedList.add(rVarJ);
                m2.j("MicroMsg.SnsCdnDownloadBase", "merge bitmap from " + rVarJ + " " + q84Var2.f408099d, null);
                i18++;
                i16 = 9;
                i17 = 0;
            }
            this.f440129d = r.c(x0.u0(linkedList, l4.Ra()));
            m2.j("MicroMsg.SnsCdnDownloadBase", "merge bitmap " + aVar.f440091h.c() + " " + this.f440129d, null);
            l4.Na().K(aVar.f440091h.c(), this.f440129d, aVar.f440091h.a());
        }
        if (aVar.f440091h.a() == 0) {
            strY = "0-" + aVar.f440091h.c();
        } else if (aVar.f440091h.a() == 1) {
            strY = "1-" + aVar.f440091h.c();
        } else if (aVar.f440091h.a() == 4) {
            strY = "4-" + aVar.f440091h.c();
        } else if (aVar.f440091h.a() == 5) {
            strY = "5-" + aVar.f440091h.c();
        } else {
            strY = aVar.f440091h.a() == 3 ? x0.y(3, aVar.f440091h.c()) : aVar.f440091h.a() == 8 ? x0.y(8, aVar.f440091h.c()) : aVar.f440091h.a() == 9 ? x0.y(9, aVar.f440091h.c()) : null;
        }
        m2.j("MicroMsg.SnsCdnDownloadBase", "[%s][media:%s]thumbAddDecode cacheName1: %s.", "[image-flow]", str, strY);
        i1 i1VarNa = l4.Na();
        i1VarNa.getClass();
        SnsMethodCalculate.markStartTimeMs("setRefImageView", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1VarNa.t0(str, strY, null);
        SnsMethodCalculate.markEndTimeMs("setRefImageView", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markEndTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase");
    }
}
