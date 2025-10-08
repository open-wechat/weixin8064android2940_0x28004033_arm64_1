package zu4;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import gl.d4;
import gl.f2;
import ht4.y0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import lt4.c1;
import lt4.d0;
import lt4.g0;
import lt4.i0;
import ph5.b0;
import r53.i3;
import rg0.j1;
import xu4.a0;

/* loaded from: classes.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final List a() {
        Cursor cursorA;
        d0 d0VarG = f2.K.g(b0.c(f2.L));
        d0VarG.f300465d = f2.Q.j("message_fold");
        g0 g0VarA = d0VarG.a();
        ArrayList arrayList = new ArrayList();
        a0 a0Var = j1.u().f345459f;
        if (a0Var != null && (cursorA = a0Var.a(g0VarA.f300524a, g0VarA.f300525b, 0)) != null) {
            while (cursorA.moveToNext()) {
                try {
                    arrayList.add(cursorA.getString(0));
                } finally {
                }
            }
            ai5.b.a(cursorA, null);
        }
        return arrayList;
    }

    public final int b() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorA;
        i0 i0Var = f2.K;
        d0 d0VarG = i0Var.g(b0.c(new lt4.g(d4.COL_USERNAME, "string", i0Var.f300486a, "", "count")));
        d0VarG.f300465d = f2.Q.j("message_fold");
        g0 g0VarA = d0VarG.a();
        a0 a0Var = j1.u().f345459f;
        if (a0Var != null && (cursorA = a0Var.a(g0VarA.f300524a, g0VarA.f300525b, 0)) != null) {
            try {
                if (cursorA.moveToNext()) {
                    int i16 = cursorA.getInt(0);
                    ai5.b.a(cursorA, null);
                    return i16;
                }
                ai5.b.a(cursorA, null);
            } finally {
            }
        }
        return 0;
    }

    public final List c(List columns, List usernameList) {
        kotlin.jvm.internal.o.g(columns, "columns");
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        d0 d0VarG = f2.K.g(columns);
        d0VarG.f300465d = f2.L.l(usernameList);
        g0 g0VarA = d0VarG.a();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (p3 p3Var : g0VarA.k(j1.u().f345459f, p3.class)) {
            String strL1 = p3Var.l1();
            kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
            map.put(strL1, p3Var);
        }
        Iterator it = usernameList.iterator();
        while (it.hasNext()) {
            p3 p3Var2 = (p3) map.get((String) it.next());
            if (p3Var2 != null) {
                arrayList.add(p3Var2);
            }
        }
        return arrayList;
    }

    public final int d(String username, String str, int i16) {
        kotlin.jvm.internal.o.g(username, "username");
        i0 i0Var = f2.K;
        ContentValues contentValues = new ContentValues();
        contentValues.put(f2.Q.f300442a, str);
        contentValues.put(f2.R.f300442a, Integer.valueOf(i16));
        c1 c1VarJ = i0Var.j(contentValues);
        c1VarJ.f300459c = f2.L.j(username);
        int iF = c1VarJ.a().f(j1.u().f345459f);
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        if ((q3VarGa instanceof y0) && iF > 0) {
            q3VarGa.b(3, q3VarGa, username);
        }
        return iF;
    }

    public final int e(List userNames, String parentRef) {
        kotlin.jvm.internal.o.g(userNames, "userNames");
        kotlin.jvm.internal.o.g(parentRef, "parentRef");
        i0 i0Var = f2.K;
        ContentValues contentValues = new ContentValues();
        contentValues.put(f2.Q.f300442a, parentRef);
        c1 c1VarJ = i0Var.j(contentValues);
        c1VarJ.f300459c = f2.L.l(userNames);
        int iF = c1VarJ.a().f(j1.u().f345459f);
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        if ((q3VarGa instanceof y0) && iF > 0) {
            Iterator it = userNames.iterator();
            while (it.hasNext()) {
                q3VarGa.b(8, q3VarGa, (String) it.next());
            }
        }
        return iF;
    }
}
