package z33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.i5;
import com.tencent.mm.plugin.magicbrush.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import j23.k0;
import j23.p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import l23.x;
import l23.y;
import l23.z;
import wk5.i0;
import wk5.t;

/* loaded from: classes8.dex */
public final class e implements p {

    /* renamed from: c */
    public static final Map f441386c = new LinkedHashMap();

    /* renamed from: a */
    public final String f441387a;

    /* renamed from: b */
    public final r4 f441388b;

    public e(int i16, String bizName, String storageFileNamePrefix) {
        r4 r4VarH;
        o.g(bizName, "bizName");
        o.g(storageFileNamePrefix, "storageFileNamePrefix");
        this.f441387a = bizName;
        m2.j("MagicBrushMMKVStorage", "getMMKV uin:" + i16 + " bizName:" + bizName, null);
        if (storageFileNamePrefix.length() > 0) {
            r4VarH = r4.H(storageFileNamePrefix + i16);
            o.d(r4VarH);
        } else {
            r4VarH = r4.H("MagicBrushMMKVStorage" + i16);
            o.d(r4VarH);
        }
        this.f441388b = r4VarH;
    }

    public void a() {
        String str = this.f441387a;
        if (x8.K0(str)) {
            return;
        }
        String str2 = str + "__";
        r4 r4Var = this.f441388b;
        String[] strArrB = r4Var.b();
        if (strArrB == null) {
            strArrB = new String[0];
        }
        for (String str3 : strArrB) {
            o.d(str3);
            if (i0.w(str3, str2, false)) {
                r4Var.remove(str3);
            }
        }
        r4Var.putString(c.a(str, "@@@TOTAL@DATA@SIZE@@@", "++"), String.valueOf(0));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object[] b(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = r5.f441387a
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 != 0) goto L5f
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r1 == 0) goto Lf
            goto L5f
        Lf:
            kotlin.jvm.internal.o.d(r6)
            java.lang.String r1 = "__"
            java.lang.String r6 = z33.c.a(r0, r6, r1)
            com.tencent.mm.sdk.platformtools.r4 r0 = r5.f441388b
            java.lang.String r1 = ""
            java.lang.String r6 = r0.getString(r6, r1)
            if (r6 != 0) goto L23
            goto L24
        L23:
            r1 = r6
        L24:
            z33.d r6 = r5.h(r1)
            java.lang.String r0 = r6.f441383a
            int r1 = r0.length()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L34
            r1 = r2
            goto L35
        L34:
            r1 = r3
        L35:
            java.lang.String r4 = r6.f441385c
            java.lang.String r6 = r6.f441384b
            if (r1 == 0) goto L52
            int r1 = r6.length()
            if (r1 != 0) goto L43
            r1 = r2
            goto L44
        L43:
            r1 = r3
        L44:
            if (r1 == 0) goto L52
            int r1 = r4.length()
            if (r1 != 0) goto L4e
            r1 = r2
            goto L4f
        L4e:
            r1 = r3
        L4f:
            if (r1 == 0) goto L52
            goto L53
        L52:
            r2 = r3
        L53:
            if (r2 != 0) goto L5c
            l23.z r1 = l23.x.f295367a
            java.lang.Object[] r6 = new java.lang.Object[]{r1, r0, r6, r4}
            return r6
        L5c:
            java.lang.Object[] r6 = z33.c.f441382a
            return r6
        L5f:
            l23.z r6 = l23.y.f295373b
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z33.e.b(java.lang.String):java.lang.Object[]");
    }

    public long c() {
        Object[] objArr = c.f441382a;
        String bizName = this.f441387a;
        o.g(bizName, "bizName");
        if (((ArrayList) k0.f276229d).contains(bizName)) {
            return ((i5) ((v3) n0.c(v3.class))).aa(bizName).f276209a;
        }
        return 209715200L;
    }

    public int d() {
        return x8.O(this.f441388b.getString(c.a(this.f441387a, "@@@TOTAL@DATA@SIZE@@@", "++"), ""), 0);
    }

    public Object[] e() {
        ArrayList arrayList = new ArrayList();
        String str = this.f441387a + "__";
        String[] strArrB = this.f441388b.b();
        if (strArrB == null) {
            strArrB = new String[0];
        }
        for (String str2 : strArrB) {
            o.d(str2);
            if (i0.w(str2, str, false)) {
                arrayList.add(i0.r(str2, str, "", false));
            }
        }
        return new Object[]{x.f295367a, arrayList, Integer.valueOf(d()), Long.valueOf(c())};
    }

    public z f(String str) {
        int i16;
        String str2 = this.f441387a;
        if (x8.K0(str2) || x8.K0(str)) {
            return y.f295373b;
        }
        o.d(str);
        String strA = c.a(str2, str, "__");
        r4 r4Var = this.f441388b;
        String string = r4Var.getString(strA, "");
        try {
            i16 = Integer.parseInt(h(string != null ? string : "").f441385c);
        } catch (NumberFormatException unused) {
            i16 = 0;
        }
        r4Var.remove(strA);
        int iD = d() + (-i16);
        r4Var.putString(c.a(str2, "@@@TOTAL@DATA@SIZE@@@", "++"), String.valueOf(iD > 0 ? iD : 0));
        return x.f295367a;
    }

    public z g(String str, String str2, String dataType) {
        int i16;
        o.g(dataType, "dataType");
        Object[] objArr = c.f441382a;
        int length = (str == null ? "" : str).length() + (str2 == null ? "" : str2).length();
        String str3 = this.f441387a;
        if (x8.K0(str3) || x8.K0(str)) {
            return y.f295373b;
        }
        o.d(str);
        String strA = c.a(str3, str, "__");
        r4 r4Var = this.f441388b;
        String string = r4Var.getString(strA, "");
        if (string == null) {
            string = "";
        }
        try {
            i16 = Integer.parseInt(h(string).f441385c);
        } catch (NumberFormatException unused) {
            i16 = 0;
        }
        int i17 = length - i16;
        if (((long) (d() + i17)) >= c()) {
            return y.f295374c;
        }
        r4Var.putString(strA, "" + dataType + '#' + length + '#' + str2);
        int iD = d() + i17;
        r4Var.putString(c.a(str3, "@@@TOTAL@DATA@SIZE@@@", "++"), String.valueOf(iD > 0 ? iD : 0));
        return x.f295367a;
    }

    public final d h(String str) {
        String[] strArr = (String[]) new t("#").e(str, 3).toArray(new String[0]);
        return strArr.length == 3 ? new d(strArr[2], strArr[0], strArr[1]) : new d("", "", "");
    }
}
