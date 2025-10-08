package yo;

import android.util.Pair;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.m8;
import com.tencent.mm.storage.v7;
import com.tencent.mm.xeffect.WeChatCls;
import com.tencent.mm.xeffect.WeFaceCluster;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import com.tencent.wevision2.modules.ocr.Reporter;
import com.tencent.wevision2.modules.ocr.TextRecognizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import rg0.j1;
import wm4.a3;
import wm4.s3;

/* loaded from: classes4.dex */
public final class r0 {

    /* renamed from: c */
    public static al4.e f438045c;

    /* renamed from: d */
    public static kotlinx.coroutines.x0 f438046d;

    /* renamed from: h */
    public static boolean f438050h;

    /* renamed from: k */
    public static String f438053k;

    /* renamed from: m */
    public static long f438055m;

    /* renamed from: o */
    public static int f438057o;

    /* renamed from: q */
    public static q2 f438059q;

    /* renamed from: a */
    public static final r0 f438043a = new r0();

    /* renamed from: b */
    public static final List f438044b = ph5.c0.i("4", "27", "28", "152", "153", "156", "157", "159", "160");

    /* renamed from: e */
    public static final HashMap f438047e = new HashMap();

    /* renamed from: f */
    public static final HashMap f438048f = new HashMap();

    /* renamed from: g */
    public static boolean f438049g = true;

    /* renamed from: i */
    public static final ArrayList f438051i = new ArrayList();

    /* renamed from: j */
    public static final HashSet f438052j = new HashSet();

    /* renamed from: l */
    public static String f438054l = "";

    /* renamed from: n */
    public static c f438056n = c.f437945d;

    /* renamed from: p */
    public static final HashSet f438058p = new HashSet();

