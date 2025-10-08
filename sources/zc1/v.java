package zc1;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class v {

    /* renamed from: a */
    public static final wk5.t f443516a = new wk5.t("^[a-zA-Z0-9!#$&^_.+-]{1,127}/[a-zA-Z0-9!#$&^_.+-]{1,127}$");

    /* JADX WARN: Removed duplicated region for block: B:197:0x00b7 A[PHI: r12
  0x00b7: PHI (r12v30 java.lang.String) = (r12v10 java.lang.String), (r12v12 java.lang.String), (r12v32 java.lang.String) binds: [B:209:0x012d, B:265:0x01b0, B:196:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0154 A[PHI: r2 r15
  0x0154: PHI (r2v30 com.tencent.mm.vfs.u6) = (r2v11 com.tencent.mm.vfs.u6), (r2v31 com.tencent.mm.vfs.u6) binds: [B:225:0x0152, B:214:0x0142] A[DONT_GENERATE, DONT_INLINE]
  0x0154: PHI (r15v10 byte[]) = (r15v8 byte[]), (r15v12 byte[]) binds: [B:225:0x0152, B:214:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final org.json.JSONObject a(org.json.JSONObject r25, com.tencent.mm.plugin.appbrand.appstorage.t1 r26) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zc1.v.a(org.json.JSONObject, com.tencent.mm.plugin.appbrand.appstorage.t1):org.json.JSONObject");
    }

    public static final String b(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            kotlin.jvm.internal.o.d(str);
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.remove(ConstantsKinda.INTENT_LITEAPP_PATH);
                }
            }
            m2.j("Luggage.FileRefsUtil", "filterFileRefs, externalFileRefs:" + jSONObject, null);
            return jSONObject.toString();
        } catch (Exception e16) {
            m2.e("Luggage.FileRefsUtil", "parse externalFileRefs failed, msg:" + e16.getMessage() + ", externalFileRefs:" + str, null);
            return null;
        }
    }
}
