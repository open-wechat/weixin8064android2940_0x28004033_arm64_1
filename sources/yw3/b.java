package yw3;

import com.tencent.mm.memory.r;
import com.tencent.mm.network.f2;
import com.tencent.mm.network.n;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.m0;
import com.tencent.mm.plugin.sns.model.w7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import java.io.InputStream;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import pw3.x0;
import tv0.x;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class b extends f {
    public static final HashSet M = new HashSet();
    public final String A;
    public final PString B;
    public int C;
    public long D;
    public long E;
    public long F;
    public int G;
    public int H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f440104J;
    public Map K;
    public int L;

    /* renamed from: l, reason: collision with root package name */
    public final e f440105l;

    /* renamed from: m, reason: collision with root package name */
    public r f440106m;

    /* renamed from: n, reason: collision with root package name */
    public final a f440107n;

    /* renamed from: o, reason: collision with root package name */
    public final q84 f440108o;

    /* renamed from: p, reason: collision with root package name */
    public String f440109p;

    /* renamed from: q, reason: collision with root package name */
    public String f440110q;

    /* renamed from: r, reason: collision with root package name */
    public String f440111r;

    /* renamed from: s, reason: collision with root package name */
    public int f440112s;

    /* renamed from: t, reason: collision with root package name */
    public int f440113t;

    /* renamed from: u, reason: collision with root package name */
    public long f440114u;

    /* renamed from: v, reason: collision with root package name */
    public long f440115v;

    /* renamed from: w, reason: collision with root package name */
    public int f440116w;

    /* renamed from: x, reason: collision with root package name */
    public long f440117x;

    /* renamed from: y, reason: collision with root package name */
    public long f440118y;

    /* renamed from: z, reason: collision with root package name */
    public long f440119z;

    public b(e eVar, a aVar) {
        super(eVar, aVar);
        this.f440106m = null;
        this.f440107n = null;
        this.f440108o = null;
        this.f440109p = "";
        this.f440110q = "";
        this.f440111r = "";
        this.f440112s = 0;
        this.f440113t = 0;
        this.f440114u = -1L;
        this.f440115v = -1L;
        this.f440116w = -1;
        this.f440117x = -1L;
        this.f440118y = -1L;
        this.f440119z = -1L;
        this.A = "";
        this.B = new PString();
        this.G = -1;
        this.H = 0;
        this.I = "";
        this.f440104J = 0;
        this.L = 0;
        this.f440105l = eVar;
        this.f440107n = aVar;
        if (aVar == null) {
            return;
        }
        this.f440108o = aVar.f440084a;
        M.add(aVar.f());
        aVar.i();
    }

    public static long y(String str) {
        SnsMethodCalculate.markStartTimeMs("getStringIpToLong", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("getStringIpToLong", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return 0L;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            long jU = (x8.U(strArrSplit[0], 0L) * 16777216) + (x8.U(strArrSplit[1], 0L) * 65536) + (x8.U(strArrSplit[2], 0L) * 256) + x8.U(strArrSplit[3], 0L);
            SnsMethodCalculate.markEndTimeMs("getStringIpToLong", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return jU;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("getStringIpToLong", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return 0L;
        }
    }

    @Override // yw3.f, com.tencent.mm.pluginsdk.model.x2
    public /* bridge */ /* synthetic */ Object a(Object[] objArr) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        Integer numK = k((String[]) objArr);
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        return numK;
    }

    @Override // yw3.f, com.tencent.mm.pluginsdk.model.x2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        ExecutorService executorServicePa = l4.Pa();
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        return executorServicePa;
    }

    @Override // yw3.f, com.tencent.mm.pluginsdk.model.x2
    public /* bridge */ /* synthetic */ void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        p((Integer) obj);
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public void e(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("onProgressUpdate", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        Integer[] numArr = (Integer[]) objArr;
        SnsMethodCalculate.markStartTimeMs("onProgressUpdate", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        if (numArr == null || numArr.length == 0) {
            SnsMethodCalculate.markEndTimeMs("onProgressUpdate", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        } else {
            m2.j("MicroMsg.SnsCdnDownloadBase", "responeTotalLen:%d, downloadlen:%d ", Integer.valueOf(this.f440104J), numArr[0]);
            SnsMethodCalculate.markEndTimeMs("onProgressUpdate", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        }
        SnsMethodCalculate.markEndTimeMs("onProgressUpdate", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:7|(1:9)|10|(1:12)(37:13|(1:15)(2:16|(1:18)(2:19|(1:21)(2:22|(1:24)(2:25|(1:27)(2:28|(1:30)(2:31|(1:33)))))))|35|(1:37)|38|(1:40)(1:41)|(1:43)(1:44)|45|(1:47)|48|213|49|(1:51)(1:52)|212|55|217|56|(1:58)|59|(1:63)|64|(1:68)|69|(1:73)|74|(1:78)|224|79|(2:106|(2:108|109)(10:110|(1:114)|115|116|139|(1:141)(1:142)|143|(12:145|210|146|228|147|148|149|230|150|(4:152|208|153|154)(5:157|158|226|159|(2:161|162)(3:163|(1:165)(1:166)|167))|222|203)(1:203)|204|205))(6:83|(2:85|(1:(1:92))(1:88))(2:93|(1:(1:100))(1:96))|101|(1:103)|104|105)|135|138|139|(0)(0)|143|(0)(0)|204|205)|34|35|(0)|38|(0)(0)|(0)(0)|45|(0)|48|213|49|(0)(0)|212|55|217|56|(0)|59|(2:61|63)|64|(2:66|68)|69|(2:71|73)|74|(2:76|78)|224|79|(3:81|106|(0)(0))(0)|139|(0)(0)|143|(0)(0)|204|205) */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0403, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0405, code lost:
    
        z(false);
        r0 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x040e, code lost:
    
        if (r12.f440087d != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0410, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(150, 14, 1, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x041d, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCdnDownloadBase", "GprsSetting.checkHttpConnection failed! mediaId : " + r13 + " " + r12.f440086c + " msg:" + r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x043b, code lost:
    
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("connect", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x043f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0441, code lost:
    
        r44.G = 1;
        z(false);
        r0 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x044d, code lost:
    
        if (r12.f440088e != false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x044f, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(22, 77, 1, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x045d, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(22, 55, 1, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x046c, code lost:
    
        if (r12.f440087d != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x046e, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(150, 14, 1, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x047b, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCdnDownloadBase", "GprsSetting.checkHttpConnection failed! socket timeout mediaId : " + r13 + " " + r12.f440086c + " msg:" + r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0499, code lost:
    
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("connect", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x049e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x049f, code lost:
    
        r3 = 0;
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCdnDownloadBase", r0, "connect fail : " + r0.getMessage(), new java.lang.Object[0]);
        r44.G = 2;
        z(false);
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("connect", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01b5, code lost:
    
        r3 = "-";
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0375 A[Catch: Exception -> 0x049e, TRY_ENTER, TryCatch #8 {Exception -> 0x049e, blocks: (B:56:0x01f8, B:58:0x0234, B:59:0x0241, B:61:0x025d, B:63:0x0263, B:64:0x026c, B:66:0x0278, B:68:0x027e, B:69:0x0287, B:71:0x0293, B:73:0x0299, B:74:0x02a6, B:76:0x02b2, B:78:0x02b8, B:106:0x0375, B:108:0x0382, B:110:0x03aa, B:112:0x03bf, B:114:0x03c5, B:115:0x03d2, B:119:0x0405, B:121:0x0410, B:122:0x041d, B:126:0x0441, B:128:0x044f, B:130:0x046a, B:132:0x046e, B:133:0x047b, B:129:0x045d, B:79:0x02c5, B:83:0x02dd, B:85:0x02ec, B:88:0x02f2, B:101:0x033b, B:103:0x033f, B:104:0x034c, B:92:0x0306, B:93:0x0314, B:96:0x031a, B:100:0x032e), top: B:217:0x01f8, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0382 A[Catch: Exception -> 0x049e, TRY_LEAVE, TryCatch #8 {Exception -> 0x049e, blocks: (B:56:0x01f8, B:58:0x0234, B:59:0x0241, B:61:0x025d, B:63:0x0263, B:64:0x026c, B:66:0x0278, B:68:0x027e, B:69:0x0287, B:71:0x0293, B:73:0x0299, B:74:0x02a6, B:76:0x02b2, B:78:0x02b8, B:106:0x0375, B:108:0x0382, B:110:0x03aa, B:112:0x03bf, B:114:0x03c5, B:115:0x03d2, B:119:0x0405, B:121:0x0410, B:122:0x041d, B:126:0x0441, B:128:0x044f, B:130:0x046a, B:132:0x046e, B:133:0x047b, B:129:0x045d, B:79:0x02c5, B:83:0x02dd, B:85:0x02ec, B:88:0x02f2, B:101:0x033b, B:103:0x033f, B:104:0x034c, B:92:0x0306, B:93:0x0314, B:96:0x031a, B:100:0x032e), top: B:217:0x01f8, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03aa A[Catch: Exception -> 0x049e, TRY_ENTER, TryCatch #8 {Exception -> 0x049e, blocks: (B:56:0x01f8, B:58:0x0234, B:59:0x0241, B:61:0x025d, B:63:0x0263, B:64:0x026c, B:66:0x0278, B:68:0x027e, B:69:0x0287, B:71:0x0293, B:73:0x0299, B:74:0x02a6, B:76:0x02b2, B:78:0x02b8, B:106:0x0375, B:108:0x0382, B:110:0x03aa, B:112:0x03bf, B:114:0x03c5, B:115:0x03d2, B:119:0x0405, B:121:0x0410, B:122:0x041d, B:126:0x0441, B:128:0x044f, B:130:0x046a, B:132:0x046e, B:133:0x047b, B:129:0x045d, B:79:0x02c5, B:83:0x02dd, B:85:0x02ec, B:88:0x02f2, B:101:0x033b, B:103:0x033f, B:104:0x034c, B:92:0x0306, B:93:0x0314, B:96:0x031a, B:100:0x032e), top: B:217:0x01f8, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a7 A[Catch: Exception -> 0x01b5, TryCatch #3 {Exception -> 0x01b5, blocks: (B:49:0x019f, B:51:0x01a7, B:52:0x01b2), top: B:213:0x019f }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b2 A[Catch: Exception -> 0x01b5, TRY_LEAVE, TryCatch #3 {Exception -> 0x01b5, blocks: (B:49:0x019f, B:51:0x01a7, B:52:0x01b2), top: B:213:0x019f }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0234 A[Catch: Exception -> 0x049e, TryCatch #8 {Exception -> 0x049e, blocks: (B:56:0x01f8, B:58:0x0234, B:59:0x0241, B:61:0x025d, B:63:0x0263, B:64:0x026c, B:66:0x0278, B:68:0x027e, B:69:0x0287, B:71:0x0293, B:73:0x0299, B:74:0x02a6, B:76:0x02b2, B:78:0x02b8, B:106:0x0375, B:108:0x0382, B:110:0x03aa, B:112:0x03bf, B:114:0x03c5, B:115:0x03d2, B:119:0x0405, B:121:0x0410, B:122:0x041d, B:126:0x0441, B:128:0x044f, B:130:0x046a, B:132:0x046e, B:133:0x047b, B:129:0x045d, B:79:0x02c5, B:83:0x02dd, B:85:0x02ec, B:88:0x02f2, B:101:0x033b, B:103:0x033f, B:104:0x034c, B:92:0x0306, B:93:0x0314, B:96:0x031a, B:100:0x032e), top: B:217:0x01f8, inners: #16 }] */
    @Override // yw3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Integer k(java.lang.String... r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yw3.b.k(java.lang.String[]):java.lang.Integer");
    }

    @Override // yw3.f
    public boolean n(w6 w6Var, String str, long j16, String str2) {
        SnsMethodCalculate.markStartTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return false;
        }
        try {
            URL url = new URL(str);
            if (w6Var == null) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
                return false;
            }
            if (str2 == null) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
                return false;
            }
            if (str2.indexOf(url.getHost()) == -1) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
                return false;
            }
            int i16 = w6Var.f183871b;
            if (i16 == 0) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
                return false;
            }
            if (x8.H1(i16) > j16) {
                SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
                return true;
            }
            SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return false;
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsCdnDownloadBase", "error for check dcip %s", e16.getMessage());
            SnsMethodCalculate.markEndTimeMs("idDcIp", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return false;
        }
    }

    @Override // yw3.f
    public abstract boolean o();

    @Override // yw3.f
    public void p(Integer num) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        super.p(num);
        a aVar = this.f440107n;
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return;
        }
        String str = aVar.f440086c;
        String str2 = aVar.f440085b;
        Integer numValueOf = Integer.valueOf(this.H);
        HashSet hashSet = M;
        m2.j("MicroMsg.SnsCdnDownloadBase", "download done result: %d, url:%s, mediaID:%s, totalSize: %d, runningTasksSize: %d", num, str, str2, numValueOf, Integer.valueOf(hashSet.size()));
        hashSet.remove(aVar.f());
        if (aVar.f440087d && num.intValue() != 2) {
            w7.e(aVar.f440085b, aVar.f440097n);
            s();
        } else if (!aVar.f440087d && aVar.f440089f == 4) {
            l4.Na().L(aVar.f440085b, aVar.d() + x0.T(this.f440108o));
        }
        ((m0) this.f440105l).v(num.intValue(), this.f440108o, aVar.e(), aVar.f440087d, aVar.f(), this.H, -1, true);
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
    }

    @Override // yw3.f
    public void s() {
        String str;
        SnsMethodCalculate.markStartTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        if (l4.Fd()) {
            SnsMethodCalculate.markEndTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return;
        }
        System.currentTimeMillis();
        a aVar = this.f440107n;
        int iA = aVar.f440091h.a();
        String str2 = aVar.f440085b;
        q84 q84Var = this.f440108o;
        if (iA == 4) {
            m2.j("MicroMsg.SnsCdnDownloadBase", "decodeType blur thumb", null);
            String strW = x0.W(q84Var);
            String strO = x0.O(q84Var);
            this.f440106m = uw3.a.b(aVar.d() + strW, aVar.d() + strO);
            l4.Na().K(str2, this.f440106m, aVar.f440091h.a());
        } else if (aVar.f440091h.a() == 5) {
            m2.j("MicroMsg.SnsCdnDownloadBase", "decodeType blur grid", null);
            String strW2 = x0.W(q84Var);
            String strN = x0.N(q84Var);
            this.f440106m = uw3.a.b(aVar.d() + strW2, aVar.d() + strN);
            l4.Na().K(str2, this.f440106m, aVar.f440091h.a());
        } else if (aVar.f440091h.b().size() <= 1) {
            l4.Na().K(str2, this.f440106m, aVar.f440091h.a());
        } else {
            int i16 = 0;
            l4.Na().K(str2, this.f440106m, 0);
            LinkedList linkedList = new LinkedList();
            int i17 = 0;
            while (i17 < aVar.f440091h.b().size() && i17 < 4) {
                q84 q84Var2 = (q84) aVar.f440091h.b().get(i17);
                r rVarJ = l4.Na().j(i16, q84Var2.f408099d);
                if (!x0.g(rVarJ)) {
                    SnsMethodCalculate.markEndTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
                    return;
                }
                linkedList.add(rVarJ);
                m2.j("MicroMsg.SnsCdnDownloadBase", "merge bitmap from " + rVarJ + " " + q84Var2.f408099d, null);
                i17++;
                i16 = 0;
            }
            this.f440106m = r.c(x0.u0(linkedList, l4.Ra()));
            m2.j("MicroMsg.SnsCdnDownloadBase", "merge bitmap " + aVar.f440091h.c() + " " + this.f440106m, null);
            l4.Na().K(aVar.f440091h.c(), this.f440106m, aVar.f440091h.a());
        }
        if (aVar.f440091h.a() == 0) {
            str = "0-" + aVar.f440091h.c();
        } else if (aVar.f440091h.a() == 1) {
            str = "1-" + aVar.f440091h.c();
        } else if (aVar.f440091h.a() == 4) {
            str = "4-" + aVar.f440091h.c();
        } else if (aVar.f440091h.a() == 5) {
            str = "5-" + aVar.f440091h.c();
        } else {
            str = null;
        }
        i1 i1VarNa = l4.Na();
        i1VarNa.getClass();
        SnsMethodCalculate.markStartTimeMs("setRefImageView", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markStartTimeMs(com.tencent.mm.plugin.appbrand.jsapi.coverview.m0.NAME, "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1VarNa.t0("", str, null);
        SnsMethodCalculate.markEndTimeMs(com.tencent.mm.plugin.appbrand.jsapi.coverview.m0.NAME, "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markEndTimeMs("setRefImageView", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markEndTimeMs("thumbAddDecode", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
    }

    public abstract f2 t(f2 f2Var);

    public final boolean u(f2 f2Var) {
        SnsMethodCalculate.markStartTimeMs("checkHttpCacheConnection", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        try {
            List list = (List) f2Var.j().get("cache-control");
            if (list != null && list.size() != 0) {
                if (!x8.K0(list.toString()) && list.toString().contains("no-cache")) {
                    if (list.toString().contains("no-cache")) {
                        SnsMethodCalculate.markEndTimeMs("checkHttpCacheConnection", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
                        return false;
                    }
                    SnsMethodCalculate.markEndTimeMs("checkHttpCacheConnection", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
                    return false;
                }
                SnsMethodCalculate.markEndTimeMs("checkHttpCacheConnection", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
                return true;
            }
            SnsMethodCalculate.markEndTimeMs("checkHttpCacheConnection", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsCdnDownloadBase", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("checkHttpCacheConnection", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return false;
        }
    }

    public boolean v(int i16, long j16, PString pString) {
        SnsMethodCalculate.markStartTimeMs("checkStatistic", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j16 < 1000) {
            SnsMethodCalculate.markEndTimeMs("checkStatistic", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return false;
        }
        pString.value += String.format("ts=%d&size=%d|", Long.valueOf(jCurrentTimeMillis / 1000), Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("checkStatistic", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        return true;
    }

    public final void w(Map map) {
        SnsMethodCalculate.markStartTimeMs("dumpRespHeader", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("dumpRespHeader", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
            return;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : map.keySet()) {
                List list = (List) map.get(str);
                if (list != null) {
                    stringBuffer.append(str + ":");
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        stringBuffer.append(((String) it.next()) + "|");
                    }
                    stringBuffer.append(";");
                }
            }
            m2.j("MicroMsg.SnsCdnDownloadBase", "header respone %s", stringBuffer.toString());
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("dumpRespHeader", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
    }

    public abstract boolean x(InputStream inputStream, Map map);

    public final void z(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("reportResult", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        a aVar = this.f440107n;
        if (aVar == null || !aVar.f440088e) {
            if (z16) {
                g0.INSTANCE.idkeyStat(22L, 53L, this.f440114u, true);
            } else {
                g0.INSTANCE.idkeyStat(22L, 52L, 1L, true);
            }
            g0.INSTANCE.idkeyStat(22L, 51L, 1L, true);
        } else {
            if (z16) {
                g0.INSTANCE.idkeyStat(22L, 75L, this.f440114u, true);
            } else {
                g0.INSTANCE.idkeyStat(22L, 74L, 1L, true);
            }
            g0.INSTANCE.idkeyStat(22L, 73L, 1L, true);
        }
        if (aVar != null && aVar.f440087d && !z16 && !x0.g(this.f440106m)) {
            g0.INSTANCE.idkeyStat(150L, 66L, 1L, true);
        }
        this.H = this.L;
        boolean zY = w4.y(a3.f181960a);
        i0 i0Var = v0.f182545a;
        int iC = i0Var.c();
        if (aVar != null) {
            String str = aVar.f440086c;
        }
        int i16 = w4.i(a3.f181960a);
        int i17 = (aVar == null || aVar.f440089f != 4) ? 0 : 1;
        m2.j("MicroMsg.SnsCdnDownloadBase", "retCode :%d totalSize: %d net: %d downloadType %d xErrorNo %d", Integer.valueOf(this.G), Integer.valueOf(this.H), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f440112s));
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[19];
        objArr[0] = aVar == null ? "" : aVar.f440086c;
        objArr[1] = Long.valueOf(y(this.f440111r));
        int i18 = i17;
        objArr[2] = Long.valueOf(z16 ? this.f440114u : 0L);
        objArr[3] = "";
        objArr[4] = Integer.valueOf(zY ? 1 : 0);
        objArr[5] = Long.valueOf(this.f440115v);
        objArr[6] = Long.valueOf(this.f440117x);
        objArr[7] = 0;
        objArr[8] = 0;
        objArr[9] = Long.valueOf(this.f440118y);
        objArr[10] = Long.valueOf(y(this.f440110q));
        objArr[11] = Long.valueOf(y(this.f440109p));
        objArr[12] = Integer.valueOf(this.f440116w);
        objArr[13] = Integer.valueOf(iC);
        objArr[14] = Integer.valueOf(this.G);
        objArr[15] = Integer.valueOf(this.H);
        objArr[16] = Integer.valueOf(i16);
        objArr[17] = Integer.valueOf(i18);
        objArr[18] = Integer.valueOf(this.f440112s);
        g0Var.c(10736, objArr);
        boolean zS = w4.s(a3.f181960a);
        if (!z16) {
            String str2 = this.A;
            if (!x8.K0(str2) && zS) {
                n.g(str2);
            }
        }
        SnsMethodCalculate.markStartTimeMs("reportDownloadRecord", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        PString pString = this.B;
        m2.j("MicroMsg.SnsCdnDownloadBase", "ready to report logbuffer(13346) packageRecordList:%s", pString.value);
        int iL = l();
        x xVar = new x();
        xVar.a("20ImgSize", this.L + ",");
        xVar.a("21NetType", (w4.y(a3.f181960a) ? 1 : 0) + ",");
        xVar.a("22DelayTime", (this.f440114u - this.f440117x) + ",");
        xVar.a("23RetCode", this.G + ",");
        xVar.a("24DnsCostTime", this.f440115v + ",");
        xVar.a("25ConnectCostTime", this.f440117x + ",");
        xVar.a("26SendCostTime", ",");
        xVar.a("27WaitResponseCostTime", this.E + ",");
        xVar.a("28ReceiveCostTime", this.f440118y + ",");
        xVar.a("29ClientAddrIP", this.f440110q + ",");
        xVar.a("30ServerAddrIP", this.f440111r + ",");
        xVar.a("31dnstype", this.f440116w + ",");
        xVar.a("32signal", i0Var.c() + ",");
        xVar.a("33host", this.I + ",");
        xVar.a("34MediaType", iL + ",");
        xVar.a("35X_Errno", this.f440112s + ",");
        xVar.a("36MaxPackageSize", this.C + ",");
        xVar.a("37MaxPackageTimeStamp", this.D + ",");
        xVar.a("38PackageRecordList", pString.value + ",");
        xVar.a("39ExpLayerId", "0,");
        xVar.a("40ExpId", "0,");
        xVar.a("41FeedId", ",");
        m2.j("MicroMsg.SnsCdnDownloadBase", "report logbuffer(13480 TLMediaFielDownloadRecord): " + xVar.c(), null);
        g0Var.c(13480, xVar);
        if (this.G != 200) {
            g0Var.c(14071, xVar);
        }
        SnsMethodCalculate.markEndTimeMs("reportDownloadRecord", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
        SnsMethodCalculate.markEndTimeMs("reportResult", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadAdBase");
    }
}
