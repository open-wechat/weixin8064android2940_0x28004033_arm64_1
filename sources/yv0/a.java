package yv0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.m9;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.w7;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes7.dex */
public abstract class a {
    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        k8 k8Var = (k8) n8.b().v();
        Cursor cursorL = k8Var.f183579r.l(k8Var.ya(str), null, k8Var.Ba(str), null, null, null, "createTime ASC ");
        if (cursorL != null && cursorL.getCount() != 0) {
            if (cursorL.moveToFirst()) {
                int i16 = 0;
                while (!cursorL.isAfterLast()) {
                    i8 i8Var = new i8();
                    i8Var.convertFrom(cursorL);
                    cursorL.moveToNext();
                    if (i8Var.a3()) {
                        arrayList.add(i8Var.j());
                    } else {
                        arrayList.add("");
                    }
                    i16++;
                    if (i16 == 10) {
                        break;
                    }
                }
            }
            cursorL.close();
        }
        return arrayList;
    }

    public static ArrayList b(int i16, String str) {
        ArrayList arrayList = new ArrayList();
        t6[] t6VarArrE1 = w.da().e1(str, 10);
        if (t6VarArrE1 != null) {
            for (t6 t6Var : t6VarArrE1) {
                if (t6Var.field_type == 1) {
                    String str2 = h8.f(t6Var.field_msgContent).f183440f;
                    boolean z16 = x8.f182599a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    public static ArrayList c(String str) {
        ArrayList arrayList = new ArrayList();
        w7[] w7VarArrS0 = w.fa().S0(str, 10);
        if (w7VarArrS0 != null) {
            for (w7 w7Var : w7VarArrS0) {
                arrayList.add(w7Var.field_sayhicontent);
            }
        }
        return arrayList;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        m9[] m9VarArrO0 = w.ga().O0(str, 10);
        if (m9VarArrO0 != null) {
            for (m9 m9Var : m9VarArrO0) {
                arrayList.add(m9Var.field_sayhicontent);
            }
        }
        return arrayList;
    }
}