    /* JADX WARN: Can't wrap try/catch for region: R(12:124|197|125|126|195|149|(1:151)(1:152)|153|154|193|155|(1:204)(1:158)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:142|(1:199)|143|144|201|145|(1:203)(9:148|195|149|(0)(0)|153|154|193|155|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01c8, code lost:
    
        r14 = r8;
        r15 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x01c2 -> B:138:0x012f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:163:0x01d0 -> B:138:0x012f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:177:0x0235 -> B:179:0x0238). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x0242 -> B:181:0x0256). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(yo.r0 r19, java.util.ArrayList r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.r0.a(yo.r0, java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(yo.r0 r19, com.tencent.mm.api.QueryImageData r20, java.lang.String r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.r0.b(yo.r0, com.tencent.mm.api.QueryImageData, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(yo.r0 r7, com.tencent.mm.api.QueryImageData r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof yo.f0
            if (r0 == 0) goto L16
            r0 = r10
            yo.f0 r0 = (yo.f0) r0
            int r1 = r0.f437969h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f437969h = r1
            goto L1b
        L16:
            yo.f0 r0 = new yo.f0
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.f437967f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f437969h
            java.util.HashMap r3 = yo.r0.f438047e
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r7 = r0.f437966e
            r8 = r7
            com.tencent.mm.api.QueryImageData r8 = (com.tencent.mm.api.QueryImageData) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L88
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.getName()
            java.lang.String r10 = r8.f50558g
            boolean r10 = r3.containsKey(r10)
            fs4.i r2 = fs4.i.f233206a
            r5 = 0
            java.lang.String r6 = r8.f50558g
            if (r10 == 0) goto L93
            int r10 = r9.length()
            if (r10 <= 0) goto L57
            r5 = r4
        L57:
            if (r5 == 0) goto L5c
            r2.b()
        L5c:
            java.lang.Object r10 = r3.get(r6)
            com.tencent.mm.api.QueryImageData r10 = (com.tencent.mm.api.QueryImageData) r10
            if (r10 != 0) goto L65
            goto L67
        L65:
            r10.f50561m = r9
        L67:
            java.lang.Object r9 = r3.get(r6)
            com.tencent.mm.api.QueryImageData r9 = (com.tencent.mm.api.QueryImageData) r9
            java.lang.Object r9 = r3.get(r6)
            com.tencent.mm.api.QueryImageData r9 = (com.tencent.mm.api.QueryImageData) r9
            sd5.d r9 = sd5.d.f354959f
            yo.g0 r10 = new yo.g0
            r2 = 0
            r10.<init>(r8, r2)
            r0.f437965d = r7
            r0.f437966e = r8
            r0.f437969h = r4
            java.lang.Object r7 = kotlinx.coroutines.l.g(r9, r10, r0)
            if (r7 != r1) goto L88
            goto Lb4
        L88:
            int r7 = yo.r0.f438057o
            int r7 = r7 + r4
            yo.r0.f438057o = r7
            java.lang.String r7 = r8.f50558g
            r3.remove(r7)
            goto Lb2
        L93:
            java.util.HashMap r7 = yo.r0.f438048f
            boolean r7 = r7.containsKey(r6)
            if (r7 != 0) goto Lb2
            int r7 = r9.length()
            if (r7 <= 0) goto La2
            goto La3
        La2:
            r4 = r5
        La3:
            if (r4 == 0) goto La8
            r2.b()
        La8:
            java.lang.String r7 = "getScanImagePath(...)"
            kotlin.jvm.internal.o.f(r6, r7)
            r8.f50561m = r9
            r3.put(r6, r8)
        Lb2:
            oh5.f0 r1 = oh5.f0.f319900a
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.r0.c(yo.r0, com.tencent.mm.api.QueryImageData, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d() {
        v55.j0 j0Var = v55.j0.f378925a;
        if (!j0Var.a() || !j0Var.b()) {
            m2.j("MicroMsg.ImageQuerySDKCore", "checkInit >> entrance is close", null);
            return;
        }
        if (f438045c == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.ImageQuerySDKCore", "checkInit, " + jCurrentTimeMillis, null);
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_wevision_allow_npu, false);
            m2.j("MicroMsg.ImageQuerySDKCore", "ocr OcrALL allowNPU in coresdk val " + zNa, null);
            al4.e eVar = new al4.e();
            f438045c = eVar;
            m2.j("MicroMsg.WeChatClsManager", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
            ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
            a3 a3Var = a3.f393682a;
            String strF = a3Var.f("MODEL_CHAT_CLS_MODEL");
            String strF2 = a3Var.f("MODEL_CHAT_CLS_MAP");
            String strF3 = a3Var.f("MODEL_FACE_DETECT");
            String strF4 = a3Var.f("MODEL_FACE_ALIGNMENT");
            String strF5 = a3Var.f("MODEL_FACE_FEATURE");
            String strF6 = a3Var.f("MODEL_FACE3D_XBIN");
            String strF7 = a3Var.f("MODEL_MOBILE_POLICY_DB");
            ((lc0.a0) bv4.n0.c(lc0.a0.class)).getClass();
            s3 s3Var = s3.f393929a;
            String strA = s3Var.a("MODEL_OCR_DET");
            String strA2 = s3Var.a("MODEL_OCR_REC_MODEL");
            String strA3 = s3Var.a("MODEL_OCR_REC_MAP");
            long jNInit = WeChatCls.nInit(strF, strF2, 2);
            eVar.f4159a = jNInit;
            if (jNInit == 0) {
                m2.e("MicroMsg.WeChatClsManager", "init weChatCls error", null);
            } else {
                m2.j("MicroMsg.WeChatClsManager", "init weChatCls success " + eVar.f4159a, null);
            }
            long[] jArrNInit = WeFaceCluster.nInit(new String[]{strF3, strF4, strF5, strF6, strF7}, 2);
            if (jArrNInit == null || jArrNInit.length != 2) {
                m2.e("MicroMsg.WeChatClsManager", "init weCluster error", null);
                eVar.f4160b = 0L;
                eVar.f4161c = 0L;
            } else {
                long j16 = jArrNInit[0];
                eVar.f4160b = j16;
                eVar.f4161c = jArrNInit[1];
                WeFaceCluster.nSetupReport(j16, true);
                m2.j("MicroMsg.WeChatClsManager", "init weCluster success faceTrackerHandle: " + eVar.f4160b + ", weClusterHandle: " + eVar.f4161c, null);
            }
            m2.j("MicroMsg.WeChatClsManager", "ocr Init ALL env allowNPU val " + zNa, null);
            eVar.f4164f = zNa;
            ((com.tencent.mm.wexnet.a) ((yr.s3) bv4.n0.c(yr.s3.class))).getClass();
            String strC = com.tencent.mm.wexnet.v.f201001a.c();
            synchronized (eVar.f4165g) {
                DnnInferenceOptions dnnInferenceOptions = new DnnInferenceOptions();
                dnnInferenceOptions.autoClearMemory = true;
                dnnInferenceOptions.enablesNPU = zNa;
                dnnInferenceOptions.cachePath = strC;
                eVar.f4162d = new TextRecognizer(strA, strA2, strA3, dnnInferenceOptions);
                eVar.f4163e = new Reporter(10000);
                m2.j("MicroMsg.WeChatClsManager", "init WeVision2.TextRecoginzer success", null);
            }
            m2.j("MicroMsg.ImageQuerySDKCore", "checkInit finish, " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        }
    }

    public final Object e(lf0.g gVar, Continuation continuation) {
        String strOptString = gVar.optString("imagePath");
        double dOptDouble = gVar.optDouble("cropX");
        double dOptDouble2 = gVar.optDouble("cropY");
        double dOptDouble3 = gVar.optDouble("cropWidth");
        double dOptDouble4 = gVar.optDouble("cropHeight");
        long jOptLong = gVar.optLong("label");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().h() + "mediaOpt/imageQuery/crop/");
        sb6.append(System.currentTimeMillis());
        sb6.append(jOptLong);
        sb6.append(".png");
        String string = sb6.toString();
        kotlin.jvm.internal.o.d(strOptString);
        boolean z16 = strOptString.length() == 0;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            Object objG = kotlinx.coroutines.l.g(sd5.d.f354959f, new a0(string, strOptString, dOptDouble, dOptDouble2, dOptDouble3, dOptDouble4, jOptLong, null), continuation);
            return objG == uh5.a.f373049d ? objG : f0Var;
        }
        m2.j("MicroMsg.ImageQuerySDKCore", "when crop label: " + jOptLong + " path is empty, is not to update", null);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.String r11, java.lang.String r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof yo.b0
            if (r0 == 0) goto L13
            r0 = r14
            yo.b0 r0 = (yo.b0) r0
            int r1 = r0.f437944f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f437944f = r1
            goto L18
        L13:
            yo.b0 r0 = new yo.b0
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.f437942d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f437944f
            r3 = 0
            java.lang.String r4 = "MicroMsg.ImageQuerySDKCore"
            r5 = 1
            if (r2 == 0) goto L33
            if (r2 != r5) goto L2b
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: lf0.f -> Lc4
            goto Lc9
        L2b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L33:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: lf0.f -> Lc4
            r14.<init>()     // Catch: lf0.f -> Lc4
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch: lf0.f -> Lc4
            java.lang.String r2 = r2.getName()     // Catch: lf0.f -> Lc4
            r14.append(r2)     // Catch: lf0.f -> Lc4
            java.lang.String r2 = ", dealClusterImage"
            r14.append(r2)     // Catch: lf0.f -> Lc4
            java.lang.String r14 = r14.toString()     // Catch: lf0.f -> Lc4
            com.tencent.mm.sdk.platformtools.m2.j(r4, r14, r3)     // Catch: lf0.f -> Lc4
            lf0.g r14 = new lf0.g     // Catch: lf0.f -> Lc4
            r14.<init>(r12)     // Catch: lf0.f -> Lc4
            java.lang.String r12 = "data"
            lf0.e r12 = r14.getJSONArray(r12)     // Catch: lf0.f -> Lc4
            int r14 = r12.length()     // Catch: lf0.f -> Lc4
            r2 = 0
        L62:
            if (r2 >= r14) goto Lb9
            java.lang.String r6 = r12.getString(r2)     // Catch: lf0.f -> Lc4
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: lf0.f -> Lc4
            r7.<init>()     // Catch: lf0.f -> Lc4
            java.lang.String r8 = "dealClusterImage >> index: "
            r7.append(r8)     // Catch: lf0.f -> Lc4
            r7.append(r2)     // Catch: lf0.f -> Lc4
            java.lang.String r8 = ", imagePath: "
            r7.append(r8)     // Catch: lf0.f -> Lc4
            r7.append(r6)     // Catch: lf0.f -> Lc4
            java.lang.String r7 = r7.toString()     // Catch: lf0.f -> Lc4
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r3)     // Catch: lf0.f -> Lc4
            java.util.HashMap r7 = yo.r0.f438048f     // Catch: lf0.f -> Lc4
            java.lang.String r8 = r12.getString(r2)     // Catch: lf0.f -> Lc4
            java.lang.Object r7 = r7.get(r8)     // Catch: lf0.f -> Lc4
            com.tencent.mm.api.QueryImageData r7 = (com.tencent.mm.api.QueryImageData) r7     // Catch: lf0.f -> Lc4
            if (r7 == 0) goto Lb1
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: lf0.f -> Lc4
            r8.<init>()     // Catch: lf0.f -> Lc4
            java.lang.String r9 = r7.f50560i     // Catch: lf0.f -> Lc4
            r8.append(r9)     // Catch: lf0.f -> Lc4
            r8.append(r11)     // Catch: lf0.f -> Lc4
            r9 = 35
            r8.append(r9)     // Catch: lf0.f -> Lc4
            java.lang.String r8 = r8.toString()     // Catch: lf0.f -> Lc4
            r7.f50560i = r8     // Catch: lf0.f -> Lc4
            java.util.HashSet r8 = yo.r0.f438052j     // Catch: lf0.f -> Lc4
            java.lang.String r7 = r7.f50558g     // Catch: lf0.f -> Lc4
            r8.add(r7)     // Catch: lf0.f -> Lc4
        Lb1:
            java.util.HashSet r7 = yo.r0.f438058p     // Catch: lf0.f -> Lc4
            r7.remove(r6)     // Catch: lf0.f -> Lc4
            int r2 = r2 + 1
            goto L62
        Lb9:
            if (r13 == 0) goto Lc9
            r0.f437944f = r5     // Catch: lf0.f -> Lc4
            java.lang.Object r11 = r10.l(r0)     // Catch: lf0.f -> Lc4
            if (r11 != r1) goto Lc9
            return r1
        Lc4:
            java.lang.String r11 = "cluster data back parse cluster image json is error"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r11, r3)
        Lc9:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.r0.f(java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object g(String str, boolean z16, Continuation continuation) {
        return kotlinx.coroutines.l.g(sd5.a.f354954f, new c0(str, z16, null), continuation);
    }

    public final ArrayList h(String labelName, boolean z16) {
        kotlin.jvm.internal.o.g(labelName, "labelName");
        String strD = k2.d();
        al4.e eVar = f438045c;
        if (eVar == null) {
            return null;
        }
        kotlin.jvm.internal.o.d(strD);
        long j16 = eVar.f4159a;
        if (j16 == 0) {
            m2.e("MicroMsg.WeChatClsManager", "getLabelIdsByLabelName >> weChatClsHandle no init", null);
            return new ArrayList();
        }
        ArrayList<Pair<String, ArrayList<Integer>>> arrayListNGetLabelidsByLabelname = WeChatCls.nGetLabelidsByLabelname(j16, labelName, strD, z16);
        StringBuilder sb6 = new StringBuilder("getLabelIdsByLabelName >> ");
        sb6.append(labelName);
        sb6.append("  result size:  ");
        sb6.append(arrayListNGetLabelidsByLabelname != null ? Integer.valueOf(arrayListNGetLabelidsByLabelname.size()) : null);
        sb6.append(", lan: ");
        sb6.append(strD);
        m2.j("MicroMsg.WeChatClsManager", sb6.toString(), null);
        return arrayListNGetLabelidsByLabelname;
    }

    public final ArrayList i(String labelName, boolean z16) {
        kotlin.jvm.internal.o.g(labelName, "labelName");
        String strD = k2.d();
        al4.e eVar = f438045c;
        if (eVar == null) {
            return null;
        }
        kotlin.jvm.internal.o.d(strD);
        long j16 = eVar.f4159a;
        if (j16 == 0) {
            m2.e("MicroMsg.WeChatClsManager", "getSynonymWordsByLabelName >> weChatClsHandle no init", null);
            return new ArrayList();
        }
        ArrayList<Pair<String, ArrayList<Integer>>> arrayListNGetSynonymWordsByLabelname = WeChatCls.nGetSynonymWordsByLabelname(j16, labelName, strD, z16);
        StringBuilder sb6 = new StringBuilder("getSynonymWordsByLabelName >> ");
        sb6.append(labelName);
        sb6.append("  result size:  ");
        sb6.append(arrayListNGetSynonymWordsByLabelname != null ? Integer.valueOf(arrayListNGetSynonymWordsByLabelname.size()) : null);
        sb6.append(", lan: ");
        sb6.append(strD);
        m2.j("MicroMsg.WeChatClsManager", sb6.toString(), null);
        return arrayListNGetSynonymWordsByLabelname;
    }

    public final void j(ArrayList imageDataList) {
        kotlin.jvm.internal.o.g(imageDataList, "imageDataList");
        m2.j("MicroMsg.ImageQuerySDKCore", "start identify >> size: " + imageDataList.size() + ", timeStamp: " + System.currentTimeMillis(), null);
        q2 q2Var = f438059q;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        f438046d = kotlinx.coroutines.y0.b();
        m8 m8VarH = v7.f183842a.h(o.f438024b);
        f438053k = m8VarH != null ? m8VarH.field_cluster_history_data : null;
        String str = ((QueryImageData) ph5.n0.V(imageDataList)).f50558g;
        kotlin.jvm.internal.o.f(str, "getScanImagePath(...)");
        f438054l = str;
        f438055m = ((QueryImageData) ph5.n0.V(imageDataList)).f50556e;
        f438056n = c.f437946e;
        m2.j("MicroMsg.ImageQuerySDKCore", "history json\uff1a" + f438053k + ", lastImagePath: " + f438054l, null);
        m2.j("MicroMsg.ImageQuerySDKCore", Thread.currentThread().getName(), null);
        kotlinx.coroutines.x0 x0Var = f438046d;
        f438059q = x0Var != null ? kotlinx.coroutines.l.d(x0Var, sd5.a.f354954f, null, new m0(imageDataList, null), 2, null) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.r0.k(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0157  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x00ab -> B:71:0x00ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x00b8 -> B:73:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0133 -> B:82:0x0136). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0138 -> B:84:0x013a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.r0.l(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
