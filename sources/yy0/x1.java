package yy0;

import android.content.Context;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class x1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v35 */
    public static boolean a(Context context, ArrayList arrayList, boolean z16) {
        boolean z17;
        String strA;
        String str;
        boolean z18 = false;
        if (arrayList == null || arrayList.size() == 0) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w1 w1Var = (w1) it.next();
            String str2 = w1Var.f440507a;
            int i16 = w1Var.f440508b;
            String str3 = w1Var.f440509c;
            if (TextUtils.isEmpty(str2)) {
                z17 = z18;
            } else {
                ArrayList arrayList2 = new ArrayList();
                String packageResourcePath = context.getPackageResourcePath();
                String[] strArrSplit = packageResourcePath.split("/");
                String str4 = w1Var.f440507a;
                if (strArrSplit != null) {
                    ?? r06 = z18;
                    while (true) {
                        if (r06 >= strArrSplit.length) {
                            str = "";
                            break;
                        }
                        if (strArrSplit[r06].contains(context.getPackageName())) {
                            str = strArrSplit[r06];
                            break;
                        }
                        r06++;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        String strReplace = packageResourcePath.replace(str, str4 + "-1");
                        z7 z7VarA = z7.a(strReplace);
                        String str5 = z7VarA.f199965f;
                        if (str5 != null) {
                            String strK = e8.k(str5, z18, z18);
                            if (!str5.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        b3 b3Var = a3.f199467a;
                        z2 z2VarO = b3Var.o(z7VarA, null);
                        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                            arrayList2.add(strReplace);
                        }
                        String strReplace2 = packageResourcePath.replace(str, str4 + "-2");
                        z7 z7VarA2 = z7.a(strReplace2);
                        String str6 = z7VarA2.f199965f;
                        if (str6 != null) {
                            String strK2 = e8.k(str6, false, false);
                            if (!str6.equals(strK2)) {
                                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                            }
                        }
                        z2 z2VarO2 = b3Var.o(z7VarA2, null);
                        if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
                            arrayList2.add(strReplace2);
                        }
                    }
                }
                if (arrayList2.size() > 0) {
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        r6 r6Var = new r6((String) it5.next());
                        if (r6Var.m()) {
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (z16) {
                                    Signature[] signatureArr = context.getPackageManager().getPackageInfo(str4, 64).signatures;
                                    strA = signatureArr.length >= 1 ? com.tencent.mm.sdk.platformtools.z2.a(signatureArr[signatureArr.length - 1].toCharsString()) : "";
                                } else {
                                    strA = v1.a(r6Var.n());
                                }
                                Object[] objArr = new Object[6];
                                objArr[0] = Boolean.valueOf(z16);
                                objArr[1] = str4;
                                objArr[2] = str3;
                                objArr[3] = strA;
                                objArr[4] = Boolean.valueOf(!TextUtils.isEmpty(strA) && strA.equalsIgnoreCase(str3));
                                objArr[5] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                                m2.j("MicroMsg.YYBMarketVerify", "summertoken containLowerMarket usesSystemApi[%b], infopkg[%s], infoMD5[%s], sigMD5[%s], equal[%b], takes[%d]ms", objArr);
                            } catch (Exception e16) {
                                e = e16;
                            }
                            if (!TextUtils.isEmpty(strA) && strA.equalsIgnoreCase(str3)) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                int iA = z16 ? context.getPackageManager().getPackageInfo(str4, 0).versionCode : u1.a(context, str4);
                                Object[] objArr2 = new Object[6];
                                objArr2[0] = Boolean.valueOf(z16);
                                objArr2[1] = str4;
                                objArr2[2] = Integer.valueOf(i16);
                                objArr2[3] = Integer.valueOf(iA);
                                try {
                                    objArr2[4] = Boolean.valueOf(iA <= i16);
                                    objArr2[5] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2);
                                    m2.j("MicroMsg.YYBMarketVerify", "summertoken containLowerMarket usesSystemApi[%b], infopkg[%s], infovc[%d], versionCode[%d], less[%b], takes[%d]ms", objArr2);
                                    if (iA <= i16) {
                                        return true;
                                    }
                                } catch (Exception e17) {
                                    e = e17;
                                    m2.n("MicroMsg.YYBMarketVerify", e, "", new Object[0]);
                                }
                            }
                        }
                    }
                }
                z17 = false;
            }
            z18 = z17;
        }
        return z18;
    }
}
